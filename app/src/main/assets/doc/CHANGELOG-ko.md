******

### 릴리스 기록

******

# v2.1.2

###### 2026/12/05

* `수정` 플러그인 모양과 시스템의 밝기 모드가 다를 때 (예: 시스템은 라이트, 플러그인은 AutoJs6를 따라 다크) 콜드 스타트 시 먼저 시스템의 밝기 모드와 언어로 표시된 뒤 플러그인 모양으로 바뀌던 문제; 이제 플러그인이 마지막 AutoJs6 언어, 밝기 모드, 테마 색을 기억해 콜드 스타트의 첫 화면부터 그대로 표시하며, Android 12 이상에서는 모양을 시스템에도 알려 설치 후 두 번째 실행부터 시작 화면도 처음부터 플러그인 모양으로 표시됩니다 (Android 11 이하의 시작 화면은 여전히 시스템 모드를 따릅니다)
* `수정` 프랑스어와 스페인어 화면 문구의 나머지 부분에도 빠져 있던 악센트 기호를 추가했습니다
* `개선` 사용 설명과 README에 Google 계정의 브라우저 로그인은 이 프로젝트가 Google에 등록한 테스트 사용자만 쓸 수 있음을 명시하고, 다른 Gmail 계정에는 앱 비밀번호나 스크립트에서 제공하는 액세스 토큰을 안내함
* `개선` autojs6.com으로 연결되던 링크를 GitHub 주소로 변경함 (해당 도메인은 2027년 3월에 만료됨)

# v2.1.1

###### 2026/11/20

* `수정` 릴리스 기록 항목 안의 이름 양쪽에 불필요한 백틱이 더 이상 표시되지 않습니다
* `수정` 프랑스어와 스페인어 화면 문구 일부에 빠져 있던 악센트 기호를 추가했습니다
* `개선` 버전 기록 페이지를 릴리스 기록 페이지로 바꾸고 버전별로 펼치거나 접을 수 있음: 접으면 날짜와 분류별 항목 수를 보여 주고, 펼치면 분류 이름을 한 번만 표시하고 그 아래에 항목을 나열함; 모두 한꺼번에 펼치거나 접을 수 있으며 열 때는 최신 버전이 펼쳐지고 부제목에 플러그인 이름이 표시됨
* `개선` 플러그인 센터의 사용 설명을 시작하기, 주요 기능, 스크립트에서 사용하기, 요구 사항, 자주 묻는 질문의 다섯 부분으로 다시 작성했습니다
* `의존성` Jetpack Compose BOM 2026.09.00을 추가했습니다 (릴리스 기록 페이지)
* `의존성` 공유 빌드 플러그인을 버전 1.9.0 -> 1.9.7로 업그레이드했습니다

# v2.1.0

###### 2026/10/21

* `기능` 독립 서명 앱이 직접 제공한 자격 증명으로 메일 서비스에 연결, 저장된 계정과 백그라운드 감시는 호스트 서명으로 보호

# v2.0.1

###### 2026/10/16

* `수정` 아랍어 화면에서 3-Stamp Mail의 글자 순서가 더 이상 뒤바뀌지 않습니다 (예: Stamp Mail-3)
* `개선` 플러그인 센터 아이콘에 Icon Studio에서 조정한 크기, 위치, 밝은 이미지와 어두운 이미지 및 원형 배경을 적용하고 재생성 가능한 원본과 매개변수를 유지
* `개선` Android 앱 정보 아이콘에 Icon Studio의 그림과 밝은 배경 및 어두운 배경을 사용하고 플러그인 센터의 투명 그림과 기존 런처 옵션을 유지

# v2.0.0

###### 2026/10/03

* `힌트` 새 패키지 io.github.supermonster003.autojs6.plugin.three.stamp.mail은 Angus Mail과 별도로 설치됩니다. 계정, 설정과 감시는 자동 이전되지 않으므로 다시 설정하고 로그인하세요. 기존 앱은 유지할 수 있습니다. AutoJs6 6.8.0 build 5316 이상이 필요합니다
* `힌트` 플러그인 센터에서 3-Stamp Mail을 사용 설정하세요. 이전 앱과 새 앱이 모두 사용 설정되어 있다면 3-Stamp Mail을 우선 메일 플러그인으로 선택하세요
* `기능` 설정에서 밝은색, 어두운색, 자동 (기본값) 또는 투명 배경 런처 아이콘을 선택합니다. 자동 색상과 투명도는 런처 지원에 따라 달라집니다.
* `수정` 업데이트 후에도 런처 항목은 하나이며 이전에 명시적으로 선택한 아이콘을 유지합니다. 호스트 모양을 백그라운드에서 읽어 편집 중인 선택을 방해하지 않습니다.
* `수정` Android 7의 밝은 모드에서 어두운 탐색 모음을 유지하여 시스템 탐색 버튼의 가독성을 확보
* `개선` 앱 이름을 3-Stamp Mail로 변경하고 패키지, 플러그인 ID, 저장소와 배포 파일 이름을 갱신
* `개선` 앱과 런처에 새로운 밝은 테마 및 어두운 테마 봉투 그림을 적용하고 네 가지 런처 아이콘 선택을 유지
* `개선` 언어, 다크 모드, 테마 색상과 런처 아이콘 설정을 중립 배경, 테마를 따르는 컨트롤과 확인 대화상자로 통일했습니다. 기본 제공 색상이나 HEX/RGB 색상을 적용 전에 미리 볼 수 있으며 취소하면 저장된 설정이 유지됩니다.
* `개선` 런처와 플러그인 센터 아이콘의 시각적 크기를 통일하고 투명 배경과 흑백 또는 중성 회색조 적용

# v1.2.1

###### 2026/09/22

