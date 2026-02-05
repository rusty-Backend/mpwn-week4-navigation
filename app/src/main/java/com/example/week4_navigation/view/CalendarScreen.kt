package com.example.week4_navigation.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.week4_navigation.viewmodel.TaskViewModel
import com.example.week4_navigation.model.Task

@Composable
fun CalendarScreen(
    navController: NavController,
    viewModel: TaskViewModel
) {
    val tasks by viewModel.tasks.collectAsState()
    var selectedTask by remember { mutableStateOf<Task?>(null) }

    val groupedTasks = tasks.groupBy { it.dueDate }

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedButton(
            onClick = { navController.popBackStack() }
        ) {
            Text("⬅ Back")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Calendar View",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            groupedTasks.forEach { (date, tasksForDay) ->

                item {
                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                items(tasksForDay) { task ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable { selectedTask = task }
                    ) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = {
                                viewModel.toggleDone(task.id)
                            }
                        )

                        Text(task.title)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider()
                }
            }
        }
    }

    selectedTask?.let { task ->
        DetailScreen(
            task = task,
            onDismiss = { selectedTask = null },
            onSave = {
                viewModel.updateTask(it)
                selectedTask = null
            },
            onDelete = {
                viewModel.removeTask(task.id)
                selectedTask = null
            }
        )
    }
}
