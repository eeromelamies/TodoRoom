package domain.viikkotehtava1.homeScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import domain.viikkotehtava1.viewModel.TaskViewModel
import domain.viikkotehtava1.data.model.Task


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    viewModel: TaskViewModel,
    onNavigateHome: () -> Unit
) {
    val tasks by viewModel.allTasks.collectAsState()

    val grouped = tasks
        .sortedBy { it.dueDate }
        .groupBy { it.dueDate }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Kalenteri") },
            navigationIcon = {
                IconButton(onClick = onNavigateHome) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.List,
                        contentDescription = "Takaisin"
                    )
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            grouped.forEach { (date, dayTasks) ->
                item {
                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                items(dayTasks, key = { it.id }) { task ->
                    CalendarTaskCard(
                        task = task,
                        onClick = { }
                    )
                }
            }
        }
    }
}

@Composable
fun CalendarTaskCard(
    task: Task,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(task.title, style = MaterialTheme.typography.titleMedium)
            if (task.description.isNotBlank()) {
                Text(
                    task.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}