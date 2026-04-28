package com.example.studentdataapp.screens

import StudentProfileScreen
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studentdataapp.components.BottomNavigationBar
import com.example.studentdataapp.viewmodel.StudentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen() {

    val viewModel: StudentViewModel = viewModel()

    val isLoggedIn = viewModel.isLoggedIn
    val currentScreen = viewModel.currentScreen
    val students = viewModel.students
    val selectedStudent = viewModel.selectedStudent

    if (!isLoggedIn) {
        LoginScreen(
            onLoginClick = { viewModel.login() }
        )
        return
    }


    Scaffold(

        topBar = {
            TopAppBar(title = { Text("Student Manager") })
        },

        bottomBar = {
            BottomNavigationBar(
                onListClick = { viewModel.navigateTo(Screen.LIST) },

                onAddClick = { viewModel.navigateTo(Screen.ADD) },

                onEditClick = {
                    if (viewModel.selectedStudent != null) {
                        viewModel.navigateTo(Screen.EDIT)
                    }
                }
            )
        }



    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (currentScreen) {

                Screen.LIST -> StudentListScreen(
                    students = students,
                    onStudentClick = { viewModel.selectStudent(it) }
                )

                Screen.PROFILE -> selectedStudent?.let {
                    StudentProfileScreen(
                        student = it,
                        onBackClick = { viewModel.navigateTo(Screen.LIST) },
                        onEditClick = { viewModel.navigateTo(Screen.EDIT) }
                    )
                    }
                Screen.ADD -> AddStudentScreen(
                    onSave = { viewModel.addStudent(it) }
                )

                Screen.EDIT -> selectedStudent?.let {
                    EditStudentScreen(
                        student = it,
                        onUpdate = { viewModel.updateStudent(it) },
                        onDelete = { viewModel.deleteStudent(it) }
                    )
                }



                else -> {}
            }
        }
    }
}


