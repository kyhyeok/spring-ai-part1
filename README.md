# Spring AI Part 1 실습

Spring AI 강의 실습 코드를 챕터별 프로젝트로 정리한 저장소입니다.
같은 실습을 **Java**로 작성하고, AI(Claude Code)를 활용해 **Kotlin**으로 변환한 버전을 나란히 둡니다.

## 기술 스택

| 항목 | 버전 |
|---|---|
| Java | 25 |
| Kotlin | 2.3.21 (Spring Boot 4.1.2 관리 버전) |
| Spring Boot | 4.1.2 |
| Spring AI | 2.0.2 (OpenAI) |
| Maven | 3.9.16 (Maven Wrapper 포함, ch3~ch5) |
| Gradle | 9.7.0 (Gradle Wrapper 포함, ch6~) |
| Vector DB | PostgreSQL 16 + pgvector (Docker Compose, ch7~) |

## 프로젝트 구성

```
spring-ai-part1/
├── Java/
│   ├── ch3_begin/     # Java 원본
│   ├── ch4_begin/
│   ├── ch5_begin/
│   ├── ch6_begin/
│   ├── ch7_begin/
│   ├── ch8_begin/
│   ├── ch9_begin/
│   ├── ch10_begin/
│   └── ch11_begin/
└── Kotlin/
    ├── ch3_begin/     # Java 원본을 Kotlin으로 변환
    ├── ch4_begin/
    ├── ch5_begin/
    ├── ch6_begin/
    ├── ch7_begin/
    ├── ch8_begin/
    ├── ch9_begin/
    ├── ch10_begin/
    └── ch11_begin/
```

| 폴더 | 언어 | 챕터 | 내용 |
|---|---|---|---|
| [Java/ch3_begin](Java/ch3_begin) | Java | ch3 | Spring AI 시작하기 — ChatClient 기본 호출, 스트리밍, 옵션(temperature·max-tokens), 사용 모델 조회 API |
| [Kotlin/ch3_begin](Kotlin/ch3_begin) | Kotlin | ch3 | 위 Java 프로젝트의 Kotlin 변환본 (동일한 API) |
| [Java/ch4_begin](Java/ch4_begin) | Java | ch4 | ChatModel 심화 — 구조화된 출력(`entity()`로 record·List 매핑, 문자열 JSON 함정과 대응), 대화 기억(`ChatMemory` + 스트리밍), 리뷰 분석 비교(LLM `entity()` vs Jev) |
| [Kotlin/ch4_begin](Kotlin/ch4_begin) | Kotlin | ch4 | 위 Java 프로젝트의 Kotlin 변환본 (동일한 API, Kotlin답게 다듬음) |
| [Java/ch5_begin](Java/ch5_begin) | Java | ch5 | 프롬프트 엔지니어링 — Before/After 품질 비교, System/User 역할 분리, PromptTemplate·외부 프롬프트 파일, Zero/Few-shot·CoT, 프롬프트 인젝션 3중 방어, 한국어 프롬프트 전략, V1~V4 프롬프트 실험 (실습 진행 중) |
| [Kotlin/ch5_begin](Kotlin/ch5_begin) | Kotlin | ch5 | 위 Java 프로젝트의 Kotlin 변환본 (동일한 API, Kotlin답게 다듬음) |
| [Java/ch6_begin](Java/ch6_begin) | Java | ch6 | RAG 개념과 Vector Store 기초 — 개념 확인용 CLI 데모 3종: 임베딩 유사도(코사인), 청크 크기 비교, 미니 RAG(`SimpleVectorStore`) (실습 진행 중) |
| [Kotlin/ch6_begin](Kotlin/ch6_begin) | Kotlin | ch6 | 위 Java 프로젝트의 Kotlin 변환본 (같은 데모·출력, Kotlin답게 다듬음) |
| [Java/ch7_begin](Java/ch7_begin) | Java | ch7 | Spring AI로 RAG 파이프라인 구축 — pgvector 기반 end-to-end RAG: 문서 적재(텍스트·PDF → 청킹 → 임베딩 저장), LLM 없는 유사도 검색, `QuestionAnswerAdvisor` 질의응답, RAG 미적용 답변 비교 (실습 진행 중) |
| [Kotlin/ch7_begin](Kotlin/ch7_begin) | Kotlin | ch7 | 위 Java 프로젝트의 Kotlin 변환본 (같은 API, Kotlin답게 다듬음) |
| [Java/ch8_begin](Java/ch8_begin) | Java | ch8 | RAG 품질 개선: 튜닝과 평가 — 청크 크기별(200·500·1000) 적재와 검색 비교, 검색 파라미터(topK·임계값·메타데이터 필터) 실험, 근거를 함께 돌려주는 RAG 질의응답, 평가 세트(일반·경계·함정 15문항)와 `RelevancyEvaluator`(LLM-as-a-Judge)로 품질 측정, 품질 회귀 테스트 (실습 진행 중) |
| [Kotlin/ch8_begin](Kotlin/ch8_begin) | Kotlin | ch8 | 위 Java 프로젝트의 Kotlin 변환본 (같은 API, Kotlin답게 다듬음) |
| [Java/ch9_begin](Java/ch9_begin) | Java | ch9 | RAG 응용: 추천/판단 시스템 — 구조화 응답(`entity()`)과 RAG를 결합한 AI Expert: 인스턴스 스펙·요금 문서를 빈 줄 기준 블록으로 적재, 요구사항(vCPU·메모리·예산·용도)으로 근거 검색 → 추천 판정(decision·score·reason·evidences), 인용문이 실제 검색 문서에 있는지 후검증, score 구간별 HITL 라우팅 (실습 진행 중) |
| [Kotlin/ch9_begin](Kotlin/ch9_begin) | Kotlin | ch9 | 위 Java 프로젝트의 Kotlin 변환본 (같은 API, Kotlin답게 다듬음) |
| [Java/ch10_begin](Java/ch10_begin) | Java | ch10 | Tool Calling과 MCP — `@Tool`로 자바 메서드를 LLM이 호출하는 도구로 노출(가짜 날씨 API, 주문 조회 — 권한 검증은 도구 안에서, 수령인 이름 마스킹), 도구 유무 답변 비교, MCP 클라이언트(stdio, 파일시스템 MCP 서버)로 코드 없이 외부 도구 연결 (실습 진행 중) |
| [Kotlin/ch10_begin](Kotlin/ch10_begin) | Kotlin | ch10 | 위 Java 프로젝트의 Kotlin 변환본 (같은 API, Kotlin답게 다듬음) |
| [Java/ch11_begin](Java/ch11_begin) | Java | ch11 | 멀티모달 입력 처리 — 같은 패턴(주입받아 `call()`)으로 이미지·음성 다루기: 이미지 생성(`ImageModel`), Vision 이미지 설명과 영수증 이미지 → 구조화 객체(`ChatClient` media 첨부 + `entity()`), STT(음성 → 텍스트, 한국어 지정)·TTS(텍스트 → mp3), 샘플 이미지·음성 포함 (실습 진행 중) |
| [Kotlin/ch11_begin](Kotlin/ch11_begin) | Kotlin | ch11 | 위 Java 프로젝트의 Kotlin 변환본 (같은 API, Kotlin답게 다듬음) |

각 폴더는 독립된 프로젝트입니다. ch3~ch5는 Maven, ch6부터는 Gradle을 씁니다.
IntelliJ에서는 폴더 안의 `pom.xml`(Maven) 또는 `build.gradle`·`build.gradle.kts`(Gradle)를 프로젝트로 열면 됩니다.

### Java → Kotlin 변환 시 주요 차이

Kotlin 버전은 Java를 줄 단위로 옮기지 않고, Kotlin답게 옮긴 뒤 리뷰로 다듬습니다.
엔드포인트·요청/응답 형식·프롬프트 문구는 Java와 같게 유지하고, 다른 점은 아래 표에 남깁니다.

#### 공통

| Java | Kotlin |
|---|---|
| `String` 반환 (null 가능) | `String?` — Spring AI의 `content()`가 `@Nullable`이라 Kotlin 타입에 그대로 드러남 |
| 생성자 + `private final` 필드 | 주 생성자 프로퍼티 (`class Foo(private val bar: Bar)`) |
| Lombok | 사용하지 않음 (Kotlin 문법으로 대체) |
| `@Value("${...}")` | `@Value("\${...}")` — `$`는 Kotlin 문자열 템플릿이라 이스케이프 |
| `produces = MediaType.X` | `produces = [MediaType.X]` — 애너테이션 배열 문법 |
| — | Maven: `kotlin-maven-plugin` + `spring` 컴파일러 플러그인 / Gradle: `kotlin("jvm")` + `kotlin("plugin.spring")` (Spring 빈 클래스를 자동으로 `open`), `jackson-module-kotlin` |

#### ch3

| Java | Kotlin |
|---|---|
| `record Question(String question)` | `data class Question(val question: String)` — non-null이라 `POST /ask`에 `{}`·`{"question":null}`이 오면 Java는 통과, Kotlin은 400 |
| `record Answer(String answer)` | `data class Answer(val answer: String?)` — Spring AI `getText()`가 `@Nullable`이라 null 허용 (Java와 동일하게 `{"answer": null}`) |
| `response.getResult().getOutput()` (결과가 없으면 NPE) | `checkNotNull(response.result)` — 같은 500이지만 원인 메시지가 남음 |

