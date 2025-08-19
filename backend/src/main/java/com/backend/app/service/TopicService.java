package com.backend.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.app.model.Topic;
import com.backend.app.repository.TopicRepository;

@Service
public class TopicService {
    @Autowired
    private TopicRepository topicRepository;
    public List<Topic> findAll() {
        return topicRepository.findAll();
    }
    public Optional<Topic> findById(Long id) {
        return topicRepository.findById(id);
    }
    public Topic save(Topic topic) {
        return topicRepository.save(topic);
    }
    public void delete(Long id) {
        topicRepository.deleteById(id);
    }
}