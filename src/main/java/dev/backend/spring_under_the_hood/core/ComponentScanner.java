package dev.backend.spring_under_the_hood.core;

import dev.backend.spring_under_the_hood.annotation.Service;

import java.io.File;
import java.net.URL;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ComponentScanner {

    public Set<Class<?>> scan(String packageName) {
        Set<Class<?>> beanClasses = new HashSet<>();
        // 1. 패키지 경로를 파일 경로 시스템ㅁ으로 변환 (예: dev.backend -> dev/backend)
        String path = packageName.replace('.', '/');

        // 2. 현재 실행 중인 스레드의 ClassLoader를 가져오기
        // ClassLoader는 클래스 파일을 찾고 메모리에 로드하는 핵심 역할을 한다.
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

        try {
            // 3. 변환ㄷ뇐 경로를 통해 실제 리소스(디렉토리 주소를) URL 형태로 받아오기
            URL resource = classLoader.getResource(path);

            if (resource != null) {
                // 4. URL을 파일 시스템 객체(File)로 변환하여 탐색 가능한 디렉토리로 만들기
                File directory = new File(resource.getFile());
                if (directory.exists()) {
                    // 5. 실제 디렉토리 내부를 순회하며 클래스를 찾는 함수
                    scanDirectory(directory, packageName, beanClasses);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return beanClasses;
    }

    private void scanDirectory(File directory, String packageName, Set<Class<?>> beanClasses) {
        // 1. 현재 어떤 디렉토리를 뒤지고 있는지 출력
        System.out.println("\n[탐색 시작] 디렉토리: " + directory.getAbsolutePath());

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                // 2. 폴더를 만났을 때
                System.out.println(" [폴더 발견] " + file.getName() + " -> 하위 탐색 진입");
                scanDirectory(file, packageName + "." + file.getName(), beanClasses);

            } else if (file.getName().endsWith(".class")) {
                // 3. 클래스 파일을 만났을 때
                String simpleName = file.getName();
                String className = packageName + "." + simpleName.replace(".class", "");

                System.out.println(" [파일 분석] " + simpleName + " -> 클래스명 변환: " + className);

                try {
                    Class<?> clazz = Class.forName(className);

                    // 4. 어노테이션 검사 결과 출력
                    if (clazz.isAnnotationPresent(Service.class)) {
                        System.out.println("[매칭 성공] @" + Service.class.getSimpleName() + " 발견 빈 후보에 추가합니다.");
                        beanClasses.add(clazz);
                    } else {
                        System.out.println(" 어노테이션 없음. 건너뜁니다.");
                    }
                } catch (ClassNotFoundException e) {
                    System.err.println("클래스를 로드할 수 없습니다: " + className);
                }
            }
        }
    }
}
