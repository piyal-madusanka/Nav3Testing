package com.madushanka.nav3.Screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.CreationExtras
import com.madushanka.nav3.viewmodels.TodoListViewModel

@Composable
fun TodoListScreen(
    viewModel: TodoListViewModel = viewModel { TodoListViewModel() },
    onTodoClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val todoList by viewModel.todos.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(all = 16.dp)
    ) {

        items(todoList) { todo ->
            Text(
                text = todo,
                modifier = Modifier.fillMaxWidth().clickable {
                    onTodoClick(todo)
                }.padding(16.dp)
            )
        }

    }
}