# Проект автоматизированного тестирования

Проект содержит автоматизированные тесты для веб-сайта habr.com и Android-приложения Wikipedia с использованием Selenium WebDriver, TestNG и Appium.

## Обзор проекта

- **Веб-тесты**: 5 тестовых классов для habr.com (главная страница, поиск, статьи, навигация, комментарии)
- **Мобильные тесты**: 4 тестовых класса для Wikipedia Android (главный экран, поиск, статьи, история)
- **Всего тестов**: 9 тестовых классов, покрывающих основные функциональности приложений

## Структура проекта

```
testingFinal/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automation/
│       │           ├── pages/
│       │           │   ├── web/          # Page Objects для веб-тестов
│       │           │   └── mobile/       # Page Objects для мобильных тестов
│       │           ├── tests/
│       │           │   ├── web/          # Веб-тесты для habr.com
│       │           │   └── mobile/       # Мобильные тесты для Wikipedia
│       │           └── utils/            # Утилиты (WebDriverManager, Config)
│       └── resources/
│           └── config.properties         # Конфигурационный файл
├── pom.xml                               # Maven конфигурация
├── testng-web.xml                        # TestNG конфигурация для веб-тестов
├── testng-mobile.xml                     # TestNG конфигурация для мобильных тестов
├── testng-all.xml                        # TestNG конфигурация для всех тестов
└── README.md
```

# Пошаговый запуск

## Запуск веб-тестов

### Шаг 1: Предварительные требования для веб-тестов

- Java 11+ установлена  
- Maven 3.6+ установлена  
- Зависимости проекта установлены (`mvn clean install` выполнен)  
- Google Chrome или Firefox установлен  
- Интернет-соединение активно  

### Шаг 2: Редактирование config.properties

Откройте файл `src/test/resources/config.properties` в текстовом редакторе:

