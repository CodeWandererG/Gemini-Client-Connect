# Gemini Client Connect

A Spring Boot application demonstrating how to connect **Spring AI (`ChatClient`)** to **Google Gemini** (`gemini-2.5-flash`) using Gemini's OpenAI-compatible endpoint.

## Tech Stack
- **Java 17**
- **Spring Boot 3.4.1**
- **Spring AI 1.0.0** (`spring-ai-starter-model-openai` configured for Gemini)
- **Google Gen AI Java SDK** (`com.google.genai:google-genai:1.0.0`)

## Prerequisites
- Java 17+
- Maven (or IntelliJ IDEA with bundled Maven)
- A Gemini API key from [Google AI Studio](https://aistudio.google.com/)

## Configuration

Set your `GEMINI_API_KEY` environment variable (do not hardcode it in source files).

**PowerShell:**
```powershell
$env:GEMINI_API_KEY="your_actual_api_key_here"
```

**IntelliJ IDEA (Run Configuration):**
1. Open **Edit Configurations...** → select `SpringAppApplication`.
2. In **Environment variables**, add: `GEMINI_API_KEY=your_actual_api_key_here`.
3. Click **Apply** → **OK**.

`src/main/resources/application.properties` is already configured to use Gemini:
```properties
spring.application.name=spring-app
spring.ai.openai.api-key=${GEMINI_API_KEY}
spring.ai.openai.base-url=https://generativelanguage.googleapis.com/v1beta/openai
spring.ai.openai.chat.options.model=gemini-2.5-flash
```

## API Endpoints

### 1. Summarize Text
`POST /api/summary` — Summarizes the given text in 2 lines.

```bash
curl -X POST http://localhost:8080/api/summary \
  -H "Content-Type: text/plain" \
  -d "Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications that you can just run."
```

### 2. Chat with History
`POST /api/passMessage` — Sends a message to Gemini while maintaining conversation history in memory (`List<Message>`).

```bash
curl -X POST http://localhost:8080/api/passMessage \
  -H "Content-Type: text/plain" \
  -d "Hi, my name is Gaurav."
```

### 3. User Prompt Flow
`POST /api/userPrompt` — Appends a behavioral instruction directly inside the `.user(...)` prompt.

```bash
curl -X POST http://localhost:8080/api/userPrompt \
  -H "Content-Type: text/plain" \
  -d "What is dependency injection in Spring Boot?"
```

### 4. System Prompt Flow
`POST /api/systemPrompt` — Separates the app's instruction into the `.system(...)` role.

```bash
curl -X POST http://localhost:8080/api/systemPrompt \
  -H "Content-Type: text/plain" \
  -d "What is dependency injection in Spring Boot?"
```

## Postman Collection
A ready-to-import collection is included at:
`postman/Gemini-Client-Connect.postman_collection.json`

Import it into Postman via **Import** → select the JSON file.

## Running Tests
```powershell
mvn test
```
*(Note: `SpringAppApplicationTests` sets a dummy test property for `spring.ai.openai.api-key` so the Spring context loads without a real key.)*
