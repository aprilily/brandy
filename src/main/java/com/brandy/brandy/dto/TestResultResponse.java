package com.brandy.brandy.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TestResultResponse {
    private String status;        // "COMPLETED" or "NEED_ADDITIONAL"
    private String mbtiType;      // 결과 나왔을 때
    private List<String> additionalAxes;  // 추가문항 필요한 축
    private List<QuestionDto> additionalQuestions; // 추가 문항 목록

    @Getter
    @AllArgsConstructor
    public static class QuestionDto {
        private Long questionId;
        private String content;
        private String axis;
    }
}