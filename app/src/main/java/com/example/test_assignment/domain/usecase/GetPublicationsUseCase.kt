package com.example.test_assignment.domain.usecase

import com.example.test_assignment.domain.repository.ApiPublication
import com.example.test_assignment.domain.model.Publication

class GetPublicationsUseCase(
    private val repository: ApiPublication
) {
    suspend fun execute(): List<Publication> {
        return repository.takeAllPublicationList()
    }
}