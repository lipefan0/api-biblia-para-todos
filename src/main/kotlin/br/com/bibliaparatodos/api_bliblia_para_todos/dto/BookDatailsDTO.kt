package br.com.bibliaparatodos.api_bliblia_para_todos.dto

data class BookDatailsDTO(
    val bookName: String,
    val bookAbbreviation: String,
    val chapters: List<Int>
)
