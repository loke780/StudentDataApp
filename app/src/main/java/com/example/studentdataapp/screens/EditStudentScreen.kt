package com.example.studentdataapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentdataapp.student_data.Student

@Composable
fun EditStudentScreen(
    student: Student,
    onUpdate: (Student) -> Unit,
    onDelete: () -> Unit
) {

    var name by remember { mutableStateOf(student.name) }
    var age by remember { mutableStateOf(student.age.toString()) }
    var branch by remember { mutableStateOf(student.branch) }
    var email by remember { mutableStateOf(student.email) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Edit Student", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Age") })
        OutlinedTextField(value = branch, onValueChange = { branch = it }, label = { Text("Branch") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                onUpdate(
                    Student(student.id, name, age.toIntOrNull() ?: 0, branch, email)
                )
            }
        ) {
            Text("Update")
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onDelete
        ) {
            Text("Delete")
        }
    }
}
