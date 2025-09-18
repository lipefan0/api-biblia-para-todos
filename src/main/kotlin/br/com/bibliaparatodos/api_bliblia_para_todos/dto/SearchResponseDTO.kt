package br.com.bibliaparatodos.api_bliblia_para_todos.dto

data class SearchResponseDTO(
    val currentPage: Int,
    val totalPages: Int,
    val totalResults: Long,
    val results: List<SearchResultVerseDTO>
)
