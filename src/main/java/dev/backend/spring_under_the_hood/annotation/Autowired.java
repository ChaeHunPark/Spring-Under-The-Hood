package dev.backend.spring_under_the_hood.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD) // 필드(변수)에 붙일 수 있게 설정
@Retention(RetentionPolicy.RUNTIME)
public @interface Autowired {
}
