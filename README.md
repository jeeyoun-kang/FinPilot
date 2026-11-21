# FinPilot

목표 기반 자산증식 코치 에이전트. 텔레그램 봇으로 조회·조작한다.

## 기술 스택

- Java 21
- Spring Boot 4.2.0
- Gradle 9.9.2 (Kotlin DSL)
- telegrambots 10.3.0 (long polling)

## 시작하기

### 요구 사항

- JDK 21
- 텔레그램 봇 토큰 ([@BotFather](https://t.me/BotFather)에서 발급)

### 환경 변수

| 이름 | 설명 |
|---|---|
| `TELEGRAM_BOT_TOKEN` | 텔레그램 봇 토큰 |

### 실행

```powershell
$env:TELEGRAM_BOT_TOKEN = "발급받은_토큰"
.\gradlew.bat bootRun
```

### 테스트

```powershell
.\gradlew.bat test
```
