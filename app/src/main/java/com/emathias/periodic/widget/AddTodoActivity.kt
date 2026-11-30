package com.emathias.periodic.widget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import com.emathias.periodic.db.dao.TodoItemDao
import com.emathias.periodic.db.entities.TodoItem
import com.emathias.periodic.ui.theme.PeriodicTheme
import com.emathias.periodic.ui.todoitem.AddTodoDialog
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Translucent activity that shows the add-to-do dialog on top of the home screen. */
@AndroidEntryPoint
class AddTodoActivity : ComponentActivity() {

    @Inject
    lateinit var todoItemDao: TodoItemDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeriodicTheme {
                AddTodoDialog(
                    onDismiss = { finish() },
                    onConfirm = { title, dueDate ->
                        lifecycleScope.launch {
                            todoItemDao.insert(
                                TodoItem(
                                    scheduledItemId = null,
                                    title = title,
                                    description = "",
                                    dueDate = dueDate,
                                )
                            )
                            finish()
                        }
                    },
                )
            }
        }
    }
}
