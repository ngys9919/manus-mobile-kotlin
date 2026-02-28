package com.cattodo

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val todos: MutableList<Todo>,
    private val onDelete: (Todo) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val todoText: TextView = itemView.findViewById(R.id.todo_text)
        val todoCheckbox: CheckBox = itemView.findViewById(R.id.todo_checkbox)
        val deleteButton: ImageView = itemView.findViewById(R.id.delete_button)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val currentTodo = todos[position]
        holder.todoText.text = currentTodo.text
        holder.todoCheckbox.isChecked = currentTodo.isChecked

        // Strikethrough text when checked
        holder.todoText.paintFlags = if (currentTodo.isChecked) {
            holder.todoText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.todoText.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.todoCheckbox.setOnCheckedChangeListener { _, isChecked ->
            currentTodo.isChecked = isChecked
            notifyItemChanged(position)
        }

        holder.deleteButton.setOnClickListener {
            onDelete(currentTodo)
        }
    }

    override fun getItemCount() = todos.size

    fun addTodo(todo: Todo) {
        todos.add(todo)
        notifyItemInserted(todos.size - 1)
    }

    fun removeTodo(todo: Todo) {
        val position = todos.indexOf(todo)
        if (position != -1) {
            todos.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}
