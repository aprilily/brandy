-- EI 축 기본 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('파티나 모임에서 먼저 대화를 시작하는 편이다.', 'EI', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('많은 사람들 속에 있으면 에너지가 충전되는 느낌이다.', 'EI', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('혼자 있는 시간이 사람들과 어울리는 시간보다 편하다.', 'EI', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('처음 만난 사람과도 쉽게 이야기를 나눌 수 있다.', 'EI', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('주목받는 상황이 부담스럽게 느껴진다.', 'EI', 'NEGATIVE', false);

-- NS 축 기본 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('새로운 아이디어나 개념에 대해 생각하는 걸 즐긴다.', 'NS', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('검증된 방식보다 새로운 방법을 시도하는 걸 선호한다.', 'NS', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('추상적인 주제보다 구체적이고 실용적인 것에 더 관심이 간다.', 'NS', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('상상력이 풍부하다는 말을 자주 듣는 편이다.', 'NS', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('일상의 루틴을 바꾸는 것이 불편하게 느껴진다.', 'NS', 'NEGATIVE', false);

-- TF 축 기본 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('친구가 고민을 털어놓을 때 위로보다 현실적인 조언을 먼저 하고 싶다.', 'TF', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('갈등 상황에서 상대방의 감정을 먼저 헤아리려 한다.', 'TF', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('결정을 내릴 때 감정보다 논리와 근거를 중요하게 생각한다.', 'TF', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('다른 사람이 힘들어하면 내 일처럼 마음이 쓰인다.', 'TF', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('비효율적이더라도 팀원의 감정을 맞춰주는 게 맞다고 생각한다.', 'TF', 'POSITIVE', false);

-- JP 축 기본 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('일을 시작하기 전에 계획을 먼저 세우는 편이다.', 'JP', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('마감 기한보다 훨씬 미리 준비를 끝내는 편이다.', 'JP', 'POSITIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('계획보다는 그때그때 상황에 맞게 행동하는 게 더 편하다.', 'JP', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('정리되지 않은 환경에서도 크게 불편함을 느끼지 않는다.', 'JP', 'NEGATIVE', false);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('약속이나 규칙은 반드시 지켜야 한다고 생각한다.', 'JP', 'POSITIVE', false);

-- EI 추가 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('주말에는 사람들과 어울리는 것보다 혼자만의 시간이 더 좋다.', 'EI', 'NEGATIVE', true);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('대화할 때 내가 먼저 말을 꺼내는 편이다.', 'EI', 'POSITIVE', true);

-- NS 추가 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('미래의 가능성보다 현재의 현실에 집중하는 편이다.', 'NS', 'NEGATIVE', true);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('글을 읽을 때 행간의 의미를 찾으려 한다.', 'NS', 'POSITIVE', true);

-- TF 추가 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('옳고 그름보다 상대방의 기분을 더 중요하게 여긴다.', 'TF', 'POSITIVE', true);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('감정적인 호소보다 논리적인 근거가 나를 더 설득한다.', 'TF', 'NEGATIVE', true);

-- JP 추가 문항
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('여행을 갈 때 일정을 꼼꼼하게 짜는 편이다.', 'JP', 'POSITIVE', true);
INSERT INTO QUESTION (content, axis, direction, is_additional) VALUES ('즉흥적인 변화가 스트레스보다 즐거움으로 느껴진다.', 'JP', 'NEGATIVE', true);