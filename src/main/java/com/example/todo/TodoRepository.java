package com.example.todo;

import java.util.*;

public interface TodoRepository{
    ArrayList<Todo> getTodoList();
    Todo getTodoById(int id);
    Todo addTodo(Todo todo);
    void deleteTodo(int id);
    Todo updateTodo(int id, Todo todo);

}