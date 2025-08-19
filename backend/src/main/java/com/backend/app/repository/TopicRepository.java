package com.backend.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.app.model.Topic;

public interface TopicRepository extends JpaRepository<Topic, Long>{

}
