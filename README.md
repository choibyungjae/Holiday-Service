# Holiday Service - 플랜잇스퀘어 백엔드 개발 과제

외부 API(Nager.Date)를 이용하여 최근 5년(2020~2025)의 전 세계 공휴일 데이터를  
저장 · 조회 · 삭제 · 재동기화하는 Mini Service입니다.

---

## 기술 스택

- Java 21
- Spring Boot 3.4
- Spring Web / WebFlux (WebClient)
- Spring Data JPA (Hibernate)
- H2 Database
- OpenAPI 3 (Swagger UI)
- JUnit5 (선택)
- Scheduler (선택)

---

## Swagger UI:
http://localhost:8080/swagger-ui/index.html

---

## 실행 방법

```bash
./gradlew clean bootRun