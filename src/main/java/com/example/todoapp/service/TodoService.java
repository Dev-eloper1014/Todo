package com.example.todoapp.service;

import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.domain.Sort;


@Service
public class TodoService {

    @Autowired
    private TodoRepository repository;


    public List<Todo> listAll() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public void save(Todo todo) {
        repository.save(todo);
    }

    public Todo get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Todo> getByStatus(String status) {
        return repository.findByStatus(status);
    }
}
