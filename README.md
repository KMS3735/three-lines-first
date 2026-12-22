# 세 줄 먼저 (Three Lines First)

**받은 공공 안내문을 찍거나 공유하면, 해야 할 일이 맨 위에 보이는 안드로이드 앱**

종이 안내문을 촬영하거나, 문자·카카오톡·전자고지로 받은 온라인 안내문을 공유하면 AI가 **무슨 안내인지 · 해야 할 일 · 언제까지·얼마·어디서** 세 줄과 **"안 하면"** 경고 한 줄, 할 일 체크박스로 정리해 줍니다. 요약 속 날짜와 금액은 원문과 코드로 한 번 더 대조하고, 읽은 뒤에는 달력 등록 · 전화 · 가족에게 보내기까지 버튼 하나로 이어집니다.

> 2026년 2학기 기초모바일프로그래밍 기말 프로젝트입니다. 아래 기능은 모두 구현되어 있고, 에뮬레이터(API 30)와 실제 기기(Galaxy S24+, S25 Edge)에서 확인했습니다.
> 시연 영상: [youtu.be/St63R4Jrm40](https://youtu.be/St63R4Jrm40) (2분 23초, 가상 안내문으로 전체 기능 시연)
> 프로젝트 계획서: [docs/project-plan.pdf](docs/project-plan.pdf)
> Android Studio 개발 계획서: [docs/android-studio-plan.md](docs/android-studio-plan.md)
> 프로젝트 관리 계획: [docs/github-workflow.md](docs/github-workflow.md)

| 안내문 목록 | 세 줄 요약 | 할 일 · 바로 하기 | 지도에서 보기 |
| :---: | :---: | :---: | :---: |
| <img src="docs/images/screens/main.png" width="200" alt="마감이 급한 안내문이 맨 위에 나오는 목록 화면"> | <img src="docs/images/screens/summary.png" width="200" alt="세 줄과 경고로 정리한 요약 화면"> | <img src="docs/images/screens/todo.png" width="200" alt="할 일 체크박스와 달력, 전화, 공유, 지도 버튼"> | <img src="docs/images/screens/map.png" width="200" alt="기관 위치를 표시한 지도 화면"> |
| 마감이 급한 순서로 | 할 일을 세 줄로 | 버튼 하나로 다음 행동 | 가야 할 곳과 전화 |

## 기획 배경

어르신은 건강검진, 기초연금, 재산세, 장기요양처럼 생활과 바로 이어지는 공공 안내문을 자주 받습니다. 하지만 안내문은 작은 글씨와 행정 용어로 쓰여 있어, 정작 "무엇을, 언제까지, 어떻게" 해야 하는지 찾기 어렵습니다.

| 문제 | 내용 |
| --- | --- |
| **읽기 어려운 안내문** | 작은 글씨, 긴 문장, 법 조항과 행정 용어 사이에 해야 할 일과 마감일이 묻혀 있음 |
| **물어볼 사람이 없음** | 혼자 사는 어르신은 안내문을 대신 읽어 줄 가족이 곁에 없는 경우가 많음 |
| **디지털 도구의 장벽** | 사진을 찍어 AI에 묻는 방법은 질문을 직접 입력하고 긴 답변을 읽어야 해서 오히려 더 어려움 |
| **놓치면 생기는 손해** | 마감일을 놓치면 가산금이 붙거나, 무료 검진·지원금 같은 받을 수 있는 혜택을 잃음 |

세 줄 먼저는 질문을 입력하지 않아도 사진 한 장으로 해야 할 일이 맨 위에 보이도록, 그리고 큰 글씨와 음성으로 읽을 수 있도록 어르신의 눈높이에 맞춰 설계했습니다.

**대상 사용자:** 공공 안내문을 읽기 어려운 어르신과, 멀리서 부모님의 안내문을 함께 챙기는 가족

## 이미 있는 도구와 무엇이 다른가

사용 흐름은 **찍는다 → 읽는다 → 한다** 세 동작으로 끝납니다.

| | 범용 도구 (사진 검색, AI 챗봇) | 세 줄 먼저 |
| --- | --- | --- |
| **사용 방법** | 촬영하고 질문을 직접 입력 | **큰 촬영 버튼 하나** |
| **결과 형식** | 매번 길이와 구성이 다른 긴 답변 | **항상 같은 세 줄 + 경고 + 할 일** |
| **정확성 확인** | 사용자가 스스로 판단 | **날짜·금액 자동 대조, 원문 함께 표시** |
| **개인정보** | 사진 전체가 외부로 전송 | **기기 안에서 가린 텍스트만 전송** |
| **읽은 다음** | 사용자가 기억하고 처리 | **달력 · 전화 · 가족에게 보내기 · 알림** |
| **화면** | 일반 글씨 크기 | **큰 글씨 · 고대비 · 음성 읽어주기** |

## 세 줄 형식

요약은 자유 서술이 아니라 항상 같은 순서와 역할을 갖습니다. 사용자는 매번 같은 자리에서 같은 정보를 찾고, 코드는 각 줄을 따로 검증할 수 있습니다.

| 줄 | 역할 | 예시 · 아파트 관리비 고지서 |
| :---: | --- | --- |
| 1 | **무슨 안내인지** | 아파트 관리비 고지서예요. |
| 2 | **해야 할 일** | 이번 달 관리비를 내셔야 해요. |
| 3 | **언제까지 · 얼마 · 어디서** | 10월 31일까지 152,000원을 은행이나 인터넷뱅킹으로 내요. |
| 경고 | **안 하면** | 기한이 지나면 연체료가 붙을 수 있어요. |
| 할 일 | **체크박스** | □ 관리비 납부하기 |

## 화면

시험용으로 만든 가상 안내문으로 찍은 실제 앱 화면입니다. 전체 흐름은 [시연 영상](https://youtu.be/St63R4Jrm40)에서 볼 수 있습니다.

| 개인정보 동의 | 읽은 글 확인 | 원문 비교 |
| :---: | :---: | :---: |
| <img src="docs/images/screens/consent.png" width="240" alt="개인정보 동의 화면"> | <img src="docs/images/screens/masked-text.png" width="240" alt="개인정보를 가린 글을 보여 주는 화면"> | <img src="docs/images/screens/original.png" width="240" alt="원문 사진과 읽은 글 화면"> |
| 처음 한 번, 무엇이 AI로 가는지<br>알리고 동의를 받음 | 이름, 주민번호, 주소를<br>가린 글만 AI로 보냄 | 찍은 사진과 읽은 글을<br>언제든 확인 |

| 마감 알림 | 큰 글씨 | 고대비 |
| :---: | :---: | :---: |
| <img src="docs/images/screens/notification.png" width="240" alt="마감 알림 두 개가 뜬 알림창"> | <img src="docs/images/screens/large-text.png" width="240" alt="큰 글씨를 켠 요약 화면"> | <img src="docs/images/screens/high-contrast.png" width="240" alt="고대비를 켠 요약 화면"> |
| 3일 전과 당일 아침 9시 | 모든 글씨를 1.4배로 | 색 전체를 바꾸고<br>굵은 테두리 적용 |

## 주요 기능

촬영이나 공유 한 번으로 **찍는다 → 읽는다 → 한다**가 이어집니다.

| 단계 | 기능 | 하는 일 |
| --- | --- | --- |
| **시작** | 개인정보 동의 | 외부 AI로 보내는 정보를 그림으로 안내하고 동의를 받음 |
| **촬영** | 촬영 안내<br>글자 인식<br>개인정보 가림 | 가이드 틀로 찍고, 기기 안에서 글자를 읽은 뒤<br>주민번호·계좌·휴대전화·주소·이름을 가림 |
| **온라인 안내문** | 사진·캡처 불러오기<br>공유로 받기 | 전자고지 화면 캡처나 사진을 불러와 같은 방식으로 읽음<br>문자·카카오톡에서 공유한 글은 글자 인식 없이 바로 요약 |
| **요약** | 세 줄 카드<br>할 일 체크박스<br>원문 함께 보기<br>이해가 안 돼요 | 세 쪽(요약 / 할 일·바로 하기 / 원문)으로 나눠 큰 글씨로 표시<br>"이해가 안 돼요"를 누르면 더 쉬운 말로 다시 요약(체크는 유지)<br>할 일을 다 체크하면 목록에서 "다 했어요"로 내려감 |
| **행동** | 읽어주기<br>달력 등록<br>전화 걸기<br>가족에게 보내기<br>장소 보기 | 버튼 하나로 음성 안내, 마감일 등록,<br>기관 전화, 메신저 공유<br>가야 할 기관을 내 위치와 함께 지도에 표시 |
| **알림** | 마감일 알림 | 마감일 3일 전과 당일 아침 9시에 알림(할 일을 다 했으면 보내지 않음) |
| **설정** | 큰 글씨 · 고대비 · 쉬운 말<br>원문 사진 보관 | 한 번 켜면 모든 화면에 적용<br>고대비는 순백 바탕·순흑 글자·진한 파랑으로 색 전체를 바꿈<br>요약 후 원문 사진을 남길지 선택 |

### 접근성 기준

| 항목 | 기준 |
| --- | --- |
| **글씨 크기** | 본문 20sp 이상, 큰 글씨 모드 28sp 이상 |
| **버튼** | 터치 영역 48dp 이상, 아이콘과 글자를 함께 표시 |
| **색 대비** | 경고 줄은 색과 아이콘을 함께 사용. 고대비 모드는 글자와 바탕 대비 7:1 이상, 그림자 대신 굵은 테두리 |
| **화면낭독기** | 모든 이미지·아이콘 버튼에 `contentDescription`을 달아 TalkBack 지원 |

## 동작 방식

![AI 요약 처리 흐름](docs/images/summary-pipeline.png)

1. **글자 인식과 개인정보 가림은 기기 안에서 처리합니다.** 원문 사진은 외부로 나가지 않고, 가려진 텍스트만 AI에 보냅니다.
2. **AI 응답의 형식을 검사합니다.** 정해진 JSON 형식이 아니거나 필수 줄이 비어 있거나 띄어쓰기가 없으면 화면에 띄우지 않고 다시 요청합니다(모두 합쳐 최대 세 번).
3. **날짜와 금액은 규칙 코드로 대조합니다.** 원문과 요약에서 정규식으로 날짜·금액을 뽑아 같은 형식으로 바꾼 뒤(`2026. 10. 31.`, `10월 31일` → `2026-10-31` / `152,000원`, `15만 2천원` → `152000`), 요약의 값이 모두 원문에 있는지 검사합니다. 없으면 한 번 다시 요약하고, 그래도 다르면 경고 배지를 붙입니다.
4. **마감일이 아닌 날짜를 걸러냅니다.** 원문에 날짜가 여러 개면 "까지", "마감", "기한" 주변 날짜만 마감일로 인정하고, 다르면 경고 배지와 함께 원문 사진을 펼쳐 바로 비교하게 합니다.
5. **최종 판단은 원문 기준입니다.** 요약 화면에는 항상 원문이 함께 표시되고, 전화 버튼으로 기관에 바로 확인할 수 있습니다.

### AI 출력 형식

```json
{
  "line1_what": "아파트 관리비 고지서예요.",
  "line2_todo": "이번 달 관리비를 내셔야 해요.",
  "line3_when_where": "10월 31일까지 152,000원을 은행이나 인터넷뱅킹으로 내요.",
  "warning": "기한이 지나면 연체료가 붙을 수 있어요.",
  "todos": ["관리비 납부하기"],
  "deadline": "2026-10-31",
  "amounts": [152000],
  "phone": "02-123-4567",
  "place": ""
}
```

- 마감일을 `deadline`(`YYYY-MM-DD`)으로 따로 받아 자동 대조, 달력 등록, 마감일 알림에 그대로 씁니다.
- 원문에 없는 내용은 쓰지 않고, 찾을 수 없는 항목은 빈 값으로 둡니다. `phone`은 원문에 있는 번호일 때만 전화 버튼에 씁니다.
- 모양만 맞는 날짜(2월 30일 등)나 빈 줄, 띄어쓰기 없는 문장이 오면 형식 오류로 보고 다시 요청합니다.

## 기술 스택

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Android%20Studio-3DDC84?style=flat-square&logo=androidstudio&logoColor=white" alt="Android Studio">
  <img src="https://img.shields.io/badge/ML%20Kit-4285F4?style=flat-square&logo=google&logoColor=white" alt="ML Kit">
  <img src="https://img.shields.io/badge/Gemini%20API-8E75B2?style=flat-square&logo=googlegemini&logoColor=white" alt="Gemini API">
  <img src="https://img.shields.io/badge/Room-4CAF50?style=flat-square&logo=sqlite&logoColor=white" alt="Room">
  <img src="https://img.shields.io/badge/Retrofit-48B983?style=flat-square&logo=square&logoColor=white" alt="Retrofit">
  <img src="https://img.shields.io/badge/Google%20Maps-4285F4?style=flat-square&logo=googlemaps&logoColor=white" alt="Google Maps">
</p>

| 분야 | 기술 | 쓰는 곳 |
| --- | --- | --- |
| **화면** | XML 레이아웃 · RecyclerView · CardView | 세 줄 카드, 안내문 목록 |
| **촬영 · 글자 인식** | CameraX · ML Kit (한국어) | 가이드 틀 촬영, 기기 안 글자 인식 |
| **온라인 안내문 입력** | Photo Picker · 공유 인텐트 (`ACTION_SEND`) | 사진·캡처 불러오기, 다른 앱에서 공유로 받기 |
| **AI · 통신** | Gemini API · Retrofit | 세 줄 요약, 쉬운 말 재요약 |
| **검증** | 정규식 | 날짜·금액 대조, 개인정보 가림 |
| **저장** | Room · SharedPreferences · 내부 저장소 | 안내문·할 일, 내 모드 설정, 원문 사진 |
| **백그라운드** | Thread · Handler | DB 작업, 화면 갱신 |
| **알림 · 행동** | AlarmManager · TextToSpeech · 암시적 인텐트 | 마감일 알림, 읽어주기, 달력·전화·공유 |
| **위치 · 지도** | Fused Location Provider · Google Maps SDK · Geocoder | 내 위치와 가야 할 기관을 지도에 표시 |

## 프로젝트 구조

```
app/src/main/java/com/kms3735/threelinesfirst/
├── ui/
│   ├── BaseActivity.java        # 모든 화면의 부모: 큰 글씨, 고대비 테마, 낱말 단위 줄바꿈
│   ├── ConsentActivity.java     # 첫 실행 개인정보 동의
│   ├── MainActivity.java        # 안내문 목록: 가장 급한 카드, 마감 개수, 다 했어요
│   ├── NoticeAdapter.java       # 목록 항목(날짜 타일, 남은 날, 할 일 진행)
│   ├── CaptureActivity.java     # 촬영, 사진·공유로 받기, 글자 인식, 가림 확인, 중복 검사
│   ├── ResultActivity.java      # 세 쪽 요약(요약 / 할 일·바로 하기 / 원문), 이해가 안 돼요
│   ├── MapActivity.java         # 장소 지도 (내 위치 + 기관 마커, 전화)
│   └── SettingsActivity.java    # 큰 글씨, 고대비, 쉬운 말, 사진 보관, 알림 설정
├── ocr/                         # OcrHelper (ML Kit 글자 인식), ReadingOrder (읽는 순서 정렬)
├── privacy/PrivacyMasker.java   # 개인정보 가림
├── ai/                          # GeminiApi (Retrofit), SummaryClient (요청·형식 검사·예비 모델), Summary
├── verify/Verifier.java         # 날짜·금액 대조, 마감일·전화번호 추출
├── data/                        # Room: AppDatabase, Notice·Todo 엔티티, NoticeItem, NoticeDao
└── util/                        # DeadlineAlarm (마감일 알림 예약), KeepWords (낱말 단위 줄바꿈, 토스트)

app/src/test/java/.../threelinesfirst/   # 단위 테스트: SummaryClient, Todo, OcrHelper, ReadingOrder, PrivacyMasker, KeepWords, Verifier
app/src/test/resources/ocr/               # 샘플 안내문의 실제 글자 인식 결과
docs/                                     # 계획서, 개발 계획서, 그림, 견본 안내문
```

### 데이터 저장

| 테이블 | 담는 내용 | 주요 열 |
| --- | --- | --- |
| **`notice`** | 안내문 정보 | `maskedText` · `imagePath` · `createdAt` |
| | 세 줄 요약 | `line1What` · `line2Todo` · `line3WhenWhere` · `warning` |
| | 요약 속 값 | `deadline` · `amounts` |
| | 대조 결과 | `checkedCount` · `mismatches` |
| | 행동 연결 | `phone`(원문에 있는 번호만) · `place` |
| **`todo`** | 할 일 체크박스 | `noticeId` · `content` · `done` |

같은 글(`maskedText`)의 안내문을 다시 불러오면 새로 저장하지 않고 저장된 것을 엽니다. 저장된 날짜·금액은 `verify/Verifier`가 뽑아 둔 값이라 목록·알림·달력이 그대로 씁니다.

Room으로 저장하고, DB 작업은 백그라운드 스레드에서 처리합니다. 원문 사진 보관을 끄면 `imagePath` 없이 요약 텍스트만 남습니다. 날짜·금액이 원문과 다른 안내문은 비교할 수 있게 사진을 남깁니다.

## 시작하기

모든 개발과 빌드는 Android Studio에서 진행합니다. 프로젝트 설정, 의존성, 권한, 개발 순서는 [Android Studio 개발 계획서](docs/android-studio-plan.md)에 정리했습니다.

1. 저장소를 클론하고 Android Studio로 엽니다.
   ```bash
   git clone https://github.com/KMS3735/three-lines-first.git
   ```
2. [Google AI Studio](https://aistudio.google.com/)에서 Gemini API 키를 발급받아 `local.properties`에 추가합니다. 이 파일은 Git에 올라가지 않습니다.
   ```properties
   GEMINI_API_KEY=발급받은_키
   ```
3. (선택) 장소 지도를 쓰려면 [Google Cloud 콘솔](https://console.cloud.google.com/)에서 Maps SDK for Android를 켜고 키를 발급받아, 같은 파일에 `MAPS_API_KEY=발급받은_지도_키`로 추가합니다.
4. 카메라 기능을 쓰려면 에뮬레이터 대신 실제 안드로이드 기기에서 실행하는 것을 권장합니다. 에뮬레이터에서는 [docs/samples](docs/samples)의 견본 이미지를 에뮬레이터 화면으로 끌어다 놓고(Downloads 폴더에 저장됨), 앱의 "사진 불러오기"에서 고르면 전체 흐름을 볼 수 있습니다.
5. 단위 테스트: `./gradlew testDebugUnitTest`

**키가 없어도 빌드와 실행은 됩니다.** 다만 다음 기능이 빠집니다.

| 없는 키 | 달라지는 점 |
| --- | --- |
| **Gemini 키** | 글자 인식과 개인정보 가림까지만 되고, 요약 화면에 키가 없다는 안내가 나옴 |
| **지도 키** | "지도에서 보기" 버튼만 숨겨지고, 나머지 기능은 그대로 동작 |

### 견본 안내문

시험용으로 만든 가상 안내문입니다. 이름, 주민등록번호, 주소, 계좌번호는 모두 지어낸 정보입니다.

| 견본 | 마감일 | 금액 |
| --- | --- | --- |
| [아파트 관리비 고지서](docs/samples/01-apartment-fee.png) | 2026-11-25 | 152,000원 |
| [건강검진 안내문](docs/samples/02-health-checkup.jpg) (기울어진 사진) | 2026-12-31 | 무료 |
| [자동차세 고지서](docs/samples/03-car-tax.png) | 2026-12-31 | 169,000원 |
| [과태료 사전통지서](docs/samples/04-parking-fine.png) | 2026-11-20 | 40,000원 (기한 안에 내면 32,000원) |
| [기초연금 신청안내](docs/samples/05-basic-pension.jpg) (기울어진 사진) | 2026-11-28 | 월 최대 342,510원 |
| [독감 예방접종 안내문](docs/samples/06-flu-shot.png) | 2026-12-18 | 무료 |

마감일이 지난 견본은 목록에 "마감이 지났어요"로 나오고 알림은 예약되지 않습니다.

## 개인정보 보호

- 첫 실행 때 어떤 정보가 외부 AI로 전송되는지 안내하고 동의를 받습니다.
- 개인정보는 AI로 보내기 전에 기기 안에서 먼저 가립니다.
- 원문 사진은 외부로 전송하지 않고, 기기에 보관할지도 사용자가 고릅니다.
- 내 위치는 장소 지도를 볼 때 기기 안에서만 쓰고, AI로 보내거나 저장하지 않습니다.
- 사진을 불러올 때는 사진 선택기를 써서, 사용자가 고른 사진 한 장에만 접근합니다. 공유로 받은 글도 똑같이 개인정보를 가린 뒤에만 AI로 보냅니다.
- API 키는 `local.properties`에만 두어 저장소에 올라가지 않습니다. 앱에는 하루 30번 요청 제한이 있습니다. 실제 배포라면 키를 앱이 아닌 서버(Firebase AI Logic 등)에 두어야 합니다.
- 요약은 이해를 돕기 위한 참고용이며, 효력은 항상 원문을 따릅니다.
