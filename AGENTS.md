# Agents.md

## 🎯 Цель проекта
Разработка REST API сервиса на Java Spring Boot — бот для ответов на вопросы о проблемах интернет-соединения.
Проект следует многослойной архитектуре (Controller → Service → ...), чистоте кода, принципам REST и best practices Spring Boot.

## 🧠 Стек технологий
- **Java 21+** (LTS)
- **Spring Boot 3.3+**
- **Thymeleaf** (шаблонизатор для страницы)
- **Maven**
- **Lombok** (опционально)

## 📁 Структура проекта
```
src/main/java/com/internetbot/
├── InternetBotApplication.java    # Точка входа
├── agent/
│   ├── InternetSupportAgent.java       # Интерфейс саб-агента
│   └── InternetSupportAgentImpl.java   # Вызывает opencode subagent через CLI
├── controller/
│   └── InternetBotController.java  # Контроллер (GET /, POST /ask, POST /clear)
├── model/
│   └── QuestionAnswer.java         # Модель вопроса-ответа
├── service/
│   └── InternetSupportService.java # Сервис: делегирует агенту, сохраняет историю
└── store/
    └── QaStore.java                # In-memory хранилище истории
src/main/resources/
├── application.yml
├── templates/
│   └── index.html                  # Страница с формой вопроса и историей
└── static/css/
    └── style.css                   # Стили
.opencode/agents/
└── internet-support-agent.md       # Глобальный opencode subagent
```

## 🤖 Саб-агент: opencode internet-support-agent
Глобальный opencode subagent (`.opencode/agents/internet-support-agent.md`):
- **model**: `opencode/deepseek-v4-flash-free`
- **mode**: `all` (может использоваться как subagent и как primary agent)
- **permissions**: только `webfetch` и `websearch`
- Отвечает на вопросы об интернет-соединении: Wi-Fi, DNS, роутер, скорость, ping и т.д.
- Даёт пошаговые инструкции на русском языке

## 🔄 Архитектура вызова
```
Пользователь → Controller → Service → InternetSupportAgent (opencode CLI)
```
- `InternetBotController` принимает вопрос от пользователя
- `InternetSupportService` делегирует вопрос агенту и сохраняет историю
- `InternetSupportAgentImpl` вызывает `opencode run --agent internet-support-agent` через subprocess
- opencode subagent обрабатывает вопрос через модель `opencode/deepseek-v4-flash-free`
- Ответ возвращается пользователю через Thymeleaf шаблон

## 🚀 Запуск
```bash
set JAVA_HOME=C:\Program Files\Java\jdk-21
mvn spring-boot:run
```
Приложение доступно на http://localhost:8080

## 🧪 Сборка и тесты
```bash
set JAVA_HOME=C:\Program Files\Java\jdk-21
mvn clean test
```

## workflow
- Проанализировать задачу
- Определить классы для изменения или создания
- Создать список задач для выполнения
- Внести изменения в проекте (используя skills)
- Создать или исправить unit-test
- Запустить unit-test (если тесты провалились, исправить их и перезапустить, пока все тесты не будут корректно выполнены). Правила описаны в rules/TESTING_RULES.md
