package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.project.data.User
import com.example.project.ui.screens.SearchScreen
import com.example.project.ui.screens.UserDetailsScreen
import com.example.project.ui.theme.ProjectTheme
import com.example.project.viewmodel.UserViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                val viewModel: UserViewModel = viewModel()
                val selectedUser by viewModel.selectedUser.collectAsState()

                if (selectedUser != null) {
                    UserDetailsScreen(
                        user = selectedUser!!,
                        onBack = { viewModel.clearSelectedUser() }
                    )
                } else {
                    SearchScreen(
                        viewModel = viewModel,
                        onUserClick = { username ->
                            viewModel.loadUserDetails(username)
                        }
                    )
                }
            }
        }
    }
}
