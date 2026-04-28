package com.example.studentdataapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.studentdataapp.screens.Screen
import com.example.studentdataapp.student_data.Student


class StudentViewModel : ViewModel() {

    var students = mutableStateListOf<Student>()
        private set

    var currentScreen by mutableStateOf(Screen.LOGIN)
        private set

    var selectedStudent by mutableStateOf<Student?>(null)
        private set

    var isLoggedIn by mutableStateOf(false)
        private set

    init {
        students.addAll(
            listOf(
                Student(1, "Rahul", 20, "IT", "rahul@gmail.com"),
                Student(2, "Anita", 21, "CSE", "anita@gmail.com"),
                Student(3, "Kiran", 22, "ECE", "kiran@gmail.com"),
                Student(4, "Yash", 23, "MECH", "yash@gmail.com")
            )
        )
    }

    fun login() {
        isLoggedIn = true
        currentScreen = Screen.LIST
    }

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun selectStudent(student: Student) {
        selectedStudent = student
        currentScreen = Screen.PROFILE
    }

    fun addStudent(student: Student) {
        students.add(student)
        currentScreen = Screen.LIST
    }

    fun deleteStudent(student: Student) {
        students.remove(student)
        currentScreen = Screen.LIST
    }

    fun updateStudent(updated: Student) {
        val index = students.indexOfFirst { it.id == updated.id }

        if (index != -1) {
            students[index] = updated
        }

        currentScreen = Screen.LIST
    }
}