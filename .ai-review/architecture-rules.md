# Architecture Rules

## Layer Rules

프로젝트는 다음 계층을 사용한다.

- api
- application
- domain
- infrastructure
- common

## API Layer

`api` 계층은 HTTP 요청과 응답을 처리한다.

허용 책임:

- Request DTO 검증
- Application Service 호출
- Response DTO 변환

금지 책임:

- 비즈니스 규칙 판단
- Repository 직접 호출
- 외부 API 직접 호출
- 트랜잭션 경계 관리

## Application Layer

`application` 계층은 유스케이스 흐름을 조율한다.

허용 책임:

- Domain 객체 조회
- Domain 메서드 호출
- Repository interface 사용
- 유스케이스 단위 흐름 조율

금지 책임:

- HTTP request/response 객체 의존
- infrastructure 구현체 직접 의존
- 복잡한 도메인 규칙을 절차적으로 중복 구현

## Domain Layer

`domain` 계층은 핵심 도메인 모델과 규칙을 가진다.

허용 책임:

- 도메인 상태 관리
- 도메인 규칙 검증
- Repository interface 정의

금지 책임:

- Spring Web 의존
- DB/JPA 구현 세부사항 의존
- 외부 API 의존

## Infrastructure Layer

`infrastructure` 계층은 외부 세부 구현을 담당한다.

허용 책임:

- Repository 구현
- 외부 시스템 연동
- 저장소 세부 구현

## Dependency Rule

의존 방향은 다음을 따른다.

```text
api → application → domain
infrastructure → domain
```
domain은 api, application, infrastructure에 의존하지 않는다.