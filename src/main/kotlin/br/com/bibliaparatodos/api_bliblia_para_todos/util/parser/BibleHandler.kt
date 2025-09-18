package br.com.bibliaparatodos.api_bliblia_para_todos.util.parser

import br.com.bibliaparatodos.api_bliblia_para_todos.entity.Verse
import org.xml.sax.Attributes
import org.xml.sax.helpers.DefaultHandler

class BibleHandler: DefaultHandler() {
    val verses = mutableListOf<Verse>()
    private var currentBookName: String? = null
    private var currentBookAbbreviation: String? = null
    private var currentChapterNumber: Int = 0
    private var currentVerseNumber: Int = 0
    private var currentText = StringBuilder()

    private var inHeader = false
    private var inVerse = false

    // --- As "Ações" do nosso ajudante ---

    // 2. Chamado quando uma tag de abertura é encontrada (ex: <book>)
    override fun startElement(uri: String, localName: String, qName: String, attributes: Attributes) {
        when (qName) {
            "book" -> {
                currentBookAbbreviation = attributes.getValue("id")
            }
            "c" -> {
                currentChapterNumber = attributes.getValue("id").toInt()
            }
            "h" -> {
                inHeader = true
            }
            "v" -> {
                currentVerseNumber = attributes.getValue("id").toInt()
                currentText.clear()
                inVerse = true
            }
        }
    }

    // 3. Chamado quando o texto dentro de uma tag é encontrado (ex: "Gênesis")
    override fun characters(ch: CharArray, start: Int, length: Int) {
        // Se a flag inHeader está ativa, o texto é o nome do livro.
        if (inHeader) {
            currentBookName = String(ch, start, length)
            inHeader = false // Desativamos a flag, já pegamos o que queríamos.
        }
        // Se a flag inVerse está ativa, o texto é parte do versículo.
        else if (inVerse) {
            currentText.append(String(ch, start, length))
        }
    }

    // 4. Chamado quando uma tag de fechamento é encontrada (ex: </book>)
    override fun endElement(uri: String, localName: String, qName: String) {
        // A tag </ve> é o nosso sinal para montar o versículo.
        if (qName.equals("ve", ignoreCase = true)) {

            // 1. Montamos o objeto Verse usando as peças da nossa memória.
            val verse = Verse(
                bookName = currentBookName ?: "", // O `?: ""` é uma segurança para caso o nome seja nulo.
                bookAbbreviation = currentBookAbbreviation ?: "",
                chapterNumber = currentChapterNumber,
                verseNumber = currentVerseNumber,
                text = currentText.toString().trim() // .trim() remove espaços em branco extras.
            )

            // 2. Adicionamos o versículo recém-criado à nossa lista.
            verses.add(verse)

            // 3. Desativamos a flag, pois já saímos do versículo.
            inVerse = false
        }
    }

}