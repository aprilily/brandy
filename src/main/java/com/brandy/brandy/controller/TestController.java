package com.brandy.brandy.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.brandy.brandy.dto.SubmitRequest;
import com.brandy.brandy.dto.TestResultResponse;
import com.brandy.brandy.service.TestService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 프론트 연결 대비
public class TestController {

    private final TestService testService;

    // 테스트 시작 + 기본 20문항 반환
    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> startTest() {
        return ResponseEntity.ok(testService.startTest());
    }

    // 기본 20문항 답변 제출
    @PostMapping("/submit")
    public ResponseEntity<TestResultResponse> submitAnswers(@RequestBody SubmitRequest request) {
        return ResponseEntity.ok(testService.submitAnswers(request));
    }

    // 추가 문항 답변 제출
    @PostMapping("/additional")
    public ResponseEntity<TestResultResponse> submitAdditional(@RequestBody SubmitRequest request) {
        return ResponseEntity.ok(testService.submitAdditional(request));
    }

    // 결과 조회
    @GetMapping("/result/{sessionId}")
    public ResponseEntity<TestResultResponse> getResult(@PathVariable Long sessionId) {
        return ResponseEntity.ok(testService.getResult(sessionId));
    }
}