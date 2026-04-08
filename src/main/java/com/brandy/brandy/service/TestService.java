package com.brandy.brandy.service;

import com.brandy.brandy.domain.*;
import com.brandy.brandy.dto.*;
import com.brandy.brandy.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TestService {

    private final QuestionRepository questionRepository;
    private final TestSessionRepository testSessionRepository;
    private final AnswerRepository answerRepository;
    private final TestResultRepository testResultRepository;

    // 애매한 구간 기준
    private static final int AMBIGUOUS_MIN = 13;
    private static final int AMBIGUOUS_MAX = 17;

    // 세션 시작 + 기본 20문항 반환
    @Transactional
    public Map<String, Object> startTest() {
        TestSession session = new TestSession();
        testSessionRepository.save(session);

        List<Question> questions = questionRepository.findByIsAdditionalFalse();

        List<TestResultResponse.QuestionDto> questionDtos = questions.stream()
                .map(q -> new TestResultResponse.QuestionDto(
                        q.getQuestionId(), q.getContent(), q.getAxis()))
                .collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("sessionId", session.getSessionId());
        result.put("questions", questionDtos);
        return result;
    }

    // 답변 제출 + 추가문항 필요 여부 판단
    @Transactional
    public TestResultResponse submitAnswers(SubmitRequest request) {
        TestSession session = testSessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("세션 없음"));

        // 답변 저장
        for (AnswerDto dto : request.getAnswers()) {
            Question question = questionRepository.findById(dto.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("문항 없음"));
            answerRepository.save(new Answer(session, question, dto.getScore()));
        }

        // 축별 점수 계산
        Map<String, Integer> scores = calculateScores(session.getSessionId());

        // 애매한 축 찾기
        List<String> ambiguousAxes = findAmbiguousAxes(scores);

        if (ambiguousAxes.isEmpty()) {
            // 바로 결과 저장
            return saveAndReturnResult(session, scores);
        } else {
            // 추가 문항 반환
            List<TestResultResponse.QuestionDto> additionalQuestions = new ArrayList<>();
            for (String axis : ambiguousAxes) {
                List<Question> extras = questionRepository.findByAxisAndIsAdditionalTrue(axis);
                extras.forEach(q -> additionalQuestions.add(
                        new TestResultResponse.QuestionDto(q.getQuestionId(), q.getContent(), q.getAxis())));
            }
            return new TestResultResponse("NEED_ADDITIONAL", null, ambiguousAxes, additionalQuestions);
        }
    }

    // 추가 문항 제출
    @Transactional
    public TestResultResponse submitAdditional(SubmitRequest request) {
        TestSession session = testSessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("세션 없음"));

        for (AnswerDto dto : request.getAnswers()) {
            Question question = questionRepository.findById(dto.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("문항 없음"));
            answerRepository.save(new Answer(session, question, dto.getScore()));
        }

        Map<String, Integer> scores = calculateScores(session.getSessionId());
        return saveAndReturnResult(session, scores);
    }

    // 결과 조회
    public TestResultResponse getResult(Long sessionId) {
        TestResult result = testResultRepository.findByTestSession_SessionId(sessionId)
                .orElseThrow(() -> new RuntimeException("결과 없음"));

        return new TestResultResponse("COMPLETED", result.getMbtiType(), null, null);
    }

    // ── 내부 메서드 ──

    private Map<String, Integer> calculateScores(Long sessionId) {
        List<Answer> answers = answerRepository.findByTestSession_SessionId(sessionId);

        Map<String, Integer> scores = new HashMap<>();
        scores.put("EI", 0);
        scores.put("NS", 0);
        scores.put("TF", 0);
        scores.put("JP", 0);

        Map<String, Integer> counts = new HashMap<>();
        counts.put("EI", 0);
        counts.put("NS", 0);
        counts.put("TF", 0);
        counts.put("JP", 0);

        for (Answer answer : answers) {
            String axis = answer.getQuestion().getAxis();
            int score = answer.getScore();

            // 역방향이면 점수 뒤집기
            if ("NEGATIVE".equals(answer.getQuestion().getDirection())) {
                score = 6 - score;
            }

            scores.put(axis, scores.get(axis) + score);
            counts.put(axis, counts.get(axis) + 1);
        }

        return scores;
    }

    private List<String> findAmbiguousAxes(Map<String, Integer> scores) {
        List<String> ambiguous = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            int score = entry.getValue();
            if (score >= AMBIGUOUS_MIN && score <= AMBIGUOUS_MAX) {
                ambiguous.add(entry.getKey());
            }
        }
        return ambiguous;
    }

    private TestResultResponse saveAndReturnResult(TestSession session, Map<String, Integer> scores) {
        String mbti = determineMbti(scores);

        TestResult result = new TestResult(
                session,
                mbti,
                scores.get("EI"),
                scores.get("NS"),
                scores.get("TF"),
                scores.get("JP")
        );
        testResultRepository.save(result);

        return new TestResultResponse("COMPLETED", mbti, null, null);
    }

    private String determineMbti(Map<String, Integer> scores) {
        String ei = scores.get("EI") > 15 ? "E" : "I";
        String ns = scores.get("NS") > 15 ? "N" : "S";
        String tf = scores.get("TF") > 15 ? "F" : "T";
        String jp = scores.get("JP") > 15 ? "J" : "P";
        return ei + ns + tf + jp;
    }
}