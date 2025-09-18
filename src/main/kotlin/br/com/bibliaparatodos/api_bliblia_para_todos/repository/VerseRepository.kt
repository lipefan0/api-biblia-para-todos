package br.com.bibliaparatodos.api_bliblia_para_todos.repository

import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDatailsDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.entity.Verse
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Query

interface VerseRepository: JpaRepository<Verse, Long>, JpaSpecificationExecutor<Verse> {
    fun findByBookAbbreviationAndChapterNumber(
        bookAbreviation: String, chapter: Int, pageable: Pageable)
    : Page<Verse>

    // fun findByTextContainingIgnoreCase(keyword: String, pageable: Pageable): Page<Verse>

    @Query("""
        SELECT new br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDTO(v.bookName, v.bookAbbreviation)
        FROM Verse v
        GROUP BY v.bookName, v.bookAbbreviation
        ORDER BY MIN(v.id)
    """)
    fun findDistinctBooks(): List<BookDTO>

    @Query("""
        SELECT DISTINCT v.chapterNumber
        FROM Verse v
        WHERE v.bookAbbreviation = :bookAbbreviation
        ORDER BY v.chapterNumber ASC
    """)
    fun findDistinctChapterNumbersByBookAbbreviation(bookAbbreviation: String): List<Int>

    fun findFirstByBookAbbreviation(bookAbbreviation: String): Verse?


}