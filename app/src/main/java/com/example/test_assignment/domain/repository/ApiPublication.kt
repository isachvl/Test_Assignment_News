package com.example.test_assignment.domain.repository

import com.example.test_assignment.domain.model.Publication

interface ApiPublication {
    suspend fun takeAllPublicationList(): List<Publication>

    suspend fun takePublication(id: Long): Publication
}