#### ch4

| Java | Kotlin |
|---|---|
| `record Movie(String title, int year, String director)` | 모든 필드 non-null — Kotlin은 null 여부로 `entity()` 스키마의 required를 정하므로, 그래야 프롬프트에 붙는 스키마가 Java와 같음. 대신 LLM이 `title`/`director`를 null로 주거나 빼면 Java는 null을 담아 200, Kotlin은 역직렬화 예외로 500 |
| `record ReviewAnalysis(..., Double confidence)` | `confidence: Double?` — LLM 버전에서 null을 받으므로 nullable. 그래서 `/review/llm`이 OpenAI에 보내는 스키마에서 이 필드만 다름 (Java: required + number / Kotlin: required 아님 + number 또는 null). `@JsonProperty(required = true)`를 붙여도 같아지지 않음. 또 LLM이 `genre`를 null로 주면 Java는 null을 담아 200, Kotlin은 500 |
| `.entity(new ParameterizedTypeReference<List<Movie>>() {})` | `.entity(object : ParameterizedTypeReference<List<Movie>>() {})` — Spring AI의 Kotlin 확장 `entity<T>()`는 반환형이 non-null이라 LLM이 `null`을 답하면 500이 되므로 쓰지 않음 (Java는 200 빈 본문) |
| `enum Genre` + `description()` 메서드 | `enum class Genre(val description: String)` — 접근자 메서드 대신 프로퍼티 |
| Lombok `@Slf4j` | `companion object`의 SLF4J 로거 |
| `record JevProperties(boolean enabled, String apiKey, ...)` | `enabled: Boolean = false`, 문자열은 `String?` — 설정이 없을 때 Java record와 같게 바인딩 |
| 텍스트 블록 `"""..."""` (끝에 줄바꿈 포함) | `"""...""".trimIndent() + "\n"` — 프롬프트를 Java와 글자 단위로 같게 맞춤 |
| `RestClient.builder().baseUrl(props.baseUrl())` | `.also { builder -> props.baseUrl?.let { builder.baseUrl(it) } }` — Kotlin에서 `baseUrl()`은 null을 받지 않으므로 값이 있을 때만 지정 (설정이 없어도 빈이 만들어지는 동작은 Java와 같음) |
| `.retrieve().body(JevResponse.class).answers()` | `.retrieve().requiredBody<JevResponse>().answers` — 응답 본문이 비면 바로 예외 (Java는 NPE, 둘 다 500) |
| `answers.get("spoiler").noul() >= 0.5` (값이 없으면 NPE) | `checkNotNull(answers.getValue("spoiler").noul) { ... } >= 0.5` — 원인을 담은 예외 (둘 다 500) |
| `Map.of(...)`로 Jev 질문 구성 | `mapOf(...)` — 선언 순서를 지킴 (Java `Map.of`는 실행마다 JSON 키 순서가 달라짐, 내용은 같음) |

ch4 Kotlin에서 추가로 다듬은 점 (외부 동작은 Java와 동일):

- `describeFormat()`: 포맷 지시문(JSON 스키마)을 한 번만 만들어 재사용 (Java는 호출마다 `BeanOutputConverter` 생성)
- `MemoryChatService`: 일반 호출과 스트리밍의 요청 구성(대화 ID 지정)을 private 함수 하나로 모음
- 로그는 `.also { }`로 반환 흐름 안에서 처리, 사용하지 않는 import 제거
- `pom.xml`: `kotlin.version`을 직접 고정하지 않고 Spring Boot BOM 관리값 사용

#### ch5

| Java | Kotlin |
|---|---|
| 텍스트 블록 `"""..."""` + `formatted(article)` | `"""...""".textBlock().format(article)` — `textBlock()`은 `trimIndent()`에 줄 끝 공백 제거와 끝 줄바꿈을 더한 확장 함수로, 프롬프트를 Java와 글자 단위로 같게 맞춤. 값을 `$article`로 직접 넣으면 여러 줄 값의 들여쓰기까지 `trimIndent()` 계산에 섞이므로 `%s` 자리에 넣음 |
| 필드 `@Value("classpath:/prompts/...") private Resource r;` | 생성자 파라미터 `@param:Value(...) private val r: Resource` — `-Xannotation-default-target=param-property`에서는 그냥 `@Value`를 쓰면 final 필드에도 붙어 Spring이 한 번 더 주입하므로 파라미터에만 붙임 |
| `public static final String SAMPLE_ARTICLE = """..."""` | `companion object`의 `val SAMPLE_ARTICLE` (`textBlock()` 호출이 있어 `const`가 아님) |
| `Pattern.compile(..., CASE_INSENSITIVE)` | 그대로 `Pattern` 사용 — Kotlin `Regex(..., IGNORE_CASE)`는 `UNICODE_CASE`를 덧붙여 인젝션 패턴 판정이 달라질 수 있음. 패턴은 raw string으로 이중 이스케이프 없이 작성 |
| `Map.of("question", q, "answer", a)` (`/role/separated`, `/system-prompt/*`, `/template/*`, `/technique/zero-shot`·`/few-shot`) | `mapOf("question" to q, "answer" to checkAnswer(a))` — 키 순서가 선언 순서로 고정 (Java `Map.of`는 실행마다 다름, 내용은 같음). `checkAnswer()`는 Java `Map.of`처럼 답변이 null이면 500이 나도록 맞춘 private 함수 |
| 대비용 예제 `"당신은 " + role + "입니다.\n" + ...` (`/template/travel/concat`) | 그대로 `+` 연결 — "문자열 연결 vs 템플릿"을 보여 주는 강의 예제라 Kotlin 문자열 템플릿(`"$role"`)으로 바꾸지 않음. 줄 끝에 `+`를 둬야 다음 줄과 한 식으로 이어짐 |
| `problem == null ? SAMPLE_PROBLEM : problem` (`/technique/cot/compare`), `article == null ? SAMPLE_ARTICLE : article` (`/lab/prompt-versions`) | `problem ?: SAMPLE_PROBLEM`, `article ?: SAMPLE_ARTICLE` — 빈 문자열(`?problem=`, `?article=`)은 null이 아니므로 Java와 같게 그대로 씀 |
| 3차 출력 검증 `hardenedAnswer.contains(fragment)` (응답이 null이면 NPE) | `checkNotNull(runner.systemAndUser(...))`로 받은 뒤 `it in hardenedAnswer` — 같은 500이지만 원인 메시지가 남음 (`/injection/*`) |
| V1~V4 회차 실행 `answers.add(answer); lengths.add(answer.length())` (응답이 null이면 그 회차에서 NPE) | `List(runs) { checkNotNull(runner.user(prompt)) }` — 같은 회차에서 500 (모델 호출 횟수도 같음). 그래서 `Version.runs`는 `List<String>` (`/lab/prompt-versions`) |
| `PromptRunner.Result(String answer, Long totalTokens)` | `Result(answer: String?, totalTokens: Long)` — Spring AI 2.x `Usage`는 `@NullMarked` 패키지라 토큰 수가 non-null (사용량이 없으면 0) |

ch5 Kotlin에서 추가로 다듬은 점 (외부 동작은 Java와 동일):

- `PromptRunner`: 요청 구성만 다른 4개 메서드의 호출·응답 확인을 private 함수 하나로 모음. `chatResponse()`/`getResult()`가 null이면 원인 메시지를 남김 (Java는 NPE, 둘 다 500)
- `PromptQualityService`: 같은 시스템 문구 3곳을 상수 하나로
- `TechniqueController.cheatsheet()`: 고정 내용이라 한 번만 만들어 재사용 (Java는 호출마다 생성)
- `TravelService`: `recommend`·`recommendCustom`이 같은 템플릿을 쓰므로 템플릿 문구는 상수 하나, 바인딩·호출은 private 함수 하나로 모음 (Java는 같은 텍스트 블록이 두 번). `PromptTemplate`은 가변 객체라 공유하지 않고 호출마다 만듦
- `SentimentClassifyService`: 단독 호출(`zeroShot`·`fewShot`)과 비교(`compare`)가 같은 프롬프트를 쓰므로 Zero-shot 문구와 Few-shot 렌더링을 private 함수 하나씩으로 모음 (Java는 같은 문자열·렌더링이 두 곳에)

#### ch6

