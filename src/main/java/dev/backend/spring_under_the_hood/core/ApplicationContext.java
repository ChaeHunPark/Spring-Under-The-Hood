package dev.backend.spring_under_the_hood.core;

import dev.backend.spring_under_the_hood.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ApplicationContext {
    // 생성된 빈(객체)들을 보관하는 저장소
    private final Map<String, Object> beanRegistry = new HashMap<>();
    private final ComponentScanner scanner = new ComponentScanner();

    public ApplicationContext(String basePackage) {
        // 1. 패키지 스캔으로 빈 후보 클래스들 찾음
        Set<Class<?>> beanClasses = scanner.scan(basePackage);

        // 2. 찾아낸 클래스들을 인스턴스화하여 저장소에 등록
        createBeans(beanClasses);
    }

    private void createBeans(Set<Class<?>> beanClasses) {
        for (Class<?> clazz : beanClasses) {
            try {
                // 리플렉션의 꽃, 기본 생성자를 찾아 새로운 인스턴스를 생성
                Object instance = clazz.getDeclaredConstructor().newInstance();

                // 클래스 이름을 키로하여 저장 (단순화)
                beanRegistry.put(clazz.getName(), instance);
                System.out.println("[빈 등록 완료] " + clazz.getSimpleName() + " 객체가 생성되어 컨테이너에 보관됨.");

            }catch (Exception e) {
                System.out.println("[빈 생성 실패] " + clazz.getName() + " : " + e.getMessage());
            }
        }
        // 객체 생성이 모두 끝난 후, 의존성 주입 시작
        injectDependencies();
    }

    private void injectDependencies() {
        for (Object bean : beanRegistry.values()) {
            // 해당 객체의 모든 필드를 가져옴
            for (java.lang.reflect.Field field : bean.getClass().getDeclaredFields()) {
                // 필드에 @Autowired가 붙어있으면?
                if(field.isAnnotationPresent(Autowired.class)) {
                    Object dependency = beanRegistry.get(field.getType().getName());
                    if(dependency != null) {
                        try {
                            field.setAccessible(true); // private 필드에도 접근 가능하게 허용
                            field.set(bean, dependency); // 실제 객체 주입
                            System.out.println(" [DI 주입] " + bean.getClass().getSimpleName() +
                                    " -> " + field.getName());

                        }catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    // 컨테이너에서 객체를 꺼내쓰는 메서드
    public <T> T getBean(Class<T> clazz) {
        return clazz.cast(beanRegistry.get(clazz.getName()));
    }
}
