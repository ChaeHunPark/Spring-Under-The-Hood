package dev.backend.spring_under_the_hood.annotation;


import java.lang.annotation.*;

@Target(ElementType.TYPE) // 클래스에 붙일 수 있게 설정
@Retention(RetentionPolicy.RUNTIME) // 실행 중에도 정보를 읽을 수 있게 설정
public @interface Service { // @interface 자바에서 어노테이션 타입을 선언할 때 사용하는 특수한 키워드
}
