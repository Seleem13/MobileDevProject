package com.example.project.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project.data.User
import com.example.project.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    private var currentPage = 1
    private var currentQuery = ""
    private var isLoading = false


    private val _selectedUser = MutableStateFlow<User?>(null)
    val selectedUser: StateFlow<User?> = _selectedUser

    fun loadUserDetails(username: String) {
        viewModelScope.launch {
            try {
                val user = repository.getUserDetails(username)
                _selectedUser.value = user
            } catch (_: Exception) {
                _selectedUser.value = null
            }
        }
    }

    fun clearSelectedUser() {
        _selectedUser.value = null
    }

    fun searchUsers(query: String) {
        // New search → reset
        currentQuery = query
        currentPage = 1
        _users.value = emptyList()
        loadMore()
    }

    fun loadMore() {
        if (currentQuery.isBlank() || isLoading) return
        isLoading = true
        viewModelScope.launch {
            try {
                val response = repository.searchUsers(currentQuery, currentPage)
                _users.value = _users.value + response.items
                currentPage++
            } catch (_: Exception) {
            } finally {
                isLoading = false
            }
        }
    }
}
