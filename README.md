# fashion-board — 개인 배포 실습 프로젝트

Spring Boot 기반의 웹 애플리케이션을 직접 구현하고, 빌드부터 서버 실행 및 배포까지의 과정을 경험하기 위해 시작한 개인 프로젝트입니다.

패션 게시판을 주제로 기본 기능을 구현하면서 개발 환경과 운영 환경의 차이, 서버 설정 및 배포 과정에서 발생하는 문제를 직접 확인하는 것을 목표로 합니다.

**현재 상태:** 기본 게시판 기능 구현 및 배포 실습 진행 중. MySQL 연동과 코디 조합 기능은 이후 개발 예정입니다.

---

# 패션 게시판

오늘 입은 코디와 스타일링 팁을 공유하는 패션 SNS의 첫 단계입니다. 현재 버전에서는 게시글을 작성하고 목록과 상세 화면에서 볼 수 있습니다. 코디 조합 캔버스와 MySQL 연동은 이후 개발 범위입니다.

## 구현 기능

- 샘플 게시글 2개와 최신 등록순 게시글 목록
- 게시글 상세 보기
- 데일리, 스트리트, 미니멀, 포멀 카테고리 중 하나를 선택해 글 작성
- 제목과 본문 필수 입력 확인 및 길이 제한(제목 80자, 본문 3,000자)

새 글은 서버 메모리에 저장되며, 앱을 재시작하면 샘플 글만 남습니다.

## 기술 스택

Java 21 · Spring Boot 4.0.10 · Spring MVC · Thymeleaf · Maven · 내장 Tomcat

## IntelliJ에서 실행

1. 저장소를 복제합니다.

   ```bash
   git clone https://github.com/parkjeungwook/fashion-board.git
   ```

2. IntelliJ IDEA의 **File → Open**에서 복제한 `fashion-board` 폴더를 열고 Project SDK를 **JDK 21**로 설정합니다. Maven 프로젝트를 불러옵니다.
3. [FashionBoardApplication.java](src/main/java/com/fashion/FashionBoardApplication.java)를 열고 `main()` 왼쪽의 **▶ 실행** 버튼을 누릅니다.
4. 서버 시작 로그가 나오면 [http://127.0.0.1:18086/board](http://127.0.0.1:18086/board)로 접속합니다.

내장 Tomcat이 함께 시작됩니다. 별도 Tomcat 설치나 DB 설정 없이 실행할 수 있습니다.

### 터미널에서 실행

JDK 21과 Maven이 설치된 환경에서, 복제한 프로젝트 폴더를 열고 아래 명령을 실행합니다.

```bash
mvn package
java -jar target/fashion-board.jar
```

기본 주소와 포트는 [application.properties](src/main/resources/application.properties)에 설정되어 있습니다. 서버는 기본값으로 이 PC에서만 접속할 수 있습니다.
