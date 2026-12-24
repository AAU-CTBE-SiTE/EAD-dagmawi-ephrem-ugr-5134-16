# Spring AI with Ollama

## 1. Project Overview

This project demonstrates how to integrate a locally running Large Language Model (LLM) with a Spring Boot application using Spring AI and Ollama.

The application exposes a REST API that accepts user prompts and returns AI-generated responses.

### Technologies

- Java 21
- Spring Boot
- Spring AI
- Ollama
- Llama 3.2 (1B)
- Maven
- REST API

## 2. Architecture

The application follows a simple layered architecture:

1. **ChatController:** Receives HTTP requests and returns responses.
2. **AiChatService:** Contains the AI interaction logic.
3. **ChatClient:** Provides a fluent API for communicating with the AI model.
4. **OllamaChatModel:** Implements the model integration and communicates with Ollama.
5. **Ollama:** Runs the language model locally.

## 3. Core Spring AI Concepts

### ChatModel

`ChatModel` is a core Spring AI interface that defines a common abstraction for interacting with chat-based AI models.

It allows applications to communicate with different AI providers through a consistent API rather than depending directly on a specific provider.

### OllamaChatModel

`OllamaChatModel` is an implementation of `ChatModel` specifically designed to communicate with Ollama.

It handles communication with the local Ollama server and sends prompts to the configured language model.

### ChatClient

`ChatClient` is a higher-level, fluent API for interacting with AI models.

It simplifies prompt construction, sending requests, and retrieving responses.

Example:

```java
chatClient.prompt()
    .user("Explain Spring Boot")
    .call()
    .content();
```

The application uses `ChatClient` instead of directly calling `OllamaChatModel`.

### Spring Boot Auto-configuration

Spring Boot auto-configuration automatically configures application components based on available dependencies and application properties.

When the Spring AI Ollama starter is added, Spring AI automatically configures the necessary Ollama integration, including an `OllamaChatModel` and a `ChatClient.Builder`.

This allows us to inject the builder through constructor injection without manually creating the model or configuring its HTTP client.

## 4. Dependency Injection

The `AiChatService` receives `ChatClient.Builder` through its constructor.

```java
public AiChatService(ChatClient.Builder chatClientBuilder) {
    this.chatClient = chatClientBuilder.build();
}
```

Spring manages the dependencies and provides the configured builder automatically.

This demonstrates constructor injection and inversion of control.

## 5. Application Configuration

The application connects to the local Ollama server using:

```properties
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=llama3.2:1b
```

The first property specifies the Ollama server address, while the second selects the language model.

## 6. REST API

**Endpoint:** `POST /api/chat`

**Request:**

```json
{
  "prompt": "Explain what Spring AI is."
}
```

**Response:**

```json
{
  "response": "Spring AI is a framework that..."
}
```

The controller receives the prompt, passes it to the service, and returns the generated response.

## 7. Testing

The endpoint can be tested using Postman or curl.

```bash
curl -X POST http://localhost:8080/api/chat \
-H "Content-Type: application/json" \
-d "{\"prompt\":\"Explain Spring AI in simple terms\"}"
```

## 8. Execution Flow

1. The user sends a prompt through an HTTP request.
2. The controller receives the request.
3. The service passes the prompt to ChatClient.
4. ChatClient communicates with the configured chat model.
5. Ollama processes the prompt using Llama 3.2.
6. The generated response returns through the service and controller.
7. The client receives the AI-generated response.

## 9. Conclusion

This lab demonstrates how Spring AI simplifies the integration of Large Language Models into Spring Boot applications.

It also introduces model abstraction, provider-specific implementations, fluent APIs, constructor injection, and Spring Boot auto-configuration.