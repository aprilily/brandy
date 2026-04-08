package com.brandy.brandy.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class TestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resultId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private TestSession testSession;

    private String mbtiType; // "INFP", "ESTJ" 등

    private int eiScore;
    private int nsScore;
    private int tfScore;
    private int jpScore;

    public TestResult(TestSession testSession, String mbtiType,
                      int eiScore, int nsScore, int tfScore, int jpScore) {
        this.testSession = testSession;
        this.mbtiType = mbtiType;
        this.eiScore = eiScore;
        this.nsScore = nsScore;
        this.tfScore = tfScore;
        this.jpScore = jpScore;
    }
}