package com.alumni.management.service;

import com.alumni.management.entity.Message;
import com.alumni.management.repository.MessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message create(Message message) {
        return messageRepository.save(message);
    }

    public Message update(Long id, Message message) {
        message.setId(id);
        return messageRepository.save(message);
    }

    public void delete(Long id) {
        messageRepository.deleteById(id);
    }

    public Message getById(Long id) {
        return messageRepository.findById(id).orElse(null);
    }

    public List<Message> getAll() {
        return messageRepository.findAll();
    }
}
