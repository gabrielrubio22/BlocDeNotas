package com.gabriel.blocdenotas.domain

import android.icu.text.CaseMap

data class Note(
    val id: Long,
    val title: String,
    val content: String,
    val createdAt: Long,
    val updatedAt: Long
)