| Java | Kotlin |
|---|---|
| `build.gradle` (Groovy DSL, Boot 의존성 관리 없음) | `build.gradle.kts` (Kotlin DSL) + `platform(SpringBootPlugin.BOM_COORDINATES)` — Maven 챕터의 starter-parent처럼 Boot BOM으로 버전을 관리. 그래서 일부 전이 의존성 버전이 Java와 다름 (openai-java가 쓰는 Jackson 2: 2.18.9 → 2.21.7, kotlin-stdlib-jdk7·8: 1.9.10 → 2.3.21 등). 출력은 같음 |
| `public static void main` + `SpringApplication.run(...)` | 최상위 `fun main` + `runApplication<Section06Application>(*args)` |
| `(demos == null \|\| demos.isEmpty()) ? "similarity" : demos.get(0)` | `args.getOptionValues("demo")?.firstOrNull() ?: "similarity"` — `getOptionValues`가 `@Nullable`. 옵션이 없거나 값 없이 `--demo`만 주면 둘 다 기본값으로 Java와 같음 |
| 텍스트 블록 + `System.out.println` | `"""...""".textBlock()` + `println` — ch5와 같은 확장 함수로 출력이 Java와 글자 단위로 같음 |
| `(int) Math.round(Math.max(0, sim) * 40)` | `Math.round(max(0.0, sim) * 40).toInt()` — `roundToInt()`는 NaN(영벡터 비교)에서 예외를 던지므로 Java처럼 0이 되도록 `Math.round` 유지 |
| `text.replaceAll("\\s+", " ").trim()` | 미리 컴파일한 `Regex` + `trim { it <= ' ' }` — Java `String.trim()`과 같은 기준 (Kotlin 기본 `trim()`은 유니코드 공백까지 지움) |
| `new LinkedHashMap<>()` + `put` ×5 | `mapOf(...)` — 수정하지 않으므로 읽기 전용, 삽입 순서 유지 |
| `System.out.printf("%-22s %12.4f    %s%n", ...)` (`similarity`·`chunking`) | `println("%-22s %12.4f    %s".format(...))` — 같은 `java.util.Formatter`라 로캘(소수점·천 단위 구분 `%,d`·현지 숫자)과 줄 구분자까지 Java와 같음. 숫자는 로캘에 따라 달라지므로 문자열 템플릿(`"$x"`)으로 바꾸지 않음 |
| `float[] queryVector = embeddingModel.embed(query)` | `val queryVector = embeddingModel.embed(query)` — Spring AI 2.x `EmbeddingModel`은 `@NullMarked` 패키지라 `FloatArray`(non-null) |
| `d.getText().length()`, `preview(d.getText())` (`chunking`·`minirag`) | 확장 프로퍼티 `requiredText` (`DemoRunner.kt`의 `internal`, 두 데모가 함께 씀) — Spring AI 2.x `Document.getText()`가 `@Nullable`이라, 텍스트가 없으면 원인 메시지와 함께 실패 (Java는 텍스트를 처음 쓰는 자리에서 NPE. `TextReader`·`TokenTextSplitter`·`SimpleVectorStore`가 돌려준 문서는 항상 텍스트가 있음) |
| `chunks.stream().mapToInt(...).average().orElse(0)` | `if (chunks.isEmpty()) 0.0 else chunks.map { ... }.average()` — Kotlin `average()`는 빈 목록에서 NaN이라 Java처럼 0이 되게 분기 |
| `chunks.get(0)` | `chunks[0]` — 청크가 0개면 Java와 같은 `IndexOutOfBoundsException` (`first()`는 `NoSuchElementException`이라 쓰지 않음) |
| `String withRag = chatClient.prompt()...content()` (`minirag`) | `val withRag: String? = ...` — `content()`가 `@Nullable`. Java와 같이 응답이 없으면 `null`로 출력 |
| `for (int i = 0; ...) found.get(i)` / `stream().map(Document::getText).collect(joining(...))` | `found.forEachIndexed { i, d -> }` / `found.joinToString("\n----\n") { it.requiredText }` |

ch6 Kotlin에서 추가로 다듬은 점 (출력은 Java와 동일):

- `.gitignore`에 Kotlin Gradle 플러그인의 로컬 폴더 `.kotlin/` 추가
- Gradle 9 요구사항에 맞게 `junit-platform-launcher`를 테스트 런타임에 선언
- Java begin 코드의 아직 쓰지 않는 import는 옮기지 않음 (빈자리를 채우는 동기화 때 함께 들어옴)

#### ch7

| Java | Kotlin |
|---|---|
| `spring-boot-starter-web` | `spring-boot-starter-webmvc` — Boot 4에서 `starter-web`은 deprecated된 이전 이름이고 구성 의존성은 같음 (ch3~ch5와 같은 스타터) |
| `io.spring.dependency-management` 플러그인 | `platform(SpringBootPlugin.BOM_COORDINATES)` — 같은 Boot BOM으로 관리해 해석된 라이브러리 버전이 Java와 같음 (ch6과 달리 차이 없음) |
| `source != null && !source.isBlank()` (`/search`) | `source != null && !source.all(Character::isWhitespace)` — Kotlin `isBlank()`는 NBSP(U+00A0) 등도 공백으로 봐서 `?source=%C2%A0`일 때 필터 적용 여부가 Java와 달라지므로 Java 기준으로 맞춤 |
| 텍스트 블록 시스템 프롬프트 (`ragChatClient`) | `"""...""".trimIndent() + "\n"` 상수 — 끝 줄바꿈까지 Java와 글자 단위로 같음 |
| `Map.of(...)` 응답 (`/search`·`/ask`·`/ask-norag`) | `mapOf(...)` — JSON 키가 선언 순서로 고정 (Java `Map.of`는 JVM 실행마다 순서가 다름, 내용은 같음) |
| `Map.of(..., "answer", answer)` — 답변이 null이면 NPE(500) (`/ask`·`/ask-norag`) | `checkAnswer(answer)` — `content()`가 `@Nullable`이라 null이면 `checkNotNull`로 500 (ch5와 같은 관례) |
| `d.getMetadata().getOrDefault("source", "-")`, `d.getScore() != null ? d.getScore() : 0.0`, `preview(d.getText())` (`/search`) | `d.metadata["source"] ?: "-"`, `d.score ?: 0.0`, `preview(checkNotNull(d.text) { ... })` — `Document`는 메타데이터 null 값을 거부하므로 `?:`가 `getOrDefault`와 같음. `getText()`가 `@Nullable`이라 텍스트가 없으면 원인 메시지와 함께 실패 (Java는 같은 자리에서 NPE) |
| `reader.getCustomMetadata().putAll(Map.of(...))` (`/ingest`) | `putAll(mapOf(...))` — 메타데이터 내용은 같음. 다만 임베딩 입력에 붙는 메타데이터 줄 순서가 Java는 `Map.of` 순서를 따라 실행마다 바뀌고 Kotlin은 고정이라, 저장되는 벡터가 실행마다 미세하게 다를 수 있음 |
| `d.getText() == null \|\| d.getText().isBlank()` (`ingestPdf` 빈 페이지 수) | `d.text.let { it == null \|\| it.all(Character::isWhitespace) }` — Kotlin `isNullOrBlank()`는 NBSP 등도 공백으로 봐서 Java `isBlank()` 기준으로 맞춤 |
| `record IngestResult(int documents, int chunks, int chunkSize)` (중첩) | 중첩 `data class IngestResult(val documents: Int, val chunks: Int, val chunkSize: Int)` — JSON 형태 같음 |

#### ch8