* `수정` 세션을 닫을 때 감시의 `closed` 이벤트 사유가 항상 `closed` 가 됩니다: 이전에는 세션의 작업 스레드가 일부 감시를 먼저 `session-closed` 로 중지할 수 있었습니다 (API 24 에뮬레이터의 connected 스위트에서 한 번 발생).
* `개선` 릴리스 빌드에도 관리자의 Google OAuth 2.0 클라이언트 id (2026-09-22 에 등록한 Android 클라이언트) 가 담겨 Gmail 프리셋에서 "Google 로 로그인 (브라우저)" 를 제공합니다. Google 프로젝트는 테스트 상태이므로 프로젝트의 테스트 사용자만 로그인할 수 있고 그 갱신 토큰은 7 일 후 만료됩니다 (이후 "다시 로그인" 을 표시합니다); 다른 Google 계정에는 Google 의 접근 거부 페이지가 표시되며, 토큰과 앱 비밀번호 경로는 그대로입니다.

# v1.2.0

###### 2026/09/22

* `힌트` 브라우저 로그인은 해당 제공업체의 OAuth 2.0 클라이언트 id 를 담은 빌드에서만 제공됩니다 (관리자의 등록 정보는 빌드 시 Git 이 무시하는 `oauth-clients.properties` 에서 읽습니다). 이것이 없는 빌드는 토큰과 앱 비밀번호 경로를 유지하며 인증 방식 대화 상자에서 그렇게 말합니다. Google 클라이언트는 Google Cloud 프로젝트의 민감한 scope 검증을 통과해야 임의의 계정으로 로그인할 수 있으며, 그 전까지 Google 은 프로젝트의 테스트 사용자로 제한합니다.
* `기능` Google 및 Microsoft 계정의 브라우저 로그인 (메일 로드맵 P9): 계정 편집기는 Gmail 프리셋에 "Google 계정으로 로그인 (브라우저)", Outlook.com 및 Microsoft 365 프리셋에 "Microsoft 계정으로 로그인 (브라우저)" 를 제공합니다. 로그인은 Custom Tab (대체는 아무 브라우저) 에서 제공업체 페이지를 열고 PKCE (`S256`) 와 무작위 `state` 를 담은 OAuth 2.0 인증 코드 요청을 보내며, 리디렉션 (`<applicationId>://oauth2/microsoft`, 또는 Google 의 역순 클라이언트 id 스킴) 은 `OAuthRedirectActivity` 에 도착하여 대기 중인 로그인 화면으로 전달됩니다. 화면은 `state` 가 일치하지 않는 리디렉션을 거부하고, HTTPS 로 토큰 엔드포인트에서 코드를 교환하며 (`HttpsFormPoster`, 플러그인의 유일한 HTTP 클라이언트), id 토큰에서 주소를 미리 채웁니다
* `기능` 토큰 저장과 갱신: 브라우저 로그인의 토큰은 계정 저장소의 새 종류 `OAUTH2` 인 암호화 레코드 하나입니다 (Binder 필드에도 `mail.accounts.list()` 에도 절대 나타나지 않음). 계정 문서는 `oauth` 객체 (`provider`, `authorizedAt`, `expiresAt`, `needsReauth`) 를 가지며 `mail.accounts.list()` 가 이를 보고합니다. 그 별칭의 모든 세션 (스크립트, 연결 테스트, 백그라운드 감시) 은 `AccountSecrets` 에서 액세스 토큰을 받으며, 5 분 미만 남으면 새로 고침 토큰으로 갱신합니다 (계정별 직렬화). 갱신이 거부되면 (`invalid_grant`) 레코드에 `needsReauth` 가 표시되고 세션은 `AUTH_FAILED` ("sign in again") 로 실패하며 계정 페이지는 해당 계정 옆에 "다시 로그인 필요" 를 표시합니다
* `기능` 계정 페이지 작업 "다시 로그인" (새 브라우저 로그인을 같은 레코드에 저장) 과 "로그인 취소" (레코드의 토큰을 즉시 취소 표시로 바꾸고 Google 에 새로 고침 토큰 취소를 요청하며 다시 로그인할 때까지 계정이 작동하지 않음). `gmail`, `outlook`, `office365` 프리셋의 `authHint` 는 브라우저 로그인을 먼저 언급합니다 (`providers.json` 버전 4). 11 개 언어에 35 개의 새 문자열. JVM 테스트: PKCE, 인증 요청과 리디렉션 파싱, 스크립트화된 전송에 대한 토큰 클라이언트, 토큰 문서, 제공업체 표, 빌드의 클라이언트와 리디렉션 URI, `AccountSecrets` (갱신, 거부 표시, 취소된 레코드, 지우기), 계정 옵션 / 폼 / 계정 문서의 `oauth` 객체

# v1.1.0

###### 2026/09/21

* `힌트` 1.1.0 에 백그라운드 감시가 추가되었습니다 (메일 로드맵 P8): 설정의 감시 페이지는 스크립트가 실행되지 않는 동안에도 포그라운드 서비스로 저장된 계정의 감시를 유지하고 AutoJs6 의 "메일 도착 시" 작업을 깨웁니다. 이 작업과 감시 선택기는 메일 계약 버전 2 를 포함한 호스트 빌드 (AutoJs6 6.8.0 빌드 5282 이후) 가 필요합니다. 이전 호스트에서는 페이지에 AutoJs6 를 깨울 수 없다고 표시되며 새 메일은 감시의 기록 목록에만 남습니다. 이 기능은 네 가지 권한을 추가하며 각 이유는 README 보안 절에 있습니다: FOREGROUND_SERVICE 와 FOREGROUND_SERVICE_SPECIAL_USE (감시 서비스), POST_NOTIFICATIONS (상주 알림, 감시를 켤 때만 요청), RECEIVE_BOOT_COMPLETED (감시 페이지의 부팅 시 시작 스위치, 기본 꺼짐).
* `기능` 백그라운드 감시 (메일 로드맵 P8): 설정에 감시 페이지가 추가되어 저장된 계정에 최대 16 개의 감시 (`MAX_TRIGGERS`) 를 설정할 수 있습니다. 각 감시는 이름, 계정 별칭, 폴더, 모드 (자동, IDLE 또는 간격이 있는 폴링), 선택적 보낸 사람 / 제목 필터를 가지며 no-backup 디렉터리의 `mail-triggers/triggers.json` 에 저장됩니다. `specialUse` 포그라운드 서비스 `MailWatchService` 는 스크립트가 실행되지 않는 동안 P5 워처로 활성 감시를 실행하고 (서버가 푸시하면 IDLE, 아니면 폴링, 백오프 재연결, 네트워크 변경 시 즉시 재연결) 낮은 우선순위 알림 하나를 표시합니다. 새 메일은 감시의 기록 목록 (최근 100 개의 봉투 요약, `MAX_TRIGGER_RECORDS`, 본문 없음) 에 추가되고 페이지는 연결 상태, 마지막 오류, 기록, 재연결 동작을 보여 줍니다. 부팅 시 시작 스위치 (기본 꺼짐) 는 재부팅 후 서비스를 다시 시작하는 `BOOT_COMPLETED` 리시버를 활성화합니다
* `기능` 메일 계약 버전 2 (`IMailPlugin.openTrigger` / `listTriggers`, `IMailTrigger`, `IMailTriggerCallback`, 기능 플래그 `backgroundWatch`): 호스트는 generation 과 선택적 필터로 설정된 감시를 구독하고 즉시 현재 상태를 받은 뒤 `onStatus` (stopped, connecting, connected 또는 failed 와 이유 및 마지막 오류) 와 일치하는 메일마다 `onMail(generation, seq, event)` 를 받습니다. `mail` 이벤트는 감시 id, 별칭, 주소, 폴더, 메일 봉투, `receivedAt` 를 담습니다. 감시당 구독자는 최대 4 (`MAX_TRIGGER_SUBSCRIBERS`), 비활성 또는 존재하지 않는 감시와 사용할 수 없는 옵션은 이유가 `refused` 인 `stopped` 상태로 거부되고, `update` 는 구독자의 필터를 교체하며 `stop` 은 구독만 끝냅니다. 살아 있는 구독자가 없으면 각 이벤트는 `PLUGIN` 서명 권한 뒤의 AutoJs6 로 명시적 브로드캐스트 `org.autojs.autojs6.action.MAIL_TRIGGER` 로 전달되어 스크립트가 실행 중이 아니어도 호스트의 "메일 도착 시" 작업을 시작합니다 (API 37 AVD 의 `MailTriggerBinderTest`; `TriggerStoreTest`, `TriggerFilterTest`, `TriggerConfigTest`, `TriggerDocumentsTest`)
* `기능` 메일 코어에 페이지, 서비스, Binder 가 공유하는 트리거 문서와 규칙 (`TriggerConfig`, 보낸 사람과 제목 부분 문자열을 대소문자 구분 없이 비교하는 `TriggerFilter`, `TriggerOptions`, `TriggerStatusDocument`, `TriggerEventDocument`, `TriggerRecord`) 과 상한 `MAX_TRIGGERS`, `MAX_TRIGGER_SUBSCRIBERS`, `MAX_TRIGGER_RECORDS`, `MIN_TRIGGER_INTERVAL_MS` (3 초, 호스트의 작업별 스로틀) 가 추가되었고, 워처는 `onConnected` 를 보고하여 백그라운드 감시가 폴더를 연 즉시 `connected` 를 표시합니다

# v1.0.1

###### 2026/09/21

* `수정` OAuth 2.0 토큰을 쓰는 Outlook.com 의 POP3 (메일 로드맵 P6 제공자 매트릭스, 2026-09-21): 서버가 Angus Mail 이 기본으로 보내는 한 줄 형식의 `AUTH XOAUTH2 <base64>` 에 `-ERR Protocol error. Connection is closed.` 로 답하고 연결을 끊어 `outlook` 프리셋의 POP3 계정이 `AUTH_FAILED` 로 실패했습니다; 제공자 프리셋에 `pop3Xoauth2TwoLine` (카탈로그 버전 3, `outlook` 과 `office365` 에서 true) 을 추가하고, 메일 코어는 이 프리셋들과 프리셋 없이 입력된 Microsoft POP3 호스트에 대해 명령만 먼저 보낸 뒤 서버의 `+` 계속 응답 후에 base64 응답을 보냅니다 (`Pop3OAuthScriptedTest` 5 건; 실제 계정으로 JVM 과 API 33 실기기에서 검증)
* `개선` 제공자 매트릭스의 Outlook.com 열 (메일 로드맵 P6) 과 P5 기기 행을 관리자의 Entra 공용 클라이언트 등록으로 얻은 토큰으로 개인 계정 하나에서 실행: 세션 테스트, 폴더 (역할은 관례적 이름에서, SPECIAL-USE 없음), 보내기 (`sentCopy = server`, Message-ID 는 서버가 다시 씀), 목록 (약 7 초 후 표시), 서버 검색 (모든 키 적중; 중국어 제목도 정확히 적중하지만 2300 통의 받은 편지함에서 서버가 수 분 소요), 본문, 첨부, 플래그 (사용자 키워드는 저장되지 않음), 폴더 생성, `MOVE`, 감시 (IDLE 이 제출 후 약 10 초 안에 푸시, 일곱 제공자 중 가장 빠름), POP3 (5 자 UIDL, 방금 보낸 메일도 표시) 와 정리 (보낸 사본을 UID 로 지정 가능) 모두 통과; Redmi (API 33) 에서 baseline / 플러그인 강제 종료 / Wi-Fi 끄기 세 시나리오가 9 에서 14 초에 도착하고 이벤트 순서는 Gmail 과 같음; 프리셋 notes, README, 증거 파일에 차이를 기록 (Microsoft 가 최근 개인 사서함에 주는 `535 5.7.139 SmtpClientAuthentication is disabled for the Mailbox` 거부 포함)

# v1.0.0

###### 2026/09/19

* `힌트` 첫 정식 릴리스: 메일 코어, Binder 계약, 스크립트 API `mail`, 설정 페이지와 저장된 계정, 새 메일 감시, 그리고 TLS, 문자 집합, 제공자, 수명 주기, 적대적 입력, 비밀 감사, 성능 매트릭스가 증거와 함께 완료되었습니다 (ROADMAP.md P0 부터 P6). AutoJs6 6.8.0 (빌드 5282) 이상이 필요합니다.
* `기능` 플러그인 식별자 `angus-mail` (엔진 `mail`), INFO 서비스, Wake Activity, 그리고 `org.autojs.plugin.MAIL` 서비스; 해당 `IMailPlugin` Binder 는 플러그인 정보, 기능, 공급자 및 저장된 계정 목록과 세션 봉투에 응답 (개별 작업은 P2 에서 구현)
* `기능` Eclipse Angus Mail 기반 메일 코어: SSL 또는 STARTTLS를 쓰는 IMAP / POP3 / SMTP 세션 속성, 비밀번호와 XOAUTH2 인증, SMTP 전송과 IMAP 받은 편지함 나열을 로컬 GreenMail 서버에서 검증
* `기능` 메일 코어 계정 계층 (로드맵 P2.1): Gmail, Outlook.com, Microsoft 365, QQ, 163, 126, iCloud, Yahoo, Sina, Aliyun 프로바이더 프리셋, 프로토콜별 타임아웃, `tls.trustAll`, IMAP `ID` 명령, 마스킹된 `debug` 트레이스를 갖춘 계정 옵션; 세션은 지연 연결하고 유휴 연결을 끊으며 끊김 후 재연결; `session.test` 는 Binder 를 통해 엔드포인트별 기능과 왕복 시간을 반환
* `기능` 발신 (로드맵 P2.2): `mail.send` 는 to / cc / bcc / replyTo, 텍스트와 HTML 본문 (`multipart/alternative`), 호스트가 전달한 디스크립터에서 읽는 첨부 파일과 인라인 이미지 (`multipart/mixed` / `multipart/related`), 사용자 정의 헤더, 우선순위, `inReplyTo` / `references` 와 날짜를 지원; 수신자, 첨부, 헤더 상한과 헤더 인젝션 거부; `saveToSent` 는 프로바이더가 자동 저장하지 않을 때만 IMAP 으로 사본을 추가; `messages.append` 는 초안을 저장하고 UID 를 반환; 실제 기기에서 QQ 메일과 Gmail 로 검증
* `기능` 수신 (로드맵 P2.3): `folders.list` (트리, special-use 역할은 LIST / XLIST 속성 또는 관례적 이름에서 취득, 개수는 선택), `folders.status` / `create` / `delete` / `rename`; `messages.list` 는 UID 를 커서로 사용하고 (`before` / `after`) `order` 와 `unseenOnly` 를 지원하며 엔벨로프만 가져옴 (`hasAttachments` 는 BODYSTRUCTURE 로 판정); `messages.search` 는 쿼리 JSON (`from` / `to` / `subject` / `body` / `text` / 날짜 / 플래그 / 크기 / `header` / `messageId` / `uid` 와 `and` / `or` / `not`) 을 IMAP SEARCH 로 컴파일하고 서버가 거부하면 클라이언트에서 필터링 (`fallback`); `messages.get` 은 텍스트와 HTML 본문 (HTML 만 있는 메일은 텍스트를 파생), 전체 헤더, `partId` 가 있는 첨부 목록, 인라인 상한 (`bodyTruncated` / `bodyParts`) 과 `includeRaw` 를 반환; `attachments.download` 와 `messages.raw` 는 호스트의 디스크립터로 진행률과 함께 스트리밍; `messages.setFlags` / `move` / `copy` / `delete` / `expunge`; 문자 집합 복원은 GBK / GB 18030 / ISO-2022-JP, 선언되지 않았거나 알 수 없는 문자 집합, 원시 8비트 헤더와 RFC 2231 / 2047 파일 이름을 다루며 파일 이름을 정제; IMAP `ID` 명령을 모든 연결에서 전송 (163 / 126은 식별되지 않은 연결을 거부), 서버가 `UID EXPUNGE`를 해석하지 못하면 폴더 전체 `EXPUNGE`로 대체; 실제 기기에서 QQ 메일, 163 메일, Gmail로 검증
* `기능` POP3 (로드맵 P2.4): `receive: "pop3"` 계정은 같은 작업으로 유일한 `INBOX` 를 읽고 `uid` 는 UIDL 문자열: `folders.list` 는 `INBOX` 만 반환 (개수는 선택), `messages.list` 는 UIDL 커서로 페이징하며 헤더만 가져옴 (`TOP`), `messages.search` 는 클라이언트에서 헤더를 최신순으로 필터링하고 `limit` 개가 채워지면 중단 (후보 최대 200개, 각각 `TOP` 왕복 1회), `messages.get` / `messages.raw` / `attachments.download` 는 메일 전체를 다운로드, `messages.delete` 는 `DELE` 를 보내고 메일함을 닫을 때 확정; 플래그, 이동, 복사, expunge, 추가, `folders.status` / `create` / `delete` / `rename`, `unseenOnly` 와 본문 검색은 연결 전에 `UNSUPPORTED_OPERATION` 을 반환; 실제 기기에서 QQ 메일로 검증
* `기능` Binder 세션 제어 (로드맵 P2.5): 설치되어 있고 이 플러그인과 같은 키로 서명된 AutoJs6 호스트만 세션을 열거나 저장된 계정을 나열할 수 있음 (그 외에는 `SecurityException`, MCP Server 플러그인과 같은 규칙); 요청과 응답 봉투는 `MAX_ENVELOPE_BYTES` 이내, 오류 메시지는 `MAX_ERROR_MESSAGE_BYTES` 이내; 각 세션은 호출을 순서대로 실행하고 실행 중인 호출 뒤에 최대 `MAX_QUEUED_CALLS` 개를 대기시키며 그 이상은 `LIMIT_EXCEEDED` 로 거부; `cancel` 은 대기 중인 호출에 즉시 응답하고 실행 중인 호출은 소켓을 닫아 중단하므로 응답 없는 서버에서 읽기 시간 초과까지 기다리지 않음; `close` 는 보류 중인 모든 호출에 `SESSION_CLOSED` 로 응답; `getStatus` 는 `queued` 와 `active` 를 보고; 작업 표는 각 작업이 지원하는 수신 프로토콜을 명시하므로 POP3 계정은 인자 해석 전에 거부됨; 기능 목록은 `append` 와 `clientSearchFallback` 을 알림
* `기능` 10개 언어의 README, 플러그인 센터 안내, 변경 로그
* `기능` 저장된 계정 저장소 (로드맵 P4.1): 플러그인에 저장한 계정은 비밀이 없는 계정 문서와 Android Keystore 마스터 키로 AES-256-GCM 암호화한 비밀번호 또는 액세스 토큰을 함께 보관; 인증 데이터가 별칭, 비밀 종류, 문서를 묶으므로 디스크에서 수정되거나 옮겨진 레코드는 더 이상 복호화되지 않음; 레코드는 `noBackupFilesDir` (이미 백업에서 제외) 에 두고 파일 잠금 아래에서 원자적으로 기록하며, 비밀은 사용 후 지워지는 `CharArray` / `ByteArray` 버퍼만 거침; 별칭은 앞뒤 공백을 제거하고 NFC 정규화하며 대소문자를 구분하지 않음
* `기능` 저장된 계정 세션 (로드맵 P4.3): `openSession` 이 별칭 형태 (`accountAlias`) 를 받아 플러그인 프로세스 안에서 비밀을 복호화하므로 `mail.connect('alias')` 는 Binder 로 자격 증명을 전혀 실어 나르지 않음; `listSavedAccounts` 는 저장된 계정마다 별칭, 주소, 사용자 이름, 제공자, 인증 방식, 수신 프로토콜, 엔드포인트, 기본 표시를 비밀 없이 반환; 기능 집합에 `savedAccounts` 추가
* `기능` 설정 화면 (로드맵 P4.2): 런처 아이콘이 계정 목록을 열어 저장된 계정마다 주소, 제공자, 수신 프로토콜, 인증 방식을 표시하고 편집, 연결 테스트, 기본 설정 및 해제, 삭제를 제공; 계정 편집 화면은 제공자 프리셋을 자동 입력하거나 IMAP / POP3 / SMTP 서버를 암호화 방식과 포트까지 직접 받고, 비밀번호 또는 액세스 토큰을 입력란에서 사용 후 지워지는 `CharArray` 로 바로 읽으며, 편집 시 비워 두면 저장된 비밀을 유지하고, 저장 전에 입력한 서버로 `session.test` 를 실행해 프로토콜별 결과와 소요 시간을 디스크에 쓰지 않고 표시; 화면은 AutoJs6 호스트의 테마, 야간 모드, 언어를 따르고 다시 생성된 편집 화면은 비밀을 제외한 모든 항목을 복원
* `기능` 설정 진입점 (로드맵 P4.3): AutoJs6 호스트는 내보낸 `org.autojs.plugin.MAIL_SETTINGS` 액티비티를 통해 계정 목록을 열며, 이 액티비티는 플러그인 권한을 요구하고 매개변수 없는 요청만 받아 즉시 종료함; 기능 집합은 `mailSettingsVersion` 1 을 알림; 런처 진입점 자체는 이 권한을 갖지 않음
* `기능` 릴리스 기록 (로드맵 P4.5): 설정 화면과 정보 화면에서 릴리스 기록 페이지를 열 수 있으며, 내용은 플러그인에 포함된 현재 언어의 변경 기록 (번역이 없으면 영어) 에서 그려지고 버전마다 날짜와 태그가 붙은 항목을 가진 카드로 표시; 플러그인은 자체 업데이트 확인을 하지 않으며 업데이트는 AutoJs6 플러그인 센터를 따름
* `기능` 배터리 최적화 안내 (로드맵 P4.6): 설정 화면은 시스템이 백그라운드에서 이 플러그인을 중단할 수 있는지 표시하고 (`PowerManager.isIgnoringBatteryOptimizations`), 무엇이 바뀌는지 설명한 뒤 `ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` 로 시스템 대화 상자를 엶; 따라서 매니페스트는 `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` 를 선언; 시작 시 아무것도 요청하지 않으며 이 제외에 의존하는 기능도 없음
* `기능` 새 메일 감시, IMAP IDLE (로드맵 P5): 메일 코어는 전용 연결에서 `IMAPFolder.idle` 로 폴더를 감시하고, IDLE 을 24 분마다 갱신하며, 도착한 메일을 UID 로 (봉투, 또는 요청 시 본문까지) 정확히 한 번 가져오고, 끊김 후에는 지수 백오프 (1 s 에서 5 min 까지, 지터 포함) 로 재연결하며, 폴더의 UIDVALIDITY 가 바뀌면 `resync` 를 보고; IDLE 이 없는 서버나 3 회 연속 실패한 IDLE 은 `mode` 이벤트와 함께 감시를 폴링으로 전환; 세션은 최대 `MAX_WATCHES_PER_SESSION` 개의 감시를 보유하고 세션과 함께 닫음
* `기능` 새 메일 감시, 폴링 (로드맵 P5): `mode: "poll"` 감시는 `pollIntervalMs` 마다 (기본 60 s, 최소 `MIN_POLL_INTERVAL_MS`, 최대 1 시간) 폴링 사이에 유지되는 연결로 폴더를 UID 로 비교; POP3 계정은 항상 폴링되며, 폴링마다 한 번 로그인하여 UIDL 로 비교하므로 메일드롭은 그 사이에 잠기지 않고, 추가만 보고하고 삭제는 보고하지 않음; 첫 폴링은 스냅샷만 찍고 밀린 메일을 보고하지 않음
* `기능` Binder 를 통한 새 메일 감시 (로드맵 P5): `IMailSession.watch` 는 메일 코어의 감시 위에 감시를 열고 즉시 응답 (세션이 닫혔거나, `MAX_WATCHES_PER_SESSION` 에 도달했거나, 옵션을 쓸 수 없거나, 호스트의 콜백이 이미 죽은 경우 null 을 반환하고 이유는 세션 상태에 기록); 이벤트는 전달 스레드에서 호스트의 `generation` 과 1 부터 세는 `seq` 를 담아 호스트의 `oneway` 콜백에 도달하고, 호스트가 소비를 멈추면 `MAX_WATCH_QUEUE` 개 이벤트의 큐는 하나의 `resync` 로 접히며, `MAX_ENVELOPE_BYTES` 를 넘는 이벤트는 본문 없이 또는 `resync` 로 나가고, `stop`, 세션 닫기, 호스트 사망은 모두 단 하나의 `closed` 이벤트로 감시를 끝내며, 기본 네트워크의 변경이나 손실은 실행 중인 감시를 즉시 재연결하고, 기능 목록은 이제 `idle` 을 알림
* `수정` 제공업체 프리셋 (로드맵 P3.2): 163 Mail과 126 Mail은 SMTP로 보낸 모든 메일의 사본을 서버에 보관하므로 두 프리셋의 `autoSavesSent`를 true로 바꾸고, 기본 `saveToSent`가 `已发送`에 두 번째 사본을 추가하지 않도록 했습니다 (실제 163 계정으로 확인: `saveToSent: false`로 보낸 메일이 몇 분 뒤 보낸 편지함에 나타남)
* `수정` 공유 빌드 플러그인 1.8.3을 통해 AGP 9.1의 SDK XML v4 파싱 경고 및 JVM 단위 테스트 조립 작업에서 APK 네이티브 라이브러리 정렬 검사가 잘못 실행되는 문제 해결
* `수정` 계정 편집기 (로드맵 P4.7): 폼 전체를 Android 자동 완성 프레임워크에서 제외하여 비밀번호 관리자가 인증 코드를 저장하려고 하지 않습니다. 이전에는 HyperOS (API 35) 에서 저장 후 편집기를 닫을 때 "계정과 비밀번호 저장" 시트가 나타났습니다.
* `수정` QQ, Sina, 163, 126 의 새 메일 감시 (메일 로드맵 P5 기기 매트릭스): 제공업체 프리셋에 `idlePush` 가 추가되고 (카탈로그 버전 2), 이 네 곳에서는 `mode: auto` 가 IDLE 대신 처음부터 폴링함. QQ 와 Sina 는 IMAP IDLE 을 받아들이지만 클라이언트가 유휴 상태인 동안 한 번도 푸시하지 않고 (실계정, 2026-09-19: 10 분간 태그 없는 응답 없음; Sina 는 60 초 후 연결도 끊음), 163 과 126 에는 IDLE 자체가 없기 때문; 명시적 `mode: 'idle'` 은 여전히 IDLE 에 들어감. 매트릭스 자체 (API 24 에뮬레이터와 Sony 두 대의 QQ, Redmi 의 163: 플러그인 강제 종료, 네트워크 끊김, Wi-Fi 에서 셀룰러로, 강제 Doze) 는 `docs/dev/p5-watch-evidence.md` 에 기록되며 스모크 스크립트 `docs/smoke/watch.js` 와 드라이버 `.python/run_watch_matrix.py` 가 함께함; 같은 매트릭스에서 Doze 가 백그라운드 앱의 네트워크를 동결한다는 점도 드러났으므로 (감시의 재연결이 시간 초과되고, Android 9 에서는 새 메일이 깨어난 뒤 약 4 분 만에 보고됨), 플러그인은 이제 기기가 Doze 를 벗어나는 순간 감시를 다시 연결하고 설정 화면의 배터리 최적화 안내 문구가 이 제외의 의미를 설명함
* `수정` TLS 매트릭스 (메일 로드맵 P6): 암시적 SSL, STARTTLS (GreenMail 앞의 STARTTLS 프록시 경유), 평문, `tls.trustAll` 유무의 자체 서명 인증서, 호스트 이름이 일치하지 않는 신뢰된 인증서, 포트와 모드의 불일치, 업그레이드를 제공하지 않는 포트를 IMAP / POP3 / SMTP 에 대해 검증함 (`TlsMatrixTest`, `docs/dev/p6-tls-matrix.md`). 검증에서 Angus 의 POP3 스토어가 STLS 업그레이드 누락과 핸드셰이크 전 시간 초과를 인증 실패로 보고하는 것이 드러나, 오류 매퍼는 이를 `AUTH_FAILED` 대신 `TLS_FAILED` 와 `TIMEOUT` 으로 보고함. `TlsDeviceTest` 는 API 24 / 28 / 33 에서 메일 코어가 플랫폼 기본값 그대로 TLS 1.2 전용 서버에 연결되고 API 29 부터 TLS 1.3 을 협상함을 확인함
* `수정` 문자 집합 매트릭스 (메일 로드맵 P6): GB18030, GBK, GB2312, Big5, ISO-2022-JP, EUC-KR, UTF-8 을 제목, 표시 이름, 본문, 두 가지 파일 이름 형식에서 선언됨 / 선언되지 않음 / 잘못 선언됨의 세 형태로 검증하고 (`CharsetMatrixTest`, `docs/dev/p6-charset-matrix.md`) API 24 / 28 / 33 에서도 확인함 (`CharsetDeviceTest`). 검증에서 두 가지 디코딩 결함을 수정함: `us-ascii` / ISO-8859-1 로 선언되었지만 UTF-8 이나 GB 18030 바이트를 담은 본문이나 헤더는 Latin-1 깨진 글자로 나왔으나 (Jakarta 는 `us-ascii` 를 결코 실패하지 않는 ISO-8859-1 에 대응시킴) 이제 추측 체인을 거치고, 인코딩 단어가 없는 원시 ISO-2022-JP 제목과 본문은 이스케이프 시퀀스로 인식됨. Big5 와 EUC-KR 은 여전히 선언이 필요함 (바이트 쌍이 GB 18030 으로도 유효함)
* `수정` 공급자 매트릭스 (메일 로드맵 P6): QQ, 163, 126, yeah.net, Sina 를 실제 계정으로 발송, 목록, 서버와 클라이언트의 중국어 검색, 본문, 첨부 바이트, 플래그, 폴더 생성, 이동, 감시, POP3 까지 실행하고 (`ProviderMatrixProbe`, `.python/run_provider_matrix.py`, `docs/dev/p6-provider-matrix.md`) 차이를 프리셋 notes 에 기록함: QQ 는 중국어 SEARCH 에 OK 와 빈 결과로 답하고 (`fallback: 'always'` 사용), Message-ID 와 ENVELOPE 의 To 표시 이름을 바꾸며, CREATE 를 거부하고, 스스로 저장한 보낸 편지 사본은 한동안 UID 로 지정할 수 없음. 163 은 최근 메일에 대한 텍스트 검색에 결과를 주지 않음. Sina 는 ALL, SINCE 와 플래그 검색 키만 받음. 다섯 곳 모두 사용자 키워드를 저장하지 않음. 클라이언트 결함도 수정함: SASL continuation 으로 거부된 POP3 XOAUTH2 로그인 (Gmail) 은 Angus Mail 이 거부를 무시하여 재시도 가능한 `IO_FAILED` 로 보고되었으나, 이제 메일 코어가 로그인을 검증하고 `AUTH_FAILED` 를 반환함 (`Pop3OAuthScriptedTest`). Gmail (토큰 만료), Outlook.com 과 iCloud (계정 없음) 는 미검증 상태로 남음
* `수정` 수명 주기 매트릭스 (메일 로드맵 P6): 세션과 watch 를 유지하는 스크립트를 Redmi (API 33) 에서 여덟 가지 방식으로 종료: 정상 종료, watch 와 클라이언트를 연 채 `exit()`, `engines.stopAll()`, 호스트 강제 종료, 플러그인 강제 종료, 플러그인 제자리 업그레이드, 플러그인 비활성화, 플러그인 제거; 모든 경우 플러그인의 연결, 바인딩, 파일 디스크립터가 30 s 안에 스크립트 이전 상태로 돌아왔고 호스트는 서버에 직접 연결하지 않음 (`docs/dev/p6-lifecycle-matrix.md`, `.python/run_lifecycle_matrix.py`, `docs/smoke/lifecycle.js`). 매트릭스가 누수 하나를 찾아 수정: Angus Mail 은 쓰기 시간 제한을 위해 소켓마다 스레드 풀을 만들고 TLS 소켓이 그 래퍼를 통해 닫힐 때만 종료하는데, 아래의 평문 소켓이 cancel 이나 watch 중지로 먼저 닫히면 Android 가 그 단계를 건너뛰어 그런 연결마다 프로세스 수명 동안 스레드 하나가 남았음; 메일 코어는 이제 공유 데몬 타이머 하나를 Angus 에 넘김 (`WriteTimeouts`, `WriteTimeoutExecutorTest`)
* `수정` 공급자 매트릭스의 Gmail 및 Outlook.com 열 (메일 로드맵 P6, 유지 관리자가 Gmail 토큰을 갱신하고 Outlook.com / Hotmail 계정 세 개를 제공한 뒤 보충): Gmail 은 토큰으로 세션 테스트, 폴더, 보내기, 목록, 서버 검색, 본문, 첨부, 플래그와 키워드, 폴더 생성, 이동, watch, POP3 를 통과했고 IDLE 이 실제로 푸시하며 (새 메일은 배달 후 약 30 s 에 보고되는데 이것이 Gmail 의 알림 주기), P5 기기 매트릭스 (기준, 플러그인 강제 종료, Wi-Fi 끄기) 를 Redmi (API 33) 에서 IDLE 경로로 다시 실행 (`docs/dev/p6-provider-matrix.md`, `docs/dev/p5-watch-evidence.md`). 두 가지 발견이 메일 코어를 바꿨다: Gmail 은 `UTF8=ACCEPT` 를 광고하고 Angus Mail 이 이를 켜면 Gmail 은 비 ASCII 텍스트가 든 모든 검색을 거부하므로 (`BAD Could not parse command`) 한글이나 중국어 제목 검색이 클라이언트로 폴백했다; 이제 이 확장을 켜지 않고 검색은 다른 서버에서처럼 `CHARSET UTF-8` 을 붙인다 (`Utf8SearchTest`). 클라이언트 측 필터는 이제 후보 25 개마다 디버그 추적에 진행 상황을 보고한다. `fallback: 'always'` 본문 검색은 일치가 `limit` 에 못 미치면 2000 후보 창 전체를 훑고 후보마다 두세 번 왕복하여 이 네트워크에서 Gmail 은 약 43 분이 걸리기 때문. Outlook.com: 세 계정 모두 앱 비밀번호에 IMAP 과 POP3 에서 `Basic authentication is disabled`, SMTP 에서 `535` 로 답하므로 프리셋의 XOAUTH2 전용 규칙은 유효하고 작업 행은 토큰을 기다림 (로드맵 P9); 프리셋을 우회하면 서버 자체의 거부 (`LOGINDISABLED`, `AUTH=XOAUTH2` 만) 는 `SERVER_ERROR` 대신 `AUTH_MECHANISM_UNSUPPORTED` 로 보고된다 (`LoginDisabledTest`)
* `개선` 오류 매핑: 계정의 POP 액세스가 비활성화되어 로그인 후 메일함을 거부하는 POP3 서버 (Gmail은 STAT에 `[SYS/PERM] Your account is not enabled for POP access`로 응답)에 대해 재시도 가능한 `IO_FAILED` "I/O failed" 대신 원인을 밝히는 메시지가 담긴 `UNSUPPORTED_OPERATION`을 반환합니다
* `개선` 제공자 프리셋: Sina Mail에 보낸편지함 폴더 이름 (`已发送`)을 추가하고, 서버가 보낸 메일 사본을 보관하지 않으며 IMAP CREATE를 거부한다는 점 (폴더는 웹 UI에서만 생성 가능)을 명시했습니다. 126 Mail 서버의 보낸 메일 사본은 실제 계정으로 검증되었습니다
* `개선` 제공자 프리셋: Yahoo Mail 과 Aliyun Mail 의 메모에 이 프리셋이 실제 계정으로 검증되지 않았음 (프로젝트에 테스트 계정이 없음) 을 명시하며, 보낸 편지 사본 동작은 공개 문서를 따릅니다.
* `개선` 비밀 정보 감사 (메일 로드맵 P6): 메일 코어와 앱에서 로그 문, 콘솔 출력, Jakarta 디버그 스위치, 비밀 정보가 실체화되는 모든 위치를 검색함. 그 결과 (`docs/dev/p6-secret-audit.md`) 는 `SecretAuditTest` 가 강제함: 로그나 디버그 문이 있으면 빌드가 실패하고, `reveal()` 은 세 곳의 Jakarta 인증 호출에 고정되며, Jakarta 세션이 결코 디버그하지 않는지, 계정 JSON 안의 비밀 정보가 되돌려 보여지지 않고 거부되는지, 값 객체, 예외 매퍼, 프로토콜 추적이 비밀 정보를 전달되는 모든 형태로 가리는지 검사함
* `개선` 적대적 입력 (메일 로드맵 P6): 메일이 무엇을 담고 있든 메시지 문서는 이제 유계임 (네 주소 목록은 합계 500 항목, 주소와 표시 이름은 320 자, 제목 / 식별자 / 헤더 값은 4096 자, `headers` 맵은 64 KiB, MIME 트리는 깊이 32 와 256 파트, 크기를 알 수 없는 본문은 인라인 예산까지만 읽음) 으로, 적대적 메일 한 통이 `LIMIT_EXCEEDED` 로 목록 페이지 전체를 막을 수 없음. 손상된 base64, 알 수 없는 전송 인코딩, boundary 가 없거나 비어 있는 multipart 는 연결 끊김으로 오인되지 않고 관대하게 디코딩됨. 너무 깊거나 파싱할 수 없는 multipart 는 하나의 리프로 다운로드 가능함. `HostileInputTest` 와 `HostileInputGreenMailTest` (17 건, `docs/dev/p6-hostile-input.md`) 가 깊고 넓은 MIME, 20000 수신자, 헤더 폭탄, Content-Type 누락, 잘못된 base64, 재귀적 `message/rfc822`, 적대적 파일 이름, 크기 불일치, 잘못된 UTF-8 을 다룸
* `개선` 성능 기준선 (메일 로드맵 P6): 시드된 로컬 서버 (10000통 받은편지함, 50 MiB 첨부) 를 대상으로 목록, 검색, 다운로드, 발송, 1시간 IDLE 대기를 JVM, Redmi (API 33), Sony (API 28) 에서 측정하고 수치를 `docs/dev/p6-performance-baseline.md` 에 기록. 이로 인해 두 가지를 변경: IMAP 페치 크기를 64 KiB 에서 1 MiB 로 올려 50 MiB 첨부의 왕복이 약 1100회에서 69회로 (루프백 10 MiB/s, 다운로드 중 메모리는 여전히 약 2 MiB); 클라이언트 측 검색은 `limit` 건 일치 시 중단하고 모든 후보를 훑지 않음. 대기에서 플러그인은 약 32 MiB PSS, 시간당 CPU 3.5 s 와 트래픽 40 KB 이며, 장시간 감시에는 호스트의 포그라운드 서비스가 필요 (없으면 Android 9 가 31분에 호스트와 플러그인을 캐시된 빈 프로세스로 종료)
* `개선` 릴리스 크기 (메일 로드맵 P6): R8 규칙은 더 이상 `jakarta.mail`, `jakarta.activation`, Angus Mail 네임스페이스 전체를 이름 그대로 유지하지 않고, 라이브러리가 이름으로 로드하는 20개 클래스 (IMAP / POP3 / SMTP 스토어와 트랜스포트, 해당 Provider, 스트림 제공자, activation 레지스트리, 데이터 콘텐츠 핸들러 5개) 만 유지하며 각 규칙의 근거 리소스를 `app/proguard-rules.pro` 와 `docs/dev/p6-size.md` 에 기록. universal 릴리스 APK 는 2,254,035 바이트에서 2,153,957 바이트로 (다운로드 크기 1,507,931 에서 1,407,295), DEX 메서드 2,319개와 라이브러리 클래스 162개 제거 (`MailHandler` 로깅 구성 요소, GraalVM 기능, 이미지 핸들러, SASL 클라이언트); 계측 테스트 스위트가 실기기에서 축소된 빌드에 대해 통과 (27건)
* `의존성` Eclipse Angus Mail 2.0.5 (`org.eclipse.angus:jakarta.mail`)와 Angus Activation 2.0.3, Jakarta Activation API 2.1.4
* `의존성` JVM 메일 코어 테스트용 GreenMail 2.1.13 추가 (테스트 범위만)
* `의존성` 공유 플러그인 계약으로 `common-plugin-api.aar` (AutoJs6 모듈 `plugin-api/common-plugin-api`, 호스트 빌드 6.8.0 / 5282, MPL 2.0)를 추가하고 `locks/host-api-aars.lock`에 해시를 고정
* `의존성` 메일 Binder 계약으로 `mail-api.aar` (AutoJs6 모듈 `plugin-api/mail-api`, 호스트 빌드 6.8.0 / 5282, MPL 2.0; AIDL 인터페이스 6개, `MailContract`, `MailActions`, `MailIds`, `MailCapabilityKeys`, `MailErrorCodes`)를 추가하고 `locks/host-api-aars.lock`에 해시를 고정
