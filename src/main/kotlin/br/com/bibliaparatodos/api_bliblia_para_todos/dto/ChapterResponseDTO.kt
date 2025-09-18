package br.com.bibliaparatodos.api_bliblia_para_todos.dto

data class ChapterResponseDTO(
    val bookName: String,
    val bookAbbrevation: String,
    val chapterNumber: Int,
    val currentPage: Int,
    val totalPages: Int,
    val verses: List<VerseDTO>
)
