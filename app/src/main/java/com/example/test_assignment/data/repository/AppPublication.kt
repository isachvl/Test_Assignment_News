package com.example.test_assignment.data.repository

import com.example.test_assignment.domain.model.Publication
import com.example.test_assignment.domain.repository.ApiPublication
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class AppPublication(private val client: HttpClient) : ApiPublication {
    override suspend fun takeAllPublicationList(): List<Publication> {
        val response = client.get(
            "https://jsonplaceholder.typicode.com/posts"
        )
        return response.body<List<Publication>>()
    }

    override suspend fun takePublication(id: Long): Publication {
        val response = client.get(
            "https://jsonplaceholder.typicode.com/posts/$id"
        )
        return response.body<Publication>()
    }


}