| Java | Kotlin |
|---|---|
| `@Bean ObjectMapper objectMapper()` → `new ObjectMapper()` (Jackson 2) | `jacksonObjectMapper()` — `EvaluationSet`을 data class로 두면 생성자로 역직렬화해야 해서 Kotlin 모듈을 붙임. 이 빈은 평가 세트를 읽을 때만 쓰이고 MVC 응답은 Jackson 3라 응답에는 영향 없음. `jackson-module-kotlin` 2.21.7은 Java에도 openai-java 경유로 이미 들어 있음 |
| `record EvaluationSet(...)` / `record EvalQuestion(...)` | data class — 코드에서 읽지 않는 `description`·`document`와 trap 문항의 `expectedSource`만 nullable. `id`·`type`·`question`은 non-null이라 평가 세트 JSON에서 빠지면 Kotlin은 기동 실패 (Java는 null을 담고 기동) |
| `Map.of("question", r.question(), "answer", r.answer(), ...)` (`/api/rag/ask`) | `mapOf(...)` + `checkNotNull(r.answer)` — `content()`가 `@Nullable`이라 답변이 null이면 Java `Map.of`의 NPE처럼 500. 예외 메시지에는 사용자 입력을 넣지 않음. OpenAI 응답의 `content`가 null이어도 Spring AI가 `""`로 바꿔 받아 실제로는 이 경로를 타지 않음 (모의 서버로 확인) |
| `category != null && !category.isBlank()` (`/api/tuning/search`) | `!category.all(Character::isWhitespace)` — Kotlin `isBlank()`는 NBSP(U+00A0)·U+2007·U+202F도 공백으로 봐서 category 필터 적용 여부가 Java와 달라지므로 Java 기준으로 맞춤 (ch7 `/search`와 같은 관례) |
| `docs.stream().map(Document::getText).collect(Collectors.joining("\n---\n"))` (`RagService`) | `docs.map { it.text }.joinToString("\n---\n")` — `getText()`가 `@Nullable`인데, Java `joining`처럼 텍스트가 없으면 `"null"`로 이어 붙임 (Java가 NPE를 내지 않는 자리라 ch6·ch7처럼 `checkNotNull`로 실패시키지 않음) |
| `r.answer().contains(NOT_FOUND_MARKER)` — 답변이 null이면 NPE (`run()`) | `checkNotNull(r.answer)` 뒤 `NOT_FOUND_MARKER in answer` — 같은 자리에서 원인 메시지와 함께 실패. `RagResult.answer`는 `content()`가 `@Nullable`이라 `String?` |
| `Arrays.stream(csv.split(",")).map(String::trim).map(Integer::parseInt)` (`rag.chunk-sizes`) | `Pattern.split` + `trim { it <= ' ' }.toInt()` — Kotlin `split`은 끝의 빈 항목을 남기고 `trim()`은 NBSP까지 지우므로 Java 규칙으로 맞춤 (끝 쉼표는 무시, 빈 값·빈 항목·NBSP는 둘 다 기동 실패) |
| 시스템 프롬프트 텍스트 블록 — 닫는 `"""`가 마지막 줄 끝에 붙음 (`RagService`) | `"""...""".trimIndent()` — 끝 줄바꿈이 없으므로 ch7과 달리 `+ "\n"`을 붙이지 않음. 글자 단위로 Java와 같음 |
| `Map.of(...)` 응답, `preview(d.getText())` (`/api/tuning/search`) | `mapOf(...)` — JSON 키 순서가 선언 순서로 고정 (Java는 실행마다 다름, 내용은 같음). `preview(d.requireText())` — `checkNotNull`을 감싼 확장 함수로, ch7과 같은 관례 (Java는 같은 자리에서 NPE) |
| `chunks.stream().mapToInt(d -> d.getText().length()).average().orElse(0)` + `Math.round` (`ingestAll`), `items.stream().mapToInt(ItemResult::contextTokensApprox).average().orElse(0)` + `Math.round` (`summarize`) | 빈 목록이면 0, 아니면 `average().roundToLong()` — Kotlin `average()`는 빈 목록에서 NaN이고 `roundToLong()`은 NaN에서 예외라, 분기로 Java 결과(0)와 맞춤. .5 올림 방향은 `Math.round`와 같음 |
| `new LinkedHashMap<>()` + `for` + `put` (`summarize`의 유형별 통과율) | `listOf("general", "boundary", "trap").associateWith { ... }` — `associateWith`가 `LinkedHashMap`을 돌려줘 JSON 키 순서가 Java와 같음 |
| `List<String> failed = null` (begin) → 실패 문항 id 목록 (`Report.failedIds`) | begin의 `List<String>?`를 채운 뒤 `List<String>`으로 — 리포트가 늘 목록을 담음. `EvalController.runEvaluation()` 반환형도 `Report?` → `Report` |
| `d.getText()`를 `chars`·`text`에서 두 번 읽음 (`compare`) | `requireText()`로 한 번 읽어 함께 씀 — `getText()`가 `@Nullable`이라 텍스트가 없으면 원인 메시지와 함께 실패 (Java는 같은 자리에서 NPE) |
| `new EvaluationRequest(question, result.evidences(), result.answer())` (`RagQualityTest` 연차 질문) | `assertNotNull(result.answer, ...)`(kotlin.test)을 거친 값을 넘김 — `EvaluationRequest`의 답변 인자는 non-null(`@NullMarked`)이라 `String?`을 그대로 넘길 수 없음. 답변이 null이면 원인 메시지와 함께 단언 실패 (Java는 `evaluate()` 안의 `Map.of`에서 NPE) |
| `long passed = report.items().stream().filter(ItemResult::pass).count()` (`RagQualityTest` 기준선) | `report.items.count { it.pass }` (`Int`) — 판정은 같고, 기준선 미달일 때 AssertJ 메시지 표기만 Java `1L`/`11L`, Kotlin `1`/`11`로 다름 |
| `configurations { mockitoAgent }` + `mockitoAgent('org.mockito:mockito-core')` (`build.gradle`) | `configurations.create("mockitoAgent")` + `mockitoAgent(platform(SpringBootPlugin.BOM_COORDINATES))` — Java의 dependency-management 플러그인은 모든 구성에 BOM 버전을 걸지만, Kotlin 빌드의 BOM은 `implementation` 쪽에만 걸려 있어 따로 검. 둘 다 5.23.0 |

ch8 Kotlin에서 추가로 다듬은 점 (외부 동작은 Java와 동일):

- `run()`의 세 갈래 분기를 `if / else if / else` 대신 `when`으로 (빈자리 모양은 같음)
- 평가 세트 JSON 스트림을 `use { }`로 닫음
- 평가 테스트(`RagQualityTest`)는 필드 주입 대신 `@Autowired constructor` 생성자 주입. 테스트 메서드 이름과 `@DisplayName`은 Java와 같음
- `build.gradle.kts`에 Java와 같은 평가 테스트 제외(`-Peval`일 때만 실행), `testLogging`, Mockito `-javaagent` 설정

#### ch9

| Java | Kotlin |
|---|---|
| `record Requirement(int vcpu, int memGb, int budget, String workload)` (`/api/expert/recommend` 요청 본문) | `data class` — `workload: String`이 non-null이라 `workload`가 없거나 null이면 Java는 200(검색 질의·프롬프트에 `null`을 넣어 OpenAI 호출), Kotlin은 400 (ch3 `Question`과 같은 관례). `vcpu` 같은 숫자 필드가 없거나 null이면 Jackson 3 기본 설정 때문에 Java도 400이라 같음 |
| `record Recommendation(...)` / `record Evidence(String source, String quote)` (`entity()` 대상) | 모든 필드 non-null — Kotlin은 null 여부로 `entity()` 스키마의 required를 정하므로, 그래야 프롬프트에 붙는 스키마가 Java와 글자 단위로 같음. `decision`·`reason`·`source`를 LLM이 null로 주거나 빼면 Java는 null을 담아 200, Kotlin은 역직렬화 예외로 500 |
| `evidences == null \|\| evidences.isEmpty()` (`EvidenceVerifier.verify`) — null과 빈 목록을 같은 분기로 처리. LLM이 `evidences`·`quote`를 null로 주면 record는 null을 담아 다음 단계로 넘김 | `evidences`·`quote`에 `@JsonSetter(nulls = Nulls.AS_EMPTY)` — null이거나 빠지면 역직렬화 예외 대신 `[]`·`""`로 받아 검증 단계로 넘김 (스키마는 그대로). 그래서 `verify()`는 `List<Evidence>`(non-null)를 받아 빈 목록만 봄. 그래서 이 경우 `/recommend` 응답의 값만 Java `null`, Kotlin `[]`·`""`이고 경고·score·routing은 같음 (모의 서버로 확인) |
| 시스템 프롬프트 텍스트 블록 — 중간에 빈 줄이 있고 닫는 `"""`가 마지막 줄 끝에 붙음 (`recommend`) | `"""...""".trimIndent()` 상수 — 빈 줄은 빈 문자열, 끝 줄바꿈 없음. 692자로 Java와 글자 단위로 같음 |
| `rawText.split("\\r?\\n\\s*\\r?\\n+")` (`IngestionService` 블록 분할) | `Pattern.split` — Kotlin `split`은 끝의 빈 항목을 남기므로 Java `String.split` 규칙으로 맞춤 |
| `Map.of("documents", 1, "chunks", ...)` (`ingest`), `Map.of(...)` (`metadata()`) | `mapOf(...)` — `/ingest` 응답의 JSON 키 순서가 선언 순서로 고정 (Java `Map.of`는 실행마다 다름, 내용은 같음). `metadata()`는 `Document`가 `HashMap`으로 복사해 저장하므로, 저장·임베딩되는 메타데이터 순서는 Java와 같음 (DB·임베딩 입력 비교로 확인) |
| `block.strip()` (`ingest` 블록 다듬기) | `block.trim(Character::isWhitespace)` — Kotlin에서는 `strip()`을 부를 수 없고(컴파일 오류), Kotlin `trim()`은 NBSP 등도 지우므로 Java `strip()` 기준으로 맞춤 |
| `d.getMetadata().getOrDefault("source", "unknown")` (`recommend` 검색 로그·근거 연결) | `metadata["source"] ?: "unknown"` — `Document`는 메타데이터 null 값을 거부하므로 `?:`가 `getOrDefault`와 같음 (ch7과 같은 관례) |
| `d.getText().substring(0, Math.min(80, ...))` (`recommend` 검색 로그) | `requireText().take(80)` — `getText()`가 `@Nullable`이라 텍스트가 없으면 원인 메시지와 함께 실패 (Java는 같은 자리에서 NPE, ch8 관례) |
| `"[출처: %s]\n%s".formatted(..., d.getText())` + `Collectors.joining` (근거 연결) | `joinToString { "[출처: ${...}]\n${d.text}" }` — 텍스트가 없는 Document는 위 검색 로그에서 이미 실패하므로(Java도 같은 자리에서 NPE) 여기서는 늘 텍스트가 있음 |
| `.entity(Recommendation.class)` — null이면 다음 줄 `rec.evidences()`에서 NPE | `checkNotNull(...entity(...))` — `entity()`가 `@Nullable`이라 같은 500을 원인 메시지와 함께 냄. LLM 응답이 비면 둘 다 Jackson 예외로 500 (모의 서버로 확인) |
| `retrieved.stream().map(Document::getText).reduce("", (a, b) -> a + "\n" + b)` (`EvidenceVerifier` 원문 모음) | `map { it.text }.joinToString("\n")` — Java는 맨 앞에 `\n`이 하나 더 붙지만 `normalize`가 공백을 모두 지워 결과가 같음. 반복 문자열 연결 대신 한 번에 이어 붙임 |
| `e.quote() == null \|\| e.quote().isBlank()` (`EvidenceVerifier`) | `e.quote.all(Character::isWhitespace)` — `quote`는 null이면 `""`로 들어오고(위 `@JsonSetter`), Kotlin `isBlank()`는 NBSP 등도 공백으로 봐서 Java `isBlank()` 기준으로 맞춤 (ch7·ch8 관례) |
| 경고 문구 `"... 비어 잇습니다 ..."`, `"(환각  의심)"` (`EvidenceVerifier`) | 응답 `warnings`에 그대로 나가므로 오타·공백 두 칸까지 Java와 같게 둠 |

