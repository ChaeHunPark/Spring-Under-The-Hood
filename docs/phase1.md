# 📑 Phase 1: Core Engine 상세 모듈 리뷰

## 1. @Service 및 @Autowired (Custom Annotations)
* **설계 의도**: 프레임워크가 관리할 대상(Bean)과 자동 연결이 필요한 지점(Injection Point)을 식별하기 위한 메타데이터 표식이다.
* **핵심 포인트**:
  * `@Retention(RetentionPolicy.RUNTIME)`을 통해 컴파일 이후 실행 시점에도 리플렉션 API가 어노테이션 정보를 읽을 수 있도록 보장하였다.
  * `@Target` 설정을 통해 각각 클래스(TYPE)와 필드(FIELD)로 사용처를 제한하여 설계 의도에 맞는 안정적인 사용을 강제하였다.
  * **Insight**: 어노테이션 자체는 로직이 없는 마커일 뿐이며 이를 해석하고 동작시키는 주체는 컨테이너임을 명확히 이해하였다.

---

## 2. ComponentScanner (The Map Maker)
* **설계 의도**: 지정된 패키지 경로를 탐색하며 빈 등록 후보가 되는 클래스 파일을 찾아내는 탐색 엔진이다.
* **핵심 포인트**:
  * **ClassLoader 활용**: `getResource()`를 통해 논리적인 패키지명을 물리적인 OS 파일 경로로 치환하여 파일 시스템에 접근하였다.
  * **Recursive Traversal**: 재귀 함수를 구현하여 하위 패키지의 깊이에 상관없이 모든 .class 파일을 누락 없이 수집하는 스캔 메커니즘을 완성하였다.
  * **Filtering**: `isAnnotationPresent()`를 이용해 @Service가 붙은 클래스만 선별적으로 추출하여 효율적인 빈 후보군을 형성하였다.

---

## 3. ApplicationContext (The IoC Container)
* **설계 의도**: 객체의 생성부터 소멸까지 생명주기를 담당하고 싱글톤(Singleton)으로 객체를 관리하는 중앙 통제소이다.
* **핵심 포인트**:
  * **Singleton Registry**: `Map<String, Object>` 형태의 저장소를 구현하여 애플리케이션 전역에서 객체가 단 한 번만 생성되고 공유되도록 설계하였다.
  * **Reflection Instantiation**: `getDeclaredConstructor().newInstance()`를 통해 개발자가 직접 `new`를 호출하는 대신 컨테이너가 런타임에 동적으로 객체를 생성하는 제어의 역전(IoC)을 실현하였다.
  * **Two-Phase Lifecycle**: 빈의 생성과 의존성 주입 단계를 명확히 분리하여 주입 시점에 대상 객체가 존재하지 않아 발생하는 오류를 방지하였다.

---

## 4. Dependency Injection (The Bridge)
* **설계 의도**: 객체 간의 결합을 코드에서 직접 맺어주는 것이 아니라 컨테이너가 런타임에 자동으로 연결해주는 조립기 역할이다.
* **핵심 포인트**:
  * **Encapsulation Bypass**: `field.setAccessible(true)`를 사용하여 private 필드의 벽을 허물고 의존성을 주입하였다. 이는 프레임워크가 객체 구조에 깊이 관여하여 개발 생산성을 높이는 핵심 기술이다.
  * **Type-Based Mapping (String Key)**: 필드의 타입 명칭(`field.getType().getName()`)을 기반으로 빈 저장소에서 적절한 객체를 찾아 매핑하는 로직을 통해 의존성 관계를 완성하였다.

---

### 💡 최종 회고 (Final Insight)
이번 Phase 1 구현을 통해 스프링은 거대한 리플렉션 기반의 자동화 엔진이라는 실체를 파악하였다. 단순히 도구를 사용하는 단계를 넘어 도구가 왜 그렇게 설계되었는지 그 물리적 매커니즘을 직접 경험한 중요한 과정이었다.