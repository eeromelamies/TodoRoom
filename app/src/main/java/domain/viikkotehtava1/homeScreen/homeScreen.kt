package domain.viikkotehtava1.homeScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import domain.viikkotehtava1.viewModel.TaskViewModel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import domain.viikkotehtava1.domain.TaskItem
import domain.viikkotehtava1.domain.AddTaskDialog
import androidx.compose.material.icons.filled.Add

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.allTasks.collectAsState(initial = emptyList())
    val pendingCount by viewModel.pendingCount.collectAsState(initial = 0)
    var showDialog by remember { mutableStateOf(false) }
    var ShowCalendar by remember { mutableStateOf(false) }


    if (ShowCalendar) {
        CalendarScreen(
            viewModel = viewModel,
            onNavigateHome = { ShowCalendar = false }
        )
        return
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Tehtävät")
                        Text(
                            "$pendingCount tekemättä",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { ShowCalendar = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Kalenteri")
                    }
                }
            )
        },
       floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, "Lisää")
            }
        }

    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (tasks.isEmpty()) {
                EmptyStateView()
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(tasks, key = { it.id }) { task ->
                        TaskItem(
                            task = task,
                            onToggle = { viewModel.toggleTask(task) },
                            onDelete = { viewModel.deleteTask(task) }
                        )
                    }
                }
            }
        }

       if (showDialog) {
            AddTaskDialog(
                onDismiss = { showDialog = false },
                onAdd = { title, desc ->
                    viewModel.addTask(title, desc, 1, "")
                    showDialog = false
                }
            )
        }
    }
}
@Composable
fun EmptyStateView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.CheckCircle, null, modifier = Modifier.size(64.dp), tint = Color.Gray)
        Text("Ei tehtäviä", color = Color.Gray)
    }
}