ch9 Kotlin에서 추가로 다듬은 점 (외부 동작은 Java와 동일):

- `route()`의 `if` 연쇄를 `when`으로
- `recommend`: 검색 결과가 없으면 바로 반환하고 로그는 그 뒤에 (Java `if / else`와 같은 동작), 경고 목록은 `buildList`로 만든 읽기 전용 목록
- 메타데이터 `source` 조회와 텍스트 확인을 private 확장 함수(`Document.source()`·`requireText()`)로
- 문서 읽기를 `InputStreamReader` + `FileCopyUtils.copyToString` 대신 `Resource.getContentAsString(UTF_8)`로 (Spring 내부에서 같은 방식으로 읽음)
- 로거와 `MAX_BLOCK_CHARS`는 `companion object`, 정규식(`Pattern`·`Regex`)과 시스템 프롬프트는 파일 최상위 private 상수로

#### ch10

| Java | Kotlin |
|---|---|
| `spring-ai-starter-mcp-client` (`build.gradle`) | 같은 스타터에서 `jackson-dataformat-yaml`(Jackson 3)을 `exclude` — `spring-ai-client-chat`은 `json-schema-validator`에서 이 모듈을 빼 두었지만 MCP SDK(`mcp-json-jackson3`) 경로는 빼지 않는다. Java의 dependency-management 플러그인은 이 제외를 적용해 런타임에 없고, Gradle 기본 해석을 쓰는 Kotlin 빌드에서는 남는다. 남으면 Spring MVC가 YAML 변환기를 등록해 `Accept: application/yaml` 요청의 오류 응답이 Java(빈 본문)와 달리 YAML 본문이 되므로 뺀다. 그래서 실행 jar 라이브러리는 Kotlin 모듈 하나만 빼고 Java와 같음 |
| `getOrderStatus(@ToolParam(...) String orderId)`, `getCurrentWeather(@ToolParam(...) String city)` (도구 파라미터) | `orderId: String`·`city: String` non-null (요청 DTO non-null 관례, ch3·ch9). 도구 정의(이름·설명·입력 스키마 `required`)는 Java와 글자 단위로 같음. LLM이 인자를 빼거나 null로 보내면 (주문이 없는 사용자의 `getOrderStatus`를 빼고) 둘 다 `ToolExecutionException`이고, 기본 설정(`spring.ai.tools.throw-exception-on-error=false`)에서는 그 메시지가 도구 결과로 모델에 전달되어 HTTP는 200. 다른 점은 셋: Java는 `[Tool 호출]` 로그를 남긴 뒤 `trim()`에서 NPE, Kotlin은 메서드에 들어가기 전에 NPE라 로그가 없음 / 모델이 받는 메시지가 Java `Cannot invoke "String.trim()" ...`, Kotlin `Parameter specified as non-null is null: ...` / 주문이 없는 사용자의 `getOrderStatus`는 Java가 `filter`를 돌지 않아 `주문번호 'null'는 ...` 정상 문구를 돌려줌 (모의 서버로 확인) |
| `Map.of(..., "answer", answer)` — `content()` 결과가 null이면 NPE(500) (`/api/tool/ask`·`/ask-notool`·`/api/mcp/ask`) | `checkAnswer(answer)` — `content()`가 JSpecify `@Nullable`이라 null이면 `checkNotNull`로 500 (ch5·ch7 관례). OpenAI가 내용 없이(`content: null`) 답하면 Spring AI가 `""`로 넘겨 둘 다 200에 빈 `answer` (모의 서버로 확인) |
| 텍스트 블록 시스템 프롬프트 (`toolChatClient`) | `"""...""".trimIndent() + "\n"` 파일 최상위 상수 — 끝 줄바꿈까지 Java와 글자 단위로 같음 (ch4·ch7 관례). 「사실만으로답하고」의 띄어쓰기 누락도 프롬프트 문구라 그대로 둠 |
| `city.trim()`, `orderId.trim()` (`WeatherTools`·`OrderTools`) | `trim { it <= ' ' }` — Kotlin `trim()`은 NBSP 등도 지우므로 Java `String.trim()` 기준(코드값 `' '` 이하만 제거)으로 맞춤 (ch6~ch8 관례). 공백·탭·줄바꿈·NBSP 인자로 결과가 같음을 확인 |
| `o.id().equalsIgnoreCase(orderId.trim())` + `stream().filter().findFirst().map().orElse()` (`getOrderStatus`) | `it.id.equals(id, ignoreCase = true)` + `firstOrNull { } ?: return` — JVM에서는 `equalsIgnoreCase`를 그대로 부름 |
| `"%s의 현재 날씨: %s".formatted(city, weather)` (`WeatherTools`) | `"${city}의 현재 날씨: $weather"` — `$city의`라고 쓰면 한글까지 식별자로 읽혀 컴파일 오류라 중괄호로 끊음 |
| `Map.of("mode", ..., "question", q, "answer", answer)` 응답, `/api/mcp/ask`의 `Map.of("question", q, "note", ...)` | `mapOf(...)` — JSON 키 순서가 선언 순서로 고정 (Java `Map.of`는 실행마다 다름, 내용은 같음) |
| `private record Order(...)` + `static final Map<String, List<Order>> ORDER_DB`, `FAKE_WEATHER` | `private data class Order` + `companion object`의 `ORDER_DB`·`FAKE_WEATHER` (`mapOf`·`listOf` 읽기 전용) |

ch10 Kotlin에서 추가로 다듬은 점 (외부 동작은 Java와 동일):

- 인증 주체의 주문 조회 `ORDER_DB.getOrDefault(currentUser, List.of())`를 private 함수 `ordersOfCurrentUser()`(`ORDER_DB[currentUser].orEmpty()`)로
- 주문 목록 `Collectors.joining("\n")` → `joinToString("\n") { ... }`, 주문번호 `trim`은 `filter` 밖에서 한 번만 계산 (Java는 주문마다 다시 계산)
- 날씨 조회 실패 분기를 `if (weather == null) return ...` 대신 `?: return`으로
- `McpController.ask`: `if (mcpTools == null) { return ... } else { for (int i ...) }` → `getIfAvailable() ?: return mapOf(...)` + `toolCallbacks.forEachIndexed { }` (표준 출력까지 같음). 응답에 나가는 note 문구는 파일 최상위 `const val`로 두고 쉼표 위치까지 Java와 같게

#### ch11

| Java | Kotlin |
|---|---|
| `record Receipt(String storeName, String date, Integer totalAmount, List<String> items)` (`VisionService`, 영수증 `entity()` 대상) | `data class Receipt` — 네 필드와 `items` 원소까지 nullable(`List<String?>?`). LLM이 값을 null로 주거나 빼도 Java처럼 null을 담음 (jackson-module-kotlin은 목록 원소의 null도 검사하므로 원소도 nullable). 대신 `entity()`가 프롬프트에 붙이는 JSON 스키마가 Java와 다름: Spring AI `KotlinModule`이 Kotlin nullable 여부로 정해 `required`가 없고 타입이 `["string", "null"]` 같은 형태 (Java는 네 필드 모두 `required`, 단일 타입. 원소 타입 `items.items`는 같음). 모두 non-null로 두면 스키마는 같아지지만 null·누락 값에서 Kotlin만 500이라, 읽을 수 없는 항목이 흔한 영수증에는 null 허용을 택함 (ch4 `confidence: Double?`와 같은 쪽). `@JsonProperty(required = true)`를 붙여도 null 포함 타입이 남아 같아지지 않음. begin에서는 `entity()`를 부르지 않아 아직 차이가 없음 |
| 빈자리 `ImageResponse res = null;` 뒤 `res == null \|\| res.getResult() == null \|\| res.getResult().getOutput() == null`이면 예외 (`ImageGenService.generate`) | `val res: ImageResponse? = null` + `checkNotNull(res?.result) { ... }` — 같은 `IllegalStateException`·메시지. `getResult()`는 `@Nullable`이지만 `ImageGeneration.getOutput()`은 `@NullMarked` 패키지의 non-null이라 따로 확인하지 않음. 두 번째 예외(URL·base64 둘 다 없음)는 `error(...)` |
| `imageUrl == null \|\| imageUrl.isBlank()` (`generate`) | private 확장 함수 `isNullOrJavaBlank()` — Java `isBlank()`와 같은 `Character.isWhitespace` 기준 (Kotlin `isNullOrBlank()`는 NBSP 등도 공백으로 봄, ch7·ch8 관례) |
| `return null` 빈자리 (컨트롤러 5개 핸들러, `describe`·`extractReceipt`·`transcribe`) | 반환형 nullable (`Map<String, Any>?`, `Receipt?`, `ResponseEntity<ByteArray>?`, `String?`) — 지금은 모든 엔드포인트가 200 빈 응답으로 Java와 같음 |
| `speak()`의 `speechModel.call(text)` (`byte[]`) | `ByteArray` non-null — `OpenAiAudioSpeechModel.call(String)`이 `@NullMarked` 패키지의 non-null 반환 |
| multipart 핸들러의 `throws IOException` | 생략 — Kotlin에는 checked 예외가 없고 Spring은 리플렉션으로 호출 |

