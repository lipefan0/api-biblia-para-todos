package br.com.bibliaparatodos.api_bliblia_para_todos.controller

import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.BookDatailsDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.ChapterResponseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.SearchResponseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.dto.VerseDTO
import br.com.bibliaparatodos.api_bliblia_para_todos.entity.Verse
import br.com.bibliaparatodos.api_bliblia_para_todos.service.BibleService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/bible")
class BibleController(
    private val bibleService: BibleService
) {

    @GetMapping("/{bookAbreviation}/{chapter}")
    fun getChapter(
        @PathVariable bookAbreviation: String,
        @PathVariable chapter: Int,
        @RequestParam(required = false, defaultValue = "1") page: Int
    ): ChapterResponseDTO {
        return bibleService.getChapter(bookAbreviation, chapter, page)
    }

    @GetMapping("/books")
    fun getAllBooks(): List<BookDTO> {
        return bibleService.getAllBooks()
    }

    @GetMapping("/search/versiculo")
    fun searchByKeyword(
        @RequestParam keyword: String,
        @RequestParam(required = false, defaultValue = "1") page: Int
    ): SearchResponseDTO {
        return bibleService.searchByKeyword(keyword, page)
    }


    @GetMapping("/books/{bookAbreviation}/details")
    fun getBookDetails(
        @PathVariable bookAbreviation: String,
    ): BookDatailsDTO {
        return bibleService.getBookDetails(bookAbreviation)
    }
}