**Параметры:**
- `habr.url` - URL сайта Habr (по умолчанию: https://habr.com)
- `browser` - браузер для веб-тестов (`chrome` или `firefox`)
- `appium.server.url` - URL Appium сервера (по умолчанию: http://localhost:4723)
- `appium.app.package` - Package name приложения Wikipedia
- `appium.app.activity` - Главная Activity приложения

**Примечание:** Для базового запуска веб-тестов изменения не требуются.

---

### Шаг 3: Запуск всех веб-тестов

#### Через TestNG конфигурацию

```bash
mvn test -Dsurefire.suiteXmlFile=testng-web.xml
```

**Ожидаемый результат:**

![web-tests.png](images/web-tests.png)

**Что происходит:**
1. Maven компилирует тестовые классы
2. WebDriverManager автоматически скачивает ChromeDriver (если нужно)
3. Запускается браузер Chrome
4. Выполняются все тесты из `testng-web.xml`:
   - HabrMainPageTest
   - HabrSearchTest
   - HabrArticleTest
   - HabrNavigationTest

**Время выполнения:** 5-15 минут (зависит от скорости интернета и загрузки страниц)

### Шаг 4: Запуск конкретного тестового класса

#### 3.1. Запуск теста главной страницы

```bash
3.1. Запуск теста главной страницы
mvn test -Dtest=HabrMainPageTest

3.2. Запуск теста поиска
mvn test -Dtest=HabrSearchTest

3.3. Запуск теста статей
mvn test -Dtest=HabrArticleTest

3.4. Запуск теста навигации
mvn test -Dtest=HabrNavigationTest
```
---

## 📱 Запуск мобильных тестов

### Шаг 1: Установка Android Studio и Android SDK

#### 1.1. Скачивание и установка Android Studio

1. Скачайте Android Studio с [официального сайта](https://developer.android.com/studio)
2. Установите Android Studio (следуйте инструкциям установщика)
3. При первом запуске выберите "Standard" установку

#### 1.2. Установка Android SDK через Android Studio

1. Откройте Android Studio
2. Перейдите: **Tools → SDK Manager**
3. Установите:
   - Android SDK Platform (последняя версия)
   - Android SDK Build-Tools
   - Android Emulator
   - Google Play services

#### 1.3. Настройка переменных окружения

**Windows:**
```bash
# Добавьте в переменные окружения:
ANDROID_HOME = C:\Users\YourUsername\AppData\Local\Android\Sdk
PATH = %ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools
```

**Mac/Linux:**
Добавьте в `~/.bashrc` или `~/.zshrc`:
```bash
export ANDROID_HOME=$HOME/Library/Android/sdk  # Mac
# или
export ANDROID_HOME=$HOME/Android/Sdk          # Linux

export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/tools
```

Перезагрузите терминал или выполните:
```bash
source ~/.bashrc  # или source ~/.zshrc
```

#### 1.4. Проверка установки Android SDK

```bash
adb version
```

**Ожидаемый результат:**
```
Android Debug Bridge version 1.0.x
```

### Шаг 2: Настройка Android Emulator

#### 2.1. Создание виртуального устройства (AVD)

1. Откройте Android Studio
2. Перейдите: **Tools → Device Manager**
3. Нажмите **Create Device**
4. Выберите устройство (например, Pixel 5)
5. Выберите системный образ (рекомендуется API 30 или выше)
6. Нажмите **Finish**

#### 2.2. Запуск эмулятора

**Вариант A: Через Android Studio**
- В Device Manager нажмите ▶️ (Play) рядом с созданным устройством

**Вариант B: Через командную строку**
```bash
emulator -avd <AVD_NAME>
```

**Вариант C: Список доступных AVD**
```bash
emulator -list-avds
```

#### 2.3. Проверка подключения эмулятора

```bash
adb devices
```

**Ожидаемый результат:**
```
List of devices attached
emulator-5554    device
```

Если устройство не видно, убедитесь, что эмулятор полностью загрузился.

### Шаг 3: Установка Appium Server

#### 3.1. Установка Node.js и npm

**Проверка установки:**
```bash
node --version
npm --version
```

**Если не установлены:**

**Windows/Mac:**
- Скачайте с [nodejs.org](https://nodejs.org/)

**Mac (через Homebrew):**
```bash
brew install node
```

**Linux:**
```bash
sudo apt-get install nodejs npm  # Ubuntu/Debian
```

#### 3.2. Установка Appium Server

**Вариант A: Через npm (рекомендуется)**

```bash
npm install -g appium
```

**Проверка установки:**
```bash
appium --version
```

**Вариант B: Appium Desktop (GUI версия)**

1. Скачайте Appium Desktop с [GitHub Releases](https://github.com/appium/appium-desktop/releases)
2. Установите и запустите Appium Desktop
3. Нажмите **Start Server**

#### 3.3. Запуск Appium Server

**Через командную строку:**
```bash
appium
```

**Ожидаемый результат:**
```
[Appium] Welcome to Appium v2.x.x
[Appium] Appium REST http interface listener started on 0.0.0.0:4723
```

**Через Appium Desktop:**
- Нажмите кнопку **Start Server** в интерфейсе

**Важно:** Оставьте Appium Server запущенным во время выполнения тестов!

### Шаг 4: Установка Wikipedia приложения

#### 4.1. Скачивание APK

1. Скачайте Wikipedia APK с [APKMirror](https://www.apkmirror.com/apk/wikipedia/) или [F-Droid](https://f-droid.org/packages/org.wikipedia/)
2. Сохраните файл (например, `wikipedia.apk`)

#### 4.2. Установка на эмулятор/устройство

**Убедитесь, что эмулятор запущен или устройство подключено:**
```bash
adb devices
```

**Установка APK:**
```bash
adb install wikipedia.apk
```

**Ожидаемый результат:**
```
Success
```

**Альтернативный способ:** Установите Wikipedia через Google Play Store на эмуляторе.

#### 4.3. Проверка установки

```bash
adb shell pm list packages | grep wikipedia
```

**Ожидаемый результат:**
```
package:org.wikipedia
```

### Шаг 5: Запуск мобильных тестов

#### 5.1. Предварительная проверка

Убедитесь, что все сервисы запущены:

```bash
# Проверка эмулятора/устройства
adb devices

# Проверка Appium (должен быть запущен на порту 4723)
curl http://localhost:4723/wd/hub/status
```

**Ожидаемый результат для Appium:**
```json
{"value":{"ready":true,"message":"The server is ready to accept new sessions"},"sessionId":null}
```

#### 5.2. Запуск всех мобильных тестов

```bash
mvn test -Dsurefire.suiteXmlFile=testng-mobile.xml
```

**Что происходит:**
1. Maven компилирует тестовые классы
2. Appium подключается к эмулятору/устройству
3. Запускается приложение Wikipedia
4. Выполняются все тесты из `testng-mobile.xml`:
   - WikipediaMainPageTest
   - WikipediaSearchTest
   - WikipediaArticleTest
   - WikipediaSavedTest

**Ожидаемый результат:**

![mobile-tests.png](images/mobile-tests.png)


**Время выполнения:** 10-20 минут

#### 5.3. Запуск конкретного мобильного теста

```bash
# Тест главного экрана
mvn test -Dtest=WikipediaMainPageTest

# Тест поиска
mvn test -Dtest=WikipediaSearchTest

# Тест статьи
mvn test -Dtest=WikipediaArticleTest

# Тест истории
mvn test -Dtest=WikipediaSavedTest
```

## 🎯 Запуск всех тестов (веб + мобильные)

### Полный запуск всех тестов

```bash
mvn test -Dsurefire.suiteXmlFile=testng-all.xml
```

**Время выполнения:** 15-35 минут (зависит от скорости интернета и производительности устройства)

---

## 📊 Описание тестов

### Веб-тесты для habr.com

#### 1. HabrMainPageTest (3 теста)
- **testMainPageLoads**: Проверка загрузки главной страницы
- **testArticlesAreDisplayed**: Проверка отображения статей на главной странице
- **testNavigateToAllStreams**: Проверка перехода в раздел "Все потоки"

#### 2. HabrSearchTest (3 теста)
- **testSearchFunctionality**: Проверка функционала поиска
- **testSearchWithDifferentQueries**: Параметризованный тест поиска с различными запросами
- **testOpenArticleFromSearchResults**: Проверка открытия статьи из результатов поиска

#### 3. HabrArticleTest (3 теста)
- **testArticleDisplaysCorrectly**: Проверка открытия и отображения статьи
- **testArticleContentIsPresent**: Проверка наличия содержимого статьи
- **testAuthorInformationIsDisplayed**: Проверка отображения информации об авторе

#### 4. HabrNavigationTest (2 теста)
- **testNavigationToAllStreams**: Проверка навигации по разделам сайта
- **testArticlesInAllStreams**: Проверка отображения статей в разделе "Все потоки"

**Всего веб-тестов: 11 тестовых методов**

### Мобильные тесты для Wikipedia Android

#### 1. WikipediaMainPageTest (2 теста)
- **testMainScreenLoads**: Проверка загрузки главного экрана
- **testSearchContainerIsAvailable**: Проверка доступности поисковой строки

#### 2. WikipediaSearchTest (2 теста)
- **testSearchArticle**: Проверка поиска статьи по ключевому слову
- **testSearchWithDifferentQueries**: Параметризованный тест поиска с различными запросами

#### 3. WikipediaArticleTest (3 теста)
- **testOpenArticleFromSearchResults**: Проверка открытия статьи из результатов поиска
- **testArticleContentIsDisplayed**: Проверка содержимого открытой статьи
- **testArticleTitleIsCorrect**: Проверка заголовка открытой статьи

#### 4. WikipediaSavedTest (3 теста)
- **testSavedPageOpens**: Проверка открытия страницы сохраненных статей
- **testSavedItemsAreDisplayed**: Проверка отображения элементов сохраненных статей
- **testOpenArticleFromSaved**: Проверка открытия статьи из сохраненных

**Всего мобильных тестов: 10 тестовых методов**

**Общее количество тестов: 21 тестовых методов в 9 тестовых классах**

---

## 🛠 Используемые технологии

| Технология | Версия | Назначение |
|------------|--------|------------|
| **Java** | 11+ | Язык программирования |
| **Maven** | 3.6+ | Система сборки и управления зависимостями |
| **Selenium WebDriver** | 4.15.0 | Автоматизация веб-браузеров |
| **TestNG** | 7.8.0 | Фреймворк для тестирования |
| **Appium Java Client** | 9.0.0 | Автоматизация мобильных приложений |
| **WebDriverManager** | 5.6.2 | Автоматическая загрузка драйверов браузеров |
| **SLF4J** | 2.0.9 | Логирование |
| **Page Object Model** | - | Паттерн проектирования для организации кода |

---

## 🏗 Архитектура проекта

Проект использует **Page Object Model (POM)** для веб-тестов и аналогичный подход для мобильных тестов.

### Преимущества архитектуры:

- ✅ Разделение логики тестов и взаимодействия с элементами страницы
- ✅ Переиспользование кода
- ✅ Упрощение поддержки при изменении интерфейса
- ✅ Читаемость и поддерживаемость кода

### Структура Page Objects

**Веб-страницы (web/):**
- `HabrMainPage` - главная страница Habr
- `HabrSearchResultsPage` - страница результатов поиска
- `HabrArticlePage` - страница статьи
- `HabrAllStreamsPage` - страница "Все потоки"
- `HabrCommentsPage` - страница с комментариями к статье

**Мобильные страницы (mobile/):**
- `WikipediaMainPage` - главный экран приложения
- `WikipediaSearchResultsPage` - результаты поиска
- `WikipediaArticlePage` - страница статьи
- `WikipediaSavedPage` - страница сохраненных статей

---

## 📋 Полный список зависимостей проекта

### Системные требования

1. **Java Development Kit (JDK) 11 или выше**
    - Минимальная версия: JDK 11
    - Рекомендуемая версия: JDK 17 или выше
    - Скачать: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) или [OpenJDK](https://adoptium.net/)

2. **Apache Maven 3.6.0 или выше**
    - Минимальная версия: 3.6.0
    - Рекомендуемая версия: 3.9.0+
    - Скачать: [Maven Download](https://maven.apache.org/download.cgi)

3. **Git** (для клонирования репозитория)
    - Скачать: [Git Download](https://git-scm.com/downloads)

### Maven зависимости (автоматически загружаются)

Все зависимости указаны в `pom.xml` и загружаются автоматически при выполнении `mvn install`:

| Зависимость | Версия | Назначение |
|------------|--------|------------|
| **selenium-java** | 4.15.0 | Selenium WebDriver для автоматизации браузеров |
| **testng** | 7.8.0 | TestNG фреймворк для тестирования |
| **appium-java-client** | 9.0.0 | Appium клиент для автоматизации мобильных приложений |
| **webdrivermanager** | 5.6.2 | Автоматическая загрузка драйверов браузеров |
| **slf4j-api** | 2.0.9 | API для логирования |
| **slf4j-simple** | 2.0.9 | Простая реализация логирования |
| **maven-compiler-plugin** | 3.11.0 | Компилятор Java для Maven |
| **maven-surefire-plugin** | 3.2.2 | Плагин для запуска тестов |

### Дополнительные требования для веб-тестов

- **Google Chrome** (рекомендуется) или **Mozilla Firefox**
- **Интернет-соединение** (для доступа к habr.com и загрузки драйверов)

### Дополнительные требования для мобильных тестов

- **Android SDK** (входит в Android Studio)
- **Android Studio** (рекомендуется) или командная строка Android SDK
- **Appium Server** 2.0+ или Appium Desktop
- **Node.js** и **npm** (для установки Appium через npm)
- **Android Emulator** или физическое Android устройство
- **Wikipedia Android приложение** (APK или установленное приложение)
- **ADB (Android Debug Bridge)** - входит в Android SDK

---