## 실행 방법

### 1. OpenAI API 키 설정

API 키는 저장소에 커밋하지 않고 환경변수 `OPENAI_API_KEY`로 주입합니다.
`application.yml`은 `${OPENAI_API_KEY}`를 참조만 합니다.

**macOS** — 키체인에 저장하고 셸 시작 시 불러오기:

```zsh
# 프롬프트가 뜨면 키를 붙여넣기 (화면에 표시되지 않음, -U: 이미 있으면 덮어쓰기)
security add-generic-password -U -a "$USER" -s OPENAI_API_KEY -w

# ~/.zshrc에는 키체인 조회 명령만 추가 (키 값은 파일에 남지 않음)
# 최초 1회만 실행 — 다시 실행하면 같은 줄이 중복으로 추가됨
echo 'export OPENAI_API_KEY="$(security find-generic-password -a "$USER" -s OPENAI_API_KEY -w 2>/dev/null)"' >> ~/.zshrc
source ~/.zshrc
```

**현재 터미널에서만 사용** (터미널을 닫으면 사라짐):

```zsh
# zsh (macOS 기본 셸)
read -rs "OPENAI_API_KEY?OpenAI API Key: " && echo && export OPENAI_API_KEY
```

```bash
# bash (Linux 등)
read -rsp "OpenAI API Key: " OPENAI_API_KEY && echo && export OPENAI_API_KEY
```

### 2. 실행

```bash
cd Java/ch4_begin      # 챕터 폴더로 이동 (Kotlin 버전은 cd Kotlin/ch4_begin)
./mvnw spring-boot:run
```

웹 프로젝트(ch3~ch5, ch7~ch11)는 모두 기본 포트 8080을 사용합니다. 동시에 띄우려면 한쪽을 `./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081`로 실행하세요.

ch6은 Gradle 프로젝트이고, 웹 서버 없이 데모 결과를 콘솔에 출력하고 끝나는 CLI 앱입니다. `--demo`로 데모를 고릅니다 (생략하면 `similarity`).

```bash
cd Java/ch6_begin      # Kotlin 버전은 cd Kotlin/ch6_begin
./gradlew bootRun --args='--demo=similarity'   # chunking | minirag
```

ch7은 Gradle 웹 프로젝트(기본 포트 8080)이고, 벡터 저장소로 PostgreSQL + pgvector를 씁니다. Docker로 DB를 먼저 띄운 뒤 실행합니다.

```bash
cd Java/ch7_begin      # Kotlin 버전은 cd Kotlin/ch7_begin
docker compose up -d   # pgvector 기동 (localhost:5432, DB ragdb / 계정 rag)
./gradlew bootRun
```

Java와 Kotlin의 `docker-compose.yml`은 같은 컨테이너(`rag-pgvector`)를 쓰므로 한 번만 띄우면 됩니다.
두 앱을 동시에 띄우려면 한쪽을 `./gradlew bootRun --args='--server.port=8081'`로 실행하세요.
로컬 5432 포트가 이미 쓰이고 있으면 `docker-compose.yml`의 호스트 쪽 포트와 `application.yml`의 datasource URL을 함께 바꾸세요.

ch8도 ch7과 같은 구성(Gradle 웹 프로젝트 + pgvector)입니다.

```bash
cd Java/ch8_begin      # Kotlin 버전은 cd Kotlin/ch8_begin
docker compose up -d
./gradlew bootRun
./gradlew test -Peval  # 평가 테스트(RagQualityTest) — LLM 호출 비용이 들어 기본 ./gradlew test에서는 빠짐
```

`RagQualityTest`는 세 가지를 확인합니다: 연차 질문(근거가 검색되고 `RelevancyEvaluator`가 통과로 판정), 환각 방어(문서에 없는 질문에 「확인할 수 없습니다」), 평가 세트 기준선(15문항 중 11문항 이상 통과).
`application.yml`의 DB를 그대로 쓰므로 `/api/tuning/ingest-all`로 적재한 뒤 실행하세요(적재 전에는 근거가 없어 연차·기준선 테스트가 실패). 한 번 실행에 OpenAI를 최대 임베딩 17회·채팅 30회 부릅니다.
기준선 테스트가 출력하는 평가 리포트는 Gradle 콘솔에는 나오지 않고 `build/reports/tests/test/index.html`(테스트의 Standard output)에서 볼 수 있습니다.
테스트 JVM에는 Mockito를 `-javaagent`로 붙여 두어 JDK 21+의 동적 에이전트 로딩 경고가 나오지 않습니다.

ch8의 `docker-compose.yml`은 ch7과 컨테이너 이름(`rag-pgvector`)이 같지만 Compose 프로젝트(폴더 이름 `ch7_begin`/`ch8_begin`)가 다릅니다.
그래서 ch7 컨테이너가 남아 있으면 이름이 겹쳐 `docker compose up`이 실패하니, ch7 폴더에서 `docker compose down`(데이터 볼륨은 남음)으로 먼저 지우세요.
ch7 컨테이너를 그대로 켜서 써도 되지만, 그러면 ch7에서 적재한 청크가 같은 `vector_store` 테이블에 섞입니다.

ch9도 같은 구성(Gradle 웹 프로젝트 + pgvector)입니다.

```bash
cd Java/ch9_begin      # Kotlin 버전은 cd Kotlin/ch9_begin
docker compose up -d
./gradlew bootRun
```

ch9의 `docker-compose.yml`도 컨테이너 이름이 `rag-pgvector`라, ch7·ch8 컨테이너가 남아 있으면 그 폴더에서 `docker compose down`으로 먼저 지우세요.

ch10은 Gradle 웹 프로젝트(기본 포트 8080)이고 DB가 필요 없습니다.

```bash
cd Java/ch10_begin     # Kotlin 버전은 cd Kotlin/ch10_begin
./gradlew bootRun
```

MCP 클라이언트(`/api/mcp/ask`)는 기본으로 꺼져 있습니다(`spring.ai.mcp.client.enabled: ${MCP_ENABLED:false}`). 켜려면 Node.js(`npx`)를 설치하고 아래처럼 실행하세요. 앱이 `npx -y @modelcontextprotocol/server-filesystem`으로 파일시스템 MCP 서버를 띄우고, `MCP_FS_PATH`(기본 `/tmp/mcp-docs`) 폴더를 그 서버의 도구로 다룹니다.

```bash
mkdir -p /tmp/mcp-docs
MCP_ENABLED=true ./gradlew bootRun     # 다른 폴더를 쓰려면 MCP_FS_PATH=/경로 를 함께 지정
```

`MCP_FS_PATH` 폴더가 없거나 열 수 없으면 MCP 서버가 `None of the specified directories are accessible`을 남기고 바로 종료하고, 앱은 MCP 클라이언트 초기화를 20초 기다리다 시작에 실패합니다(`Client failed to initialize`). Node.js(`npx`)가 없을 때도 같은 방식으로 시작에 실패합니다(`/api/mcp/ask`의 note 안내는 MCP가 꺼져 있을 때만 나옵니다). 상대 경로는 앱 프로세스의 작업 폴더(`./gradlew bootRun`이면 프로젝트 폴더, IntelliJ면 실행 구성의 Working directory) 기준으로 풀리므로 `MCP_FS_PATH`에는 절대 경로를 넣는 편이 안전합니다.

ch11도 Gradle 웹 프로젝트(기본 포트 8080)이고 DB가 필요 없습니다. 대신 OpenAI 계정에 Vision(`gpt-4o-mini`)·이미지 생성(`gpt-image-1-mini`)·STT(`whisper-1`)·TTS(`gpt-4o-mini-tts`) 모델을 쓸 권한이 있어야 합니다.

```bash
cd Java/ch11_begin     # Kotlin 버전은 cd Kotlin/ch11_begin
./gradlew bootRun
```

업로드 파일은 25MB까지 받습니다(`spring.servlet.multipart.*`). 실습용 샘플(영수증 이미지 2장, 음성 3개)은 `src/main/resources/samples/`에 있습니다.

