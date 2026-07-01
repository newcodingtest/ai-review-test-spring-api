# Class Role Rules

## OrderController

역할:

- HTTP 요청 수신
- Request DTO 검증
- OrderService 호출
- Response DTO 변환

금지:

- Repository 직접 호출
- 주문 취소 가능 여부 판단
- Order 상태 직접 변경
- 외부 API 호출

## OrderService

역할:

- 주문 생성 유스케이스 처리
- 주문 조회 유스케이스 처리
- 주문 취소 유스케이스 처리
- OrderRepository interface 사용

주의:

- 비즈니스 규칙은 가능하면 Order 도메인 객체에 위임한다.
- 외부 시스템 연동이 생기면 별도 Client/Adapter로 분리한다.

## Order

역할:

- 주문 상태 관리
- 주문 취소 규칙 처리
- 주문 수량 검증

금지:

- Repository 호출
- Controller/DTO 의존
- 외부 API 호출

## OrderRepository

역할:

- 주문 저장소 추상화
- domain 계층에 interface로 존재한다.

## InMemoryOrderRepository

역할:

- 테스트용 인메모리 저장소 구현
- 실제 운영 DB 구현이 아니다.