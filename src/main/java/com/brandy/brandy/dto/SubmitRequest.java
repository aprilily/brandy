package com.brandy.brandy.dto;

import java.util.List;

import lombok.Getter;

@Getter
public class SubmitRequest {
    private Long sessionId;
    private List<AnswerDto> answers;
}