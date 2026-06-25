package com.example.laboratorio6.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laboratorio6.data.model.User
import com.example.laboratorio6.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun loadUsers() {

        viewModelScope.launch {

            isLoading = true

            try {

                users = RetrofitInstance
                    .api
                    .getMeals()
                    .meals

            } catch (e: Exception) {

                e.printStackTrace()

            } finally {

                isLoading = false
            }
        }
    }
}