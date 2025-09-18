package br.com.bibliaparatodos.api_bliblia_para_todos.util

import br.com.bibliaparatodos.api_bliblia_para_todos.repository.VerseRepository
import br.com.bibliaparatodos.api_bliblia_para_todos.util.parser.BibleHandler
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import javax.xml.parsers.SAXParserFactory

@Component
class DataLoader(
    private val verseRepository: VerseRepository
): CommandLineRunner {
    override fun run(vararg args: String?) {

        if (verseRepository.count() > 0) {
            println("O banco de dados já esta populado. Nenhuma ação necessária.")
            return
        }

        println("Iniciando a carga de dados da Bíblia...")

        try {
            val factory = SAXParserFactory.newInstance()
            val saxParser = factory.newSAXParser()

            val handler = BibleHandler()

            val xmlInput = javaClass.classLoader.getResourceAsStream("biblia.xml")

            saxParser.parse(xmlInput, handler)

            verseRepository.saveAll(handler.verses)

            println("Carga de dados finalizada com sucesso. Total de versículos salvos: ${handler.verses.size}")
        } catch (e: Exception) {
            e.printStackTrace()
            println("Erro ao carregar os dados: ${e.message}")
        }

        println("Carga de dados da Bíblia concluída.")
    }
}