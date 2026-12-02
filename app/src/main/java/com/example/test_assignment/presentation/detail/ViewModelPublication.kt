package com.example.test_assignment.presentation.detail

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_assignment.domain.usecase.GetPublicationUseCase
import com.example.test_assignment.domain.model.Publication
import com.example.test_assignment.R
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.io.IOException
import kotlin.coroutines.cancellation.CancellationException


class ViewModelPublication(
    private val getPublicationUseCase: GetPublicationUseCase,
    private val id: Long
) : ViewModel() {

    private val _state = MutableStateFlow<State>(State.Loading)

    val state: StateFlow<State> = _state.asStateFlow()

    init {
        loadAllPublication(id)
    }

    fun loadAllPublication(id: Long) {
        _state.value = State.Loading
        viewModelScope.launch {
            try {
                val publicate = getPublicationUseCase.execute(id)
                _state.value = State.Success(publicate)
            } catch (e: CancellationException) {
                throw e

            } catch (e: ClientRequestException) {
                _state.value = State.Error(R.string.client_error)

            } catch (e: ServerResponseException) {
                _state.value = State.Error(R.string.server_error)

            } catch (e: HttpRequestTimeoutException) {
                _state.value = State.Error(R.string.timeout_error)

            } catch (e: IOException) {
                _state.value = State.Error(R.string.network_error)

            } catch (e: Exception) {
                _state.value = State.Error(R.string.unknown_error)
            }


        }

    }


    sealed interface State {
        data class Success(val publication: Publication) : State
        object Loading : State

        data class Error(
            @StringRes val reason: Int
        ) : State
    }


}