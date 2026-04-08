package com.brandy.brandy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brandy.brandy.domain.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByTestSession_SessionId(Long sessionId);
}