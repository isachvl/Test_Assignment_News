package com.example.test_assignment.di

import com.example.test_assignment.domain.repository.ApiPublication
import com.example.test_assignment.data.repository.AppPublication
import com.example.test_assignment.domain.usecase.GetPublicationUseCase
import com.example.test_assignment.domain.usecase.GetPublicationsUseCase
import com.example.test_assignment.presentation.detail.ViewModelPublication
import com.example.test_assignment.presentation.list.ViewModelUiList
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }

            expectSuccess = true
        }
    }
    single<ApiPublication> {
        AppPublication(get())
    }
    factory {
        GetPublicationsUseCase(get())
    }
    factory {
        GetPublicationUseCase(get())
    }
    viewModel { ViewModelUiList(get()) }
    viewModel { ViewModelPublication(get(), get()) }


}