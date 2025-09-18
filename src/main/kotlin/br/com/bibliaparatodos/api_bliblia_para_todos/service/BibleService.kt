package br.com.bibliaparatodos.api_bliblia_para_todos.service

import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDatailsDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.ChapterResponseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.SearchResponseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.SearchResultVerseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.VerseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.entity.Verse
import br.com.bibliaparatodos.api_bliblia_para_todos.repository.VerseRepository
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.domain.Specification
import org.springframework.stereotype.Service

@Service
class BibleService(
    private val verseRepository: VerseRepository
) {
    fun getChapter(bookAbreviation: String, chapter: Int, page: Int): ChapterResponseDTO {

        val pageable: Pageable = PageRequest.of(page -1, 10)

        val versesPage = verseRepository.findByBookAbbreviationAndChapterNumber(bookAbreviation.uppercase(), chapter, pageable)

        if (versesPage.isEmpty()) {
            throw RuntimeException("Chapter not found")
        }

        val versesDTOs = versesPage.content.map {
            verse -> VerseDTO(
                verseNumber = verse.verseNumber,
                text = verse.text
            )
        }

        val firstVerse = versesPage.content.first()

        return ChapterResponseDTO(
            bookName = firstVerse.bookName,
            bookAbbrevation = firstVerse.bookAbbreviation,
            chapterNumber = firstVerse.chapterNumber,
            currentPage = versesPage.number + 1,
            totalPages = versesPage.totalPages,
            verses = versesDTOs
        )
    }

    fun searchByKeyword(keyword: String, page: Int): SearchResponseDTO {
        val pageable: Pageable = PageRequest.of(page - 1, 10)

        // 1. Quebramos a frase do utilizador em palavras individuais
        val searchWords = keyword.split(" ").filter { it.isNotBlank() }

        // 2. Construímos uma "Specification" que exige que o texto contenha TODAS as palavras
        val specification = Specification<Verse> { root, _, criteriaBuilder ->
            // Criamos uma lista de predicados (condições LIKE)
            val predicates = searchWords.map { word ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("text")), "%${word.lowercase()}%")
            }
            // Juntamos todos com "AND"
            criteriaBuilder.and(*predicates.toTypedArray())
        }

        // 3. Executamos a busca com a nossa especificação dinâmica
        val versesPage = verseRepository.findAll(specification, pageable)

        val resultDTO = versesPage.content.map { verse ->
            SearchResultVerseDTO(
                bookName = verse.bookName,
                chapterNumber = verse.chapterNumber,
                verseNumber = verse.verseNumber,
                text = verse.text
            )
        }

        return SearchResponseDTO(
            currentPage = versesPage.number + 1,
            totalPages = versesPage.totalPages,
            totalResults = versesPage.totalElements, // Número total de versículos encontrados
            results = resultDTO
        )
    }

    fun getAllBooks(): List<BookDTO> {
        return verseRepository.findDistinctBooks()
    }

    fun getBookDetails(abbreviation: String): BookDatailsDTO {
        val verseSample = verseRepository.findFirstByBookAbbreviation(abbreviation.uppercase())
            ?: throw RuntimeException("Book not found with abbreviation $abbreviation")

        val chapters = verseRepository.findDistinctChapterNumbersByBookAbbreviation(abbreviation.uppercase())

        return BookDatailsDTO(
            bookName = verseSample.bookName,
            bookAbbreviation = verseSample.bookAbbreviation,
            chapters = chapters
        )
    }
}