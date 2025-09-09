package com.alumni.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.management.entity.Message;
import com.alumni.management.service.MessageService;



@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final MessageService service;
    public MessageController(MessageService service) { this.service = service; }

    @PostMapping
    public Message create(@RequestBody Message message) { return service.create(message); }

    @GetMapping("/{id}")
    public Message getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<Message> getAll() { return service.getAll(); }

    @PutMapping("/{id}")
    public Message update(@PathVariable Long id, @RequestBody Message message) {
        return service.update(id, message);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
