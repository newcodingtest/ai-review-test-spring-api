# Testing Policy

## Required Tests

다음 변경에는 테스트를 권장한다.

- 도메인 규칙 변경
- 주문 상태 전이 변경
- 예외 처리 변경
- Application Service 유스케이스 변경
- 조건문 또는 분기 추가
- Repository 조회 조건 변경

## Service Test

OrderService 테스트는 다음을 검증한다.

- 주문 생성
- 주문 조회
- 존재하지 않는 주문 예외
- 주문 취소
- 이미 취소된 주문 예외
- 사용자별 주문 조회

## Controller Test

Controller 변경이 크면 다음을 검증한다.

- request validation
- response format
- HTTP status
- error response

## Review Rule

테스트가 없다는 이유만으로 무조건 BLOCKER로 판단하지 않는다.

비즈니스 규칙 변경인데 테스트가 없으면 MINOR 또는 MAJOR로 검토한다.