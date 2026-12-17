# 오늘의 감성 (안드로이드 앱)

하루 한 번 폰 배경화면(홈·잠금화면)을 나이대와 취향에 맞는 감성 사진, 장소 소개, 짧은 글귀 카드로 바꿔 주는 앱. 사용자는 앱을 열지 않아도 잠금화면에서 그날의 카드를 받는다.

## 역할 분담

- Claude: 코드 작성, 빌드 확인
- M: 코드 검토, 실기기 테스트, 서명 키 보관, Play Console 작업
- 기능은 마일스톤 단위로만 진행한다. 한 마일스톤이 끝나면 실기기 확인을 받은 뒤 다음으로 넘어간다.
- 마일스톤 목록, 진행 상황, 미결정 사항은 `ROADMAP.md`에 있다.

## 기술 스택과 버전

- Kotlin + Jetpack Compose (Material 3), Gradle Kotlin DSL, 버전 카탈로그 `gradle/libs.versions.toml`
- AGP 9.5.3 (내장 Kotlin 사용, `org.jetbrains.kotlin.android` 플러그인을 따로 적용하지 않음), Kotlin 2.5.0, Gradle 9.9.3
- minSdk 26, **targetSdk 36** (Play 신규 앱 요건), compileSdk 37.2 (최신 androidx가 요구)
- 패키지 이름 `com.gamsung.today`는 임시값이다. **첫 Play Console 업로드 전에 확정**해야 하며 그 뒤로는 바꿀 수 없다.
- 이후 마일스톤에서 쓸 것: WorkManager(하루 1회 예약), WallpaperManager(배경화면), Glance(홈 위젯)

## 빌드 (이 리눅스 PC)

- JDK 17: `/home/rr/Android/jdk-17`, SDK: `/home/rr/Android/Sdk` (`local.properties`에 지정, git 제외)
- 빌드: `JAVA_HOME=/home/rr/Android/jdk-17 ./gradlew :app:assembleDebug`
- 폰 설치: `JAVA_HOME=/home/rr/Android/jdk-17 ./gradlew :app:installDebug` (USB 디버깅 연결 필요)

## 원칙

- **앱 사용 기록 원본은 기기 밖으로 보내지 않는다.** 서버로 보내는 것은 나이대와 취향 요약값뿐이다.
- 서버가 죽어도 폰에 저장해 둔 카드로 배경화면 교체는 계속되어야 한다.
- 다른 앱의 검색 기록은 읽을 수 없으므로 개인화 신호로 쓰지 않는다.
- `QUERY_ALL_PACKAGES`를 쓰지 않는다. 사용 정보 접근 권한은 선택 기능이며, 거부해도 앱이 정상 동작해야 한다.
- 위치는 대략적 위치나 사용자가 고른 지역만 쓴다.
- 사진은 라이선스가 분명한 출처, 직접 촬영, AI 생성 이미지만 쓰고 출처를 기록한다. 글귀는 기존 시·가사를 쓰지 않고 새로 쓴 것만 쓴다.
- 서명 키(`*.jks`, `*.keystore`, `keystore.properties`)는 저장소에 넣지 않는다.
