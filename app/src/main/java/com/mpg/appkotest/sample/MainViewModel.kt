package com.mpg.appkotest.sample

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mpg.appkotest.sample.model.UserModelItem
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(private val userRepository: UserRepository) : ViewModel() {
    private val _users: MutableStateFlow<UiState<List<UserModelItem>>> =
        MutableStateFlow(UiState.Loading)
    val users: StateFlow<UiState<List<UserModelItem>>> = _users.asStateFlow()

    fun loadUsers(dispatcher: CoroutineDispatcher = Dispatchers.IO) = viewModelScope.launch {
        _users.value = UiState.Loading
        println("AA userList ===>${users.value}")
        try {
            val userList: List<UserModelItem> = withContext(dispatcher) {
                userRepository.getUserList()
            }
            println("B userList ===>$userList")
            _users.value = UiState.Success(userList)
            println("L userList ===>$userList")
        } catch (e: Exception) {
            _users.value = UiState.Failure(e.message ?: "Unknown error")
            e.printStackTrace()
        }
    }

    val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e("CoroutineException", "Caught: ${throwable.message}")
        _users.value = UiState.Failure("Caught: ${throwable.message}")
    }
}

//sealed class UiState {
//    object Loading : UiState()
//    data class Success<T>(val data: T) : UiState()
//    data class Failure(val message: String) : UiState()
//}
sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Failure(val message: String) : UiState<Nothing>()
}