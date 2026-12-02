package com.example.test_assignment.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Publication(
    val id: Long,
    val title: String,
    val body: String


)