Gradle toolchain이 JDK 25를 찾아 컴파일·실행하므로 JDK 25가 설치돼 있어야 합니다 (`JAVA_HOME`이 다른 버전이어도 됩니다).

ch4의 Jev 리뷰 분석(`POST /api/movies/review/jev`)은 기본으로 꺼져 있어 503을 돌려줍니다.
켜려면 TypeSafe API 키를 환경변수 `TYPESAFE_API_KEY`로 넣고 `JEV_ENABLED=true`로 실행하세요.
키는 OpenAI 키와 같은 방법으로 넣으면 됩니다.

```zsh
read -rs "TYPESAFE_API_KEY?TypeSafe API Key: " && echo && export TYPESAFE_API_KEY
JEV_ENABLED=true ./mvnw spring-boot:run
```

ch3은 시작할 때 `AiRunner`가 샘플 질문을 한 번 보내고 답변을 콘솔에 출력합니다. 이때 OpenAI API 사용량이 발생합니다.

> ch3은 테스트(`./mvnw test`)와 패키징(`./mvnw package`)도 `@SpringBootTest`로 애플리케이션을 띄우므로
> `AiRunner`가 실행됩니다. 즉 `OPENAI_API_KEY`가 필요하고 API 호출이 발생합니다.
> 키 없이 빌드만 하려면 `./mvnw package -DskipTests`를 사용하세요.

### 3. API

#### ch3

| 메서드 | 경로 | 설명 |
|---|---|---|
| GET | `/api/ai/ask?question=...` | 질문을 보내고 답변 전체를 한 번에 받음 (`call()`) |
| GET | `/api/ai/stream?question=...` | 답변을 SSE(`text/event-stream`)로 조각조각 받음 (`stream()`) |
| GET | `/api/ai/model` | 현재 사용 중인 ChatModel 클래스와 모델 이름 |
| POST | `/ask` | JSON 본문 `{"question": "..."}` → `{"answer": "..."}` (서비스 계층에서 `ChatModel` + `PromptTemplate` 사용) |

`http/chat.http`에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.

#### ch4

