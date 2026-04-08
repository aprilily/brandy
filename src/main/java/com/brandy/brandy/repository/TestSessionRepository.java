package com.brandy.brandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brandy.brandy.domain.TestSession;

public interface TestSessionRepository extends JpaRepository<TestSession, Long> {
}