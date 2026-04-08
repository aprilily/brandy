package com.brandy.brandy.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brandy.brandy.domain.TestResult;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    Optional<TestResult> findByTestSession_SessionId(Long sessionId);
}