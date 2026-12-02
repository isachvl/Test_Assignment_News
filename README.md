# Publications App

Android-приложение для просмотра списка публикаций и их подробного содержимого. Данные загружаются через REST API [JSONPlaceholder](https://jsonplaceholder.typicode.com/).

## Функциональность

- Загрузка и отображение списка публикаций.
- Просмотр отдельной публикации по ID.
- Навигация между экранами.
- Обработка ошибок сетевых запросов.
- Отображение состояний загрузки, ошибки и отсутствия данных.

## Технологии и библиотеки

- **Kotlin** — основной язык разработки.
- **Jetpack Compose** — создание пользовательского интерфейса.
- **Material 3** — компоненты интерфейса.
- **Ktor Client + OkHttp** — выполнение сетевых запросов.
- **Kotlinx Serialization** — десериализация JSON.
- **Koin** — внедрение зависимостей (DI).
- **Coroutines** — асинхронное выполнение операций.
- **StateFlow** — управление состоянием интерфейса.
- **Navigation Compose** — навигация между экранами.
- **Lottie** — анимация загрузки.

## Архитектура

Приложение построено с использованием **Clean Architecture и MVVM**.

Проект разделён на следующие слои:

- `data` — реализация репозиториев и работа с API.
- `domain` — модели, интерфейсы репозиториев и UseCase.
- `presentation` — UI, ViewModel, состояния и навигация.
- `di` — настройка зависимостей Koin.

## Используемые паттерны и принципы

- MVVM (Model-View-ViewModel).
- Repository Pattern.
- Use Case.
- Dependency Injection.
- Unidirectional Data Flow (UDF).
- Принципы SOLID, в частности Dependency Inversion и Single Responsibility.
