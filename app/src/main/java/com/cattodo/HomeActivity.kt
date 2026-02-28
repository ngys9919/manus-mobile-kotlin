package com.cattodo

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class HomeActivity : AppCompatActivity() {

    private lateinit var todoAdapter: TodoAdapter
    private val todoList = mutableListOf<Todo>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Set up the RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.todo_list_recycler_view)
        todoAdapter = TodoAdapter(todoList) { todo ->
            // Delete logic
            todoAdapter.removeTodo(todo)
            Toast.makeText(this, "\"${todo.text}\" deleted.", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = todoAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Set up the Add button
        val todoInput: TextInputEditText = findViewById(R.id.todo_input)
        val addButton: MaterialButton = findViewById(R.id.add_button)

        addButton.setOnClickListener {
            val todoText = todoInput.text.toString().trim()
            if (todoText.isNotEmpty()) {
                val newTodo = Todo(todoText)
                todoAdapter.addTodo(newTodo)
                todoInput.setText("") // Clear the input field
                Toast.makeText(this, "Added: \"$todoText\"", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a task.", Toast.LENGTH_SHORT).show()
            }
        }

        // Optional: Add some initial dummy data
        todoAdapter.addTodo(Todo("Buy cat food", isChecked = true))
        todoAdapter.addTodo(Todo("Write Kotlin code", isChecked = false))
        todoAdapter.addTodo(Todo("Design stylish UI", isChecked = false))
    }
}
