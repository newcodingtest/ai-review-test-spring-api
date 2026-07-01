
# Package Role Map

## com.example.aireviewtest.api

HTTP API 계층이다.

- Controller를 둔다.
- Request/Response DTO를 둔다.
- 비즈니스 로직을 작성하지 않는다.
- Repository를 직접 호출하지 않는다.

## com.example.aireviewtest.application

Application Service 계층이다.

- 유스케이스 흐름을 조율한다.
- Domain 객체와 Repository interface를 사용한다.
- Controller나 HTTP DTO에 의존하지 않는다.

## com.example.aireviewtest.domain

Domain 계층이다.

- Order, OrderStatus 같은 핵심 도메인 모델을 둔다.
- 도메인 규칙을 포함한다.
- Spring Web, DB 구현체, 외부 API에 의존하지 않는다.

## com.example.aireviewtest.infrastructure

Infrastructure 계층이다.

- Repository 구현체를 둔다.
- 저장소 구현 세부사항을 담당한다.

## com.example.aireviewtest.common

공통 예외, 공통 응답, 공통 핸들러를 둔다.

- 특정 도메인 로직을 과도하게 넣지 않는다.