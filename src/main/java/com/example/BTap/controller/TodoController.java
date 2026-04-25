package com.example.BTap.controller;

import com.example.BTap.dto.TodoDto;
import com.example.BTap.model.Priority;
import com.example.BTap.model.Status;
import com.example.BTap.model.Todo;
import com.example.BTap.repository.TodoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class TodoController {

    private final TodoRepository todoRepository;

    @GetMapping
    public String home(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("todo", new TodoDto());

        model.addAttribute("statuses", Status.values());

        model.addAttribute("priorities", Priority.values());
        return "form";
    }

    @PostMapping("/add")
    public String addList(
            @Valid @ModelAttribute("todo") TodoDto dto,
            BindingResult result,
            Model model
    ){
        if (result.hasErrors()){
            model.addAttribute("todos", todoRepository.findAll());

            model.addAttribute("statuses", Status.values());
            model.addAttribute("priorities", Priority.values());

            return "form";
        }

        Todo todo = new Todo();
        todo.setContent(dto.getContent());
        todo.setDueDate(dto.getDueDate());

        todo.setStatus(dto.getStatus() != null ? Status.valueOf(dto.getStatus()) : Status.PENDING);

        todo.setPriority(dto.getPriority() != null ? Priority.valueOf(dto.getPriority()) : Priority.MEDIUM);

        todoRepository.save(todo);

        return "redirect:/";
    }


}