# 패션 게시판

Java 21, Spring Boot, Spring MVC, Thymeleaf를 사용합니다.

1. IntelliJ에서 이 폴더의 `pom.xml`을 열고 프로젝트 SDK를 Java 21로 선택합니다.
2. Maven 프로젝트를 다시 불러옵니다.
3. `src/main/java/com/fashion/FashionBoardApplication.java`를 열고 `main()` 왼쪽의 초록색 ▶ 버튼을 누릅니다.
4. http://127.0.0.1:18086/board 에 접속합니다.

내장 Tomcat으로 실행합니다. Maven의 `package`는 실행 가능한 `target/fashion-board.jar`를 만듭니다. 터미널에서는 `java -jar target/fashion-board.jar`로 실행할 수 있습니다.

샘플 글 두 개로 시작합니다. 새 글은 서버 메모리에 저장되며 앱을 재시작하면 사라집니다.
