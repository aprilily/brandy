package com.brandy.brandy.dto;

import lombok.Getter;

@Getter
public class AnswerDto {
    private Long questionId;
    private int score; // 1~5
}