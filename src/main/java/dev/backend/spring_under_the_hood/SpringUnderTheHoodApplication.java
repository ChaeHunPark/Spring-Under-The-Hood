package dev.backend.spring_under_the_hood;

import dev.backend.spring_under_the_hood.core.ApplicationContext;
import dev.backend.spring_under_the_hood.core.ComponentScanner;
import dev.backend.spring_under_the_hood.test.MyController;
import dev.backend.spring_under_the_hood.test.MyService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Set;
//

public class SpringUnderTheHoodApplication {

	public static void main(String[] args) {
		/*
		* 1. 컴포넌트 스캔
		* 	ComponentScanner scanner = new ComponentScanner();
			// 우리가 만든 MyService를 만든 패키지 경로로 넣기
			Set<Class<?>> services = scanner.scan("dev.backend.spring_under_the_hood.test");
			System.out.println("발견된 서비스 목록:");
			for (Class<?> service : services) {
				System.out.println(" Found: " + service.getName());
			}
		*
		* */


		/*
		* // 2. 객체를 애플리케이션 콘텍스트에 등록
		*
		* 		// 1. 컨테이너를 생성하면 내부에서 자동으로 스캔하고 객체까지 만들기
				ApplicationContext context = new ApplicationContext("dev.backend.spring_under_the_hood");

				// 2. 우리가 직접 new MyService()를 하지 않았는데 객체가 나오는지 확인!
				MyService myService = context.getBean(MyService.class);

				if (myService != null) {
					System.out.println(" 컨테이너로부터 " + myService.getClass().getSimpleName() + " 객체를 받음");
					System.out.println("객체 주소값: " + myService);
				}
		*
		* */

		ApplicationContext context = new ApplicationContext("dev.backend.spring_under_the_hood");

		// 컨테이너에서 컨트롤러를 꺼내서 실행!
		MyController controller = context.getBean(MyController.class);
		controller.hello();



	}

}
