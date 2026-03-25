package dev.backend.spring_under_the_hood.test;

import dev.backend.spring_under_the_hood.annotation.Service;

@Service
public class MyService {
    // 이 클래스는 나중에 나의 컨테이너에 의해 자동으로 발견!
    public void doSomething() {
        System.out.println("Service: Logic Executed!");
    }
}
