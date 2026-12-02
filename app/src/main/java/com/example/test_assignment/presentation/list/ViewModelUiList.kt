package com.example.test_assignment.presentation.list

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_assignment.domain.usecase.GetPublicationsUseCase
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

class ViewModelUiList(
    private val getPublicationsUseCase: GetPublicationsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<State>(State.Loading)

    val state: StateFlow<State> = _state.asStateFlow()

    init {
        loadAllPublication()
    }

    fun loadAllPublication() {
        _state.value = State.Loading
        viewModelScope.launch {
            try {
                val publicate = getPublicationsUseCase.execute()
                _state.value = if (publicate.isEmpty()) {
                    State.Empty
                } else {
                    State.Success(publicate)
                }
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
        data class Success(val publicationList: List<Publication>) : State
        object Loading : State
        object Empty : State
        data class Error(
            @StringRes val reason: Int
        ) : State
    }

}