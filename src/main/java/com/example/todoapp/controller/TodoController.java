package com.example.todoapp.controller;

import com.example.todoapp.model.Todo;
import com.example.todoapp.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private TodoService service;

    @GetMapping("/")
    public String redirectRoot() {
        return "redirect:/todos";
    }

    @GetMapping
    public String viewTodos(@RequestParam(required = false) String status, Model model) {
        if (status == null || status.equalsIgnoreCase("ALL")) {
            model.addAttribute("todos", service.listAll());
        } else {
            model.addAttribute("todos", service.getByStatus(status.toUpperCase()));
        }
        model.addAttribute("selectedStatus", status == null ? "ALL" : status.toUpperCase());
        return "todos";
    }

    @GetMapping("/new")
    public String newTodo(Model model) {
        model.addAttribute("todo", new Todo());
        return "todo_form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Todo todo, BindingResult result) {
        if (result.hasErrors()) {
            return "todo_form";
        }
        service.save(todo);
        return "redirect:/todos";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("todo", service.get(id));
        return "todo_form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/todos";
    }

    @GetMapping("/done/{id}")
    public String markDone(@PathVariable Long id) {
        Todo t = service.get(id);
        t.setStatus("DONE");
        service.save(t);
        return "redirect:/todos";




    }
}
