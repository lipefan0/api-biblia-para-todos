package br.com.bibliaparatodos.api_bliblia_para_todos.dto

data class SearchResultVerseDTO(
    val bookName: String,
    val chapterNumber: Int,
    val verseNumber: Int,
    val text: String
)
