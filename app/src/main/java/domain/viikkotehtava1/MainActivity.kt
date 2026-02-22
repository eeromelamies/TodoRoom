package domain.viikkotehtava1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import domain.viikkotehtava1.data.local.AppDatabase
import domain.viikkotehtava1.data.repository.TaskRepository
import domain.viikkotehtava1.homeScreen.TaskListScreen
import domain.viikkotehtava1.ui.theme.Viikkotehtava1Theme
import domain.viikkotehtava1.viewModel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val database by lazy {
        AppDatabase.getDatabase(this)
    }

    private val repository by lazy {
        TaskRepository(database.taskDao())
    }

    private val viewModel: TaskViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return TaskViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Viikkotehtava1Theme {
                TaskListScreen(viewModel = viewModel)
            }
        }
    }
}