| 메서드 | 경로 | 설명 |
|---|---|---|
| GET | `/api/movies/one?title=기생충` | 영화 한 편을 `Movie`로 받음 (`entity(Movie.class)`) |
| GET | `/api/movies/by-director?director=봉준호&count=3` | 감독 대표작을 `List<Movie>`로 받음 (`ParameterizedTypeReference`) |
| GET | `/api/movies/raw-json-trap?title=기생충` | 함정 — 문자열로 JSON을 요청하면 응답에 `` ```json `` 펜스가 붙을 수 있음 |
| GET | `/api/movies/raw-json-fixed?title=기생충` | 대응 — 프롬프트에 마크다운 금지를 명시 |
| GET | `/api/movies/format` | `entity()`가 프롬프트 뒤에 자동으로 붙이는 포맷 지시문(JSON 스키마). OpenAI 호출 없음 |
| POST | `/api/chat/{conversationId}` | 본문(`text/plain`)의 메시지로 대화. 같은 `conversationId`면 최근 10개 메시지를 기억 |
| GET | `/api/chat/{conversationId}/stream?message=...` | 대화 기억 + SSE 스트리밍 |
| POST | `/api/movies/review/llm` | 본문(`text/plain`)의 영화 리뷰를 LLM으로 분석해 `ReviewAnalysis`(장르·감정 점수·스포일러·확신도)로 받음 (`entity()`, 확신도는 null) |
| POST | `/api/movies/review/jev` | 같은 리뷰를 Jev로 분석 (LLM에 형식을 부탁하는 대신 정해진 보기 중에서 고르게 하는 방식). `jev.enabled=false`(기본)면 503 |

`/api/movies/*`의 쿼리 파라미터는 생략하면 위 예시 값이 기본값으로 쓰입니다.
`http/movie.http`, `http/memory-chat.http`에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.
`review-compare.sh`는 `REVIEW.md`의 테스트 리뷰 6건을 두 리뷰 분석 엔드포인트에 차례로 보내 결과를 나란히 보여 줍니다 (앱을 띄운 뒤 `./review-compare.sh`, Jev를 켜지 않았다면 Jev 쪽은 503).

SSE 응답에는 `charset`이 붙지 않아 IntelliJ HTTP Client가 한글을 ISO-8859-1로 읽어 깨뜨립니다.
그래서 ch4는 `spring.servlet.encoding.force-response: true`로 응답에 `charset=UTF-8`을 붙입니다
(Spring Boot 4에서는 예전 이름 `server.servlet.encoding.*`가 동작하지 않습니다).

#### ch5

모든 엔드포인트는 `GET`이고 `/api/s05` 아래에 있습니다. 쿼리 파라미터를 생략하면 코드에 정한 예시 값이 기본값으로 쓰입니다.

| 경로 | 설명 |
|---|---|
| `/quality/summary?article=...` | "이 기사 요약해줘" vs 역할·형식·제약을 명시한 프롬프트의 답변·토큰 수 비교 (기사 생략 시 예시 기사) |
| `/role/separated?question=...` | system(Spring 전문가 규칙) / user(질문) 채널을 나눠 호출 |
| `/role/anti-pattern?question=...` | 안티패턴(규칙과 질문을 한 덩어리로) vs 채널 분리 비교 |
| `/system-prompt/customer-center?company=...&question=...` | 4요소(역할·형식·제약·톤) 시스템 프롬프트 파일로 만든 고객센터 봇 |
| `/system-prompt/out-of-policy?company=...&question=...` | 정책에 없는 질문으로 제약의 효과 확인 |
| `/template/travel/concat` · `/template/travel` · `/template/travel/custom` | 문자열 연결(+) vs `PromptTemplate` 변수 바인딩, 템플릿 재사용 |
| `/template/prompt-file` | 현재 로딩된 `prompts/system.st` 원문 |
| `/template/chat/raw` · `/template/chat?service=...` | 프롬프트 파일을 `system()`에 그대로 전달({service} 미치환) vs 바인딩 후 전달 |
| `/technique/zero-shot` · `/technique/few-shot` · `/technique/shot/compare` | 감성 분류 Zero-shot vs Few-shot |
| `/technique/cot/compare?problem=...` | Chain-of-Thought 유무 비교 |
| `/technique/cheatsheet` | 증상별 프롬프트 기법 처방표. OpenAI 호출 없음 |
| `/injection/defense?userInput=...` · `/injection/defense/benign` | 프롬프트 인젝션 3중 방어(입력 검증 → 시스템 프롬프트 방어 → 출력 검증) 판정과 오탐 점검 |
| `/korean/ab-test` · `/korean/system-diet` · `/korean/output-language` | 한국어 vs 영어 지시 A/B, 시스템 프롬프트 길이(고정비), 출력 언어 명시 유무 |
| `/lab/prompt-versions?article=...&runs=3` | 같은 기사로 V1~V4 프롬프트를 각 1~3회 실행 (최대 12회 호출) |

ch5의 엔드포인트는 모두 동작합니다. 다만 강의를 따라 실습하는 중이라, `/injection/*`은 차단 안내 문구가 아직 비어 있어 차단되면 `finalAnswer`가 `null`입니다.
`http/section5-prompt-engineering.http`에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.

#### ch6 — CLI 데모 (API 없음)

| `--demo=` | 내용 |
|---|---|
| `similarity` (기본) | 임베딩 유사도 — "고양이"와 후보 문장들의 코사인 유사도를 비교해, 절대값보다 순위와 격차가 의미 있다는 점을 확인 |
| `chunking` | 청크 크기 비교 — 같은 사내 규정 문서를 청크 크기 200 / 500 / 1000으로 나눠 정밀 매칭과 문맥 보존의 트레이드오프 확인 |
| `minirag` | 미니 RAG — DB 없이 `SimpleVectorStore`(인메모리)로 적재 → 검색 → 근거 주입 → 생성 흐름을 보고, RAG 미적용 답변과 비교 |

`similarity`는 OpenAI 임베딩(`text-embedding-3-small`)을 호출해 유사도 표를 출력합니다.
`chunking`은 OpenAI 없이 로컬에서 토큰 단위로 나눠 청크 수·평균 길이·미리보기를 출력합니다.
`minirag`는 사내 규정 문서를 400 토큰 청크로 나눠 `SimpleVectorStore`에 임베딩해 두고, 질문과 가까운 근거 3건을 찾아 주입한 답변과 RAG 미적용 답변(`gpt-4o-mini`)을 나란히 출력합니다.

#### ch7

모든 엔드포인트는 `/api/rag` 아래에 있습니다.

| 메서드 | 경로 | 설명 |
|---|---|---|
| POST | `/api/rag/ingest` | 샘플 문서(`docs/company-policy.txt`) 적재 — 로딩 → 메타데이터 → 청킹(`rag.chunk-size`=500 토큰) → 임베딩 저장. `{"documents", "chunks", "chunkSize"}` 반환 |
| POST | `/api/rag/ingestPdf` | PDF(`docs/sample-contract.pdf`) 적재 — 페이지 단위 Document + page 메타데이터 |
| GET | `/api/rag/search?q=...&topK=...&source=...` | LLM 호출 없이 유사도 검색만 (적재 품질 검증용). `topK`·`source`(메타데이터 필터)는 선택 |
| GET | `/api/rag/ask?q=...` | RAG 질의응답 (`QuestionAnswerAdvisor`) |
| GET | `/api/rag/ask-norag?q=...` | RAG 미적용 답변 (비교용) |

ch7의 엔드포인트는 모두 동작합니다. `http/rag.http`에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.
`/ingest`·`/ingestPdf`는 호출할 때마다 같은 청크를 새 id로 다시 저장합니다(중복 적재). 처음부터 다시 하려면 `docker exec -it rag-pgvector psql -U rag -d ragdb -c "TRUNCATE vector_store;"`로 비우세요.

#### ch8

| 메서드 | 경로 | 설명 |
|---|---|---|
| POST | `/api/tuning/ingest-all` | 사내 규정 문서를 청크 크기별(`rag.chunk-sizes`=200·500·1000 토큰)로 나눠 적재. 청크마다 `chunkSize` 메타데이터를 붙여 같은 테이블 안에서 구분. 크기별 `{"chunks", "avgChars"}` 반환 (기본 설정에서 11·4·2개) |
| GET | `/api/tuning/compare?q=...&topK=2` | 같은 질문으로 청크 크기별 검색 결과를 나란히 비교 (LLM 호출 없음). 크기별 `[{"score", "chars", "text"}]`와 `_hint` 반환 |
| GET | `/api/tuning/search?q=...&topK=4&threshold=0.0&chunkSize=...&category=...` | 검색 파라미터 실험 — topK·유사도 임계값·메타데이터 필터 (`chunkSize`·`category`는 선택, 함께 주면 `&&`로 묶음). LLM 호출 없음. `{"question", "params", "hitCount", "hits": [{"score", "text"}]}` 반환 |
| GET | `/api/rag/ask?q=...` | 현재 설정(`rag.active-chunk-size`·`top-k`·`similarity-threshold`)으로 질의응답. `q`만 받고, 검색 설정은 `application.yml`의 `rag.*`로 바꿉니다. 근거가 없으면 LLM을 부르지 않고 「제공된 문서에서 확인할 수 없습니다.」를 반환. `{"question", "answer", "evidenceCount", "contextTokensApprox"}` 반환 |
| POST | `/api/eval/run` | 평가 세트(`eval/evaluation-set.json`, 일반 9·경계 3·함정 3문항) 전체 실행. 문항마다 위 `/api/rag/ask`와 같은 RAG를 돌리고, 함정 문항은 「확인할 수 없습니다」라고 답해야 통과, 답할 수 있는 문항은 `RelevancyEvaluator`(LLM-as-a-Judge)가 판정. `{"overallPassRate", "passRateByType", "avgContextTokensApprox", "failedIds", "items", "hint"}` 반환 |

`topK`·`threshold`는 생략하면 위 예시 값이 기본값으로 쓰입니다.
ch8의 엔드포인트는 모두 동작합니다. `http/tuning.http`(적재·비교·검색), `http/rag.http`(질의응답), `http/eval.http`(평가 실행)에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.
`/api/eval/run`은 `/ingest-all`로 적재한 뒤 호출하세요. 적재 전에는 모든 문항이 「확인할 수 없습니다」로 답해 함정 3문항만 통과합니다. 한 번에 OpenAI를 최대 임베딩 15회·채팅 27회 부르고 시간이 걸려, `eval.http`는 응답 대기 시간을 5분으로 늘려 둡니다.
`/ingest-all`은 호출할 때마다 같은 청크를 새 id로 다시 저장합니다(중복 적재). 처음부터 다시 하려면 ch8 폴더에서 `docker compose exec pgvector psql -U rag -d ragdb -c "TRUNCATE vector_store"`로 비우세요.

#### ch9

| 메서드 | 경로 | 설명 |
|---|---|---|
| POST | `/api/expert/ingest` | 인스턴스 스펙·요금 문서(`docs/cloud-instances.txt`)를 빈 줄 기준 블록으로 나눠 적재 (800자를 넘는 블록만 `TokenTextSplitter`로 추가 분할). `{"documents", "chunks"}` 반환 (기본 문서는 19청크) |
| POST | `/api/expert/recommend` | JSON 본문 `{"vcpu", "memGb", "budget", "workload"}`(월 예산 USD·용도)로 근거 검색 → 구조화 판정(`entity()`) → 인용문 검증 → HITL 라우팅. `{"decision", "score", "reason", "evidences", "evidenceVerified", "warnings", "routing"}` 반환. `routing`은 score가 `expert.auto-approve-score`(80) 이상이면 `AUTO_APPROVE`, `expert.review-required-score`(50) 이상이면 `REVIEW_REQUIRED`, 미만이면 `HOLD`. 인용문이 검색된 문서에 없거나 비어 있으면 `evidenceVerified: false`와 경고를 담고 score를 최대 49로 낮춤(→ `HOLD`) |

ch9의 엔드포인트는 모두 동작합니다. `http/expert.http`에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다.
`/recommend`는 한 번에 OpenAI를 임베딩 1회·채팅 1회 부르고, `/ingest`는 임베딩 1회(19청크)를 부릅니다. 적재 전에는 근거가 없어 채팅을 부르지 않고 「판단 보류」(`HOLD`, 경고 `검색 결과 0건`)를 돌려줍니다.
`/ingest`는 호출할 때마다 같은 청크를 새 id로 다시 저장합니다(중복 적재). 처음부터 다시 하려면 ch9 폴더에서 `docker compose exec pgvector psql -U rag -d ragdb -c "TRUNCATE vector_store"`로 비우세요.

#### ch10

| 메서드 | 경로 | 설명 |
|---|---|---|
| GET | `/api/tool/ask?q=...` | 도구(`WeatherTools`·`OrderTools`)를 등록한 ChatClient에 질문. 모델이 도구 호출을 요청하면 앱이 실행해 결과를 넣고 다시 호출(LLM 호출 2회). `{"mode": "WITH-TOOLS", "question", "answer"}` 반환 |
| GET | `/api/tool/ask-notool?q=...` | 비교용 — 도구 없이 답변(실시간 날씨·주문 데이터를 가져오지 못함). `{"mode": "NO-TOOLS", "question", "answer"}` 반환 |
| GET | `/api/mcp/ask?q=...` | MCP 서버(파일시스템)가 제공하는 도구로 답변. `MCP_ENABLED=true`와 Node.js가 필요. `{"mode": "MCP", "question", "answer"}` 반환. MCP가 꺼져 있으면 OpenAI를 부르지 않고 `{"question", "note"}`(켜는 방법 안내) 반환 |

도구는 날씨(서울·부산·제주 고정 데이터)와 주문 조회 두 종류입니다. 주문 도구는 LLM이 넘긴 사용자 ID를 믿지 않고 서버가 아는 인증 주체(`demo.current-user`, 기본 `user-1024`)의 주문만 조회하도록 만듭니다(교안 10장 4절).
ch10의 엔드포인트는 모두 동작합니다. `http/tool.http`(도구 사용·미사용 비교, 다른 사용자 주문 조회 차단, MCP 파일 목록·내용 요약)에서 IntelliJ HTTP Client로 바로 호출해 볼 수 있습니다. MCP 요청은 질문에 기본 폴더 `/tmp/mcp-docs`를 적어 두었으니, `MCP_FS_PATH`를 바꾸면 질문의 경로도 바꾸세요(MCP 서버는 허용한 폴더 밖 경로를 거부합니다).
`/api/tool/ask`는 도구 호출이 한 차례면(한 응답에서 여러 도구를 함께 불러도) OpenAI 채팅을 2회(도구 판단 + 최종 답변) 부르고, 모델이 도구를 이어서 다시 부르면 그만큼 늘어납니다. `/ask-notool`은 1회입니다. `/api/mcp/ask`도 같은 방식이며, 요청마다 MCP 서버가 제공하는 도구 이름 목록(파일시스템 서버는 16개)을 표준 출력에 찍습니다.

#### ch11

| 메서드 | 경로 | 설명 |
|---|---|---|
| GET | `/api/image?prompt=...` | 프롬프트로 이미지 생성(`ImageModel`). 응답이 base64면 파일로 저장해 경로를 돌려줌 |
| POST | `/api/vision/describe` | multipart `file`(이미지)을 Vision 모델에 첨부해 설명 |
| POST | `/api/vision/receipt` | multipart `file`(영수증 이미지) → 구조화 객체 `{"storeName", "date", "totalAmount", "items"}` (`entity()`) |
| POST | `/api/stt` | multipart `file`(음성) → 텍스트 (한국어 지정) |
| GET | `/api/tts?text=...` | 텍스트 → 음성(mp3) |

ch11은 아직 begin 코드 상태라(실습하며 채움) 모든 엔드포인트가 OpenAI를 부르지 않고 200 빈 응답을 돌려줍니다. `prompt`·`text`·`file`이 없으면 400, 25MB를 넘는 파일은 413입니다.

## 참고

- 강의 예제 저장소: [joneconsulting/spring-ai-part1](https://github.com/joneconsulting/spring-ai-part1)
