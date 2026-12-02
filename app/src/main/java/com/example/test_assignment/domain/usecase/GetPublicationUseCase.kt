package com.example.test_assignment.domain.usecase

import com.example.test_assignment.domain.repository.ApiPublication
import com.example.test_assignment.domain.model.Publication

class GetPublicationUseCase(
    private val repository: ApiPublication
) {
    suspend fun execute(id: Long): Publication {
        return repository.takePublication(id)
    }
}