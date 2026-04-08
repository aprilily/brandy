package com.brandy.brandy.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    private String content;

    private String axis; // "EI", "NS", "TF", "JP"

    private String direction; // "POSITIVE", "NEGATIVE"

    private boolean isAdditional; // false=기본문항, true=추가문항
}