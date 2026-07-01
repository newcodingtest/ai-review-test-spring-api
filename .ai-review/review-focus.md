# Review Focus

AI 리뷰어는 다음 항목을 우선 검토한다.

## High Priority

- 실제 버그 가능성
- 예외 처리 누락
- Controller의 비즈니스 로직 포함
- Repository 직접 호출 위치
- Domain 규칙 누락
- 테스트 누락
- 민감정보 로그 출력
- findAll 후 메모리 필터링

## Medium Priority

- 책임 분리
- 네이밍
- 중복 코드
- 불필요한 private method
- DTO 변환 위치

## Low Priority

- 단순 스타일 취향
- 라인 수만 기준으로 한 분리
- 변경사항과 무관한 기존 코드 지적

## Rule

PR 변경사항과 직접 관련 있는 문제만 리뷰한다.

근거가 부족하면 `확인 필요`로 표시한다.