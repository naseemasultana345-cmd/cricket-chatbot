package com.example.chatbot;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CricketRepository extends JpaRepository<CricketData, Long> {

    CricketData findByQuestionContainingIgnoreCase(String question);
}