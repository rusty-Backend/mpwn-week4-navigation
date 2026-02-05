package com.example.week4_navigation.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.week4_navigation.viewmodel.TaskViewModel
import com.example.week4_navigation.model.Task
import com.example.week4_navigation.model.createTask
import androidx.compose.foundation.lazy.items
import androidx.navigation.NavController
import com.example.week4_navigation.view.navigation.ROUTE_CALENDAR
import com.example.week4_navigation.view.navigation.ROUTE_SETTINGS



@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: TaskViewModel
) {
    val tasks by viewModel.tasks.collectAsState()
    var newTaskTitle by remember { mutableStateOf("") }
    var selectedTask by remember { mutableStateOf<Task?>(null) }



    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Text(
            text = "My Tasks",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {

            OutlinedButton(
                onClick = { viewModel.filterByDone(true) },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text("✅")
            }

            OutlinedButton(
                onClick = { viewModel.sortByDueDate() },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text("📅")
            }

            OutlinedButton(
                onClick = { viewModel.resetTasks() },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text("🔄")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newTaskTitle,
                onValueChange = { newTaskTitle = it },
                label = { Text("New task title") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(
                onClick = {
                    if (newTaskTitle.isNotBlank()) {
                        val newTask = createTask(
                            id = tasks.size + 1,
                            title = newTaskTitle
                        )
                        viewModel.addTask(newTask)
                        newTaskTitle = ""
                    }
                },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text("➕")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(tasks) { task ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { selectedTask = task },
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = task.done,
                        onCheckedChange = {
                            viewModel.toggleDone(task.id)
                        }
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Due: ${task.dueDate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    OutlinedButton(
                        onClick = { viewModel.removeTask(task.id) },
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error)
                    ) {
                        Text("❌", color = MaterialTheme.colorScheme.error)
                    }
                }

                HorizontalDivider()
            }
        }
    }

    selectedTask?.let { task ->
        DetailScreen(
            task = task,
            onDismiss = { selectedTask = null },
            onSave = { updatedTask ->
                viewModel.updateTask(updatedTask)
                selectedTask = null
            },
            onDelete = {
                viewModel.removeTask(task.id)
                selectedTask = null
            }
        )
    }

}