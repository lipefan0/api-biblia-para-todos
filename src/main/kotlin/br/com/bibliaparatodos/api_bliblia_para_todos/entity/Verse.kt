package br.com.bibliaparatodos.api_bliblia_para_todos.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
data class Verse(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val bookName: String,
    val bookAbbreviation: String,
    val chapterNumber: Int,
    val verseNumber: Int,
    @Column(length = 1000)
    val text: String
)
