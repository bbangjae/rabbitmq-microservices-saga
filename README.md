# RabbitMQ 기반 마이크로서비스 학습 프로젝트

RabbitMQ를 활용한 메시지 기반 마이크로서비스 통신 학습을 위한 실습 프로젝트입니다.
## 프로젝트 개요

Order, Product, Payment 서비스 간 메시지 큐를 통한 주문 처리 시스템 구현

## 기술 스택

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring AMQP** - RabbitMQ 통합
- **RabbitMQ** - 메시지 브로커
- **Jackson** - JSON 직렬화/역직렬화
- **Gradle** - 빌드 도구

## 아키텍처

### 정상 흐름
```
Client
  │
  ▼
Order Service ─(market.product)─> Product Service ─(market.payment)─> Payment Service
```

### 에러 처리 (Saga Rollback)
```
Order Service <─(market.err.order)─ Product Service <─(market.err.product)─ Payment Service
     │                                    │                                    │
  [주문취소]                          [재고복구]                           [결제실패]
```

### 서비스 구성

- **Order Service** (포트: 8080)
  - 주문 생성 및 관리
  - Product Queue로 메시지 발행

- **Product Service** (포트: 8081)
  - 재고 검증
  - Payment Queue로 메시지 발행
  - 실패 시 Error Queue로 롤백 메시지 발행

- **Payment Service** (포트: 8082)
  - 결제 처리
  - 실패 시 Error Queue로 롤백 메시지 발행

## 주요 기능

- **메시지 기반 통신**: RabbitMQ를 통한 서비스 간 느슨한 결합
- **Saga 패턴**: 순차적 처리 및 실패 시 에러 전파


