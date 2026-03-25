package dev.backend.spring_under_the_hood.test;

import dev.backend.spring_under_the_hood.annotation.Autowired;
import dev.backend.spring_under_the_hood.annotation.Service;

@Service
public class MyController {
    @Autowired
    private MyService myService; // 우리가 만든 컨테이너가 이걸 채워준다.

    public void hello() {
        System.out.println(" 컨트롤러 하이!");
        myService.doSomething();
    }
}
