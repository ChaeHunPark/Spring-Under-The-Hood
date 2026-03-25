# 🏗️ Spring-Under-The-Hood
> **"Don't just use it, Prove it."**
> 스프링 부트의 편리함 뒤에 숨겨진 핵심 메커니즘을 자바 순수 API(Reflection, Proxy, Multi-threading)만으로 직접 구현하며 엔지니어링 역량을 증명하는 프로젝트입니다.

---

## 🎯 프로젝트 철학
1. **No Spring Boot Dependency**: 초기 단계에서는 스프링 라이브러리를 일절 사용하지 않고 `Pure Java`로 로직을 구현합니다.
2. **Mechanism Proof**: 구현된 기능이 실제 스프링의 동작 방식과 일치함을 `JUnit5` 테스트 코드로 증명합니다.
3. **Deep Dive over Surface**: 단순 사용법이 아닌, 프레임워크 설계자의 시각에서 "왜 이렇게 설계했는가?"에 답합니다.

---

## 🗺️ 엔지니어링 로드맵 (Full-Stack Backend Core)

### 🟢 Phase 1. IoC/DI Container (객체 관리의 본질)
- [ ] **Custom Annotation**: `@Service`, `@Repository`, `@Autowired` 직접 정의
- [ ] **Component Scan**: Reflection API를 이용한 패키지 내 클래스 동적 탐색 및 인벤토리 구축
- [ ] **Dependency Injection**: 생성자 주입 및 필드 주입 메커니즘 구현 (순환 참조 방어 전략 포함)
- [ ] **Bean Lifecycle**: 빈 생성-의존성 주입-초기화(`@PostConstruct`) 과정의 생명주기 관리

### 🟡 Phase 2. AOP & Proxy (횡단 관심사 분리)
- [ ] **Dynamic Proxy**: `JDK Dynamic Proxy`를 활용한 인터페이스 기반 부가 기능 주입
- [ ] **Bytecode Manipulation**: `CGLIB` 라이브러리 원리 파악 및 클래스 기반 프록시 생성
- [ ] **Declarative Transaction**: `@Transactional`을 인식하여 Connection 관리 및 커밋/롤백 자동화 구현

### 🟠 Phase 3. Mini-JPA (데이터 패러다임 불일치 해결)
- [ ] **Persistence Context**: `Map` 기반 1차 캐시 및 엔티티 매니저 구현
- [ ] **Dirty Checking**: 스냅샷 비교를 통한 변경 감지 및 자동 업데이트 SQL 생성
- [ ] **Write-behind**: 트랜잭션 커밋 시점에 쿼리를 모아 쏘는 쓰기 지연 저장소 구현

### 🔴 Phase 4. Security & Auth (보안 아키텍처 설계)
- [ ] **Filter Chain**: 서블릿 필터를 활용한 순차적 보안 검증 프로세스 설계
- [ ] **Stateless Auth**: JWT 생성, 파싱, 서명 검증 로직 직접 구현 (Library-free)
- [ ] **Context Holder**: `ThreadLocal`을 활용하여 요청 전체에서 사용자 정보를 공유하는 전역 컨텍스트 구축

### 🔵 Phase 5. High Availability & Performance (확장성)
- [ ] **Distributed Caching**: Redis를 연동한 세션 공유 및 데이터 캐싱 전략
- [ ] **Concurrency Control**: Redis 기반의 분산 락(Distributed Lock) 구현으로 동시성 이슈 해결

---

## 🧪 기술 증명 기록 (Proof of Concept)
*각 단계별 구현 코드와 상세한 분석 내용은 아래 링크에서 확인할 수 있습니다.*
* [Phase 1: 리플렉션으로 만든 DI 컨테이너와 스프링의 차이점 분석](./docs/phase1.md)
* [Phase 2: 프록시 내부 호출 시 AOP가 적용되지 않는 이유 코드로 증명하기](./docs/phase2.md)

---

## 🛠 Tech Stack
- **Language**: Java 17+
- **Build Tool**: Gradle
- **Test**: JUnit 5, AssertJ
- **Database**: H2 (In-memory), MySQL
- **NoSQL**: Redis

---

## 💡 시작하기
1. 이 레포지토리를 클론합니다.
2. `src/test/java`에 있는 각 단계별 '증명 테스트'를 실행해 봅니다.
3. 직접 구현한 컨테이너를 통해 프레임워크 없이 구동되는 로직을 확인하세요.