# Todo 애플리케이션

이 프로젝트는 간단한 Todo 애플리케이션으로, Ktor를 사용한 백엔드와 Next.js를 사용한 프론트엔드로 구성되어 있습니다.

## 📜 프로젝트 개요 및 목적

본 프로젝트는 최신 웹 기술 스택을 활용하여 기본적인 CRUD 기능을 갖춘 Todo 리스트 애플리케이션을 구현하는 것을 목표로 합니다. 이를 통해 Ktor와 Next.js의 연동 방법을 학습하고, 풀스택 애플리케이션 개발의 전체적인 흐름을 이해할 수 있습니다.

## 🛠️ 기술 스택

### Backend

- **언어**: Kotlin
- **프레임워크**: Ktor
- **데이터베이스**: MySQL
- **ORM**: Exposed
- **Connection Pool**: HikariCP
- **빌드 도구**: Gradle

### Frontend

- **언어**: TypeScript
- **프레임워크**: Next.js (App Router)
- **UI 라이브러리**: React
- **스타일링**: Tailwind CSS
- **패키지 매니저**: npm

### 공통

- **컨테이너**: Docker (Docker Compose)

## 📂 프로젝트 구조

```
.
├── backend/         # Ktor 백엔드 소스 코드
│   ├── build.gradle.kts
│   └── src/
├── docker-compose.yml # 데이터베이스 환경 설정
└── frontend/        # Next.js 프론트엔드 소스 코드
    ├── package.json
    └── app/
```

- **`backend/`**: 데이터베이스 연동, API 엔드포인트 등 서버 관련 로직이 포함되어 있습니다.
- **`frontend/`**: 사용자 인터페이스와 클라이언트 측 로직이 포함되어 있습니다.
- **`docker-compose.yml`**: 개발 환경에 필요한 MySQL 데이터베이스를 Docker 컨테이너로 실행합니다.

## 🚀 설치 및 실행 방법

### 1. 사전 준비

- JDK 11 이상
- Gradle
- Node.js 및 npm
- Docker 및 Docker Compose

### 2. 데이터베이스 실행

프로젝트 루트 디렉터리에서 아래 명령어를 실행하여 MySQL 데이터베이스를 실행합니다.

```bash
docker-compose up -d
```

### 3. 백엔드 실행

`backend` 디렉터리로 이동하여 Gradle을 통해 서버를 실행합니다.

```bash
cd backend
./gradlew build
./gradlew run
```

서버는 기본적으로 `8080` 포트에서 실행됩니다.

### 4. 프론트엔드 실행

`frontend` 디렉터리로 이동하여 npm을 통해 개발 서버를 실행합니다.

```bash
cd frontend
npm install
npm run dev
```

개발 서버는 기본적으로 `3000` 포트에서 실행됩니다.

## ⚙️ 환경 변수 설정

### 백엔드

백엔드의 데이터베이스 연결 정보는 `backend/src/main/resources/application.conf` 파일에 하드코딩되어 있습니다.

```hocon
database {
    driverClassName = "com.mysql.cj.jdbc.Driver"
    jdbcUrl = "jdbc:mysql://db:3306/jules_todo?useSSL=false&serverTimezone=UTC"
    user = "user"
    password = "password"
}
```

- `docker-compose.yml`에 설정된 값과 동일하게 맞추어져 있습니다. 필요시 이 파일을 수정하여 데이터베이스 연결 정보를 변경할 수 있습니다.

### 프론트엔드

프론트엔드에서 API 서버 주소 등 환경 변수가 필요한 경우, `frontend` 디렉터리에 `.env.local` 파일을 생성하여 관리할 수 있습니다.

```
NEXT_PUBLIC_API_URL=http://localhost:8080
```

## 📄 API 엔드포인트 문서

현재 구현된 API 엔드포인트는 다음과 같습니다.

| Method | Path | 설명 |
|--------|------|------|
| `GET` | `/` | "Hello World!" 메시지를 반환합니다. (테스트용) |

> 추후 Todo 관련 API (CRUD)가 추가될 예정입니다.

## 👨‍💻 개발 가이드

프로젝트에 기여하기 위한 기본적인 가이드라인입니다.

- **브랜치 전략**: `feature/기능이름` 형식으로 브랜치를 생성하여 작업합니다.
- **커밋 메시지**: Conventional Commits 규칙을 따르는 것을 권장합니다.
- **코드 스타일**: 각 디렉터리에 설정된 Linter (ESLint 등)의 규칙을 준수합니다.

---
프로젝트에 대한 문의나 제안 사항이 있다면 언제든지 이슈를 등록해주세요.
