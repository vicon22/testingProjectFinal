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

## 🚀 Пошаговая установка и настройка

### Шаг 1: Проверка установленного ПО

#### 1.1. Проверка Java

Откройте терминал (Command Prompt на Windows, Terminal на Mac/Linux) и выполните:

```bash
java -version
```

**Ожидаемый результат:**
```
openjdk version "11.0.x" или выше
```

**Если Java не установлена:**
- **Windows**: Скачайте и установите JDK с [Oracle](https://www.oracle.com/java/technologies/downloads/) или [Adoptium](https://adoptium.net/)
- **Mac**: `brew install openjdk@11` (через Homebrew) или скачайте с сайта
- **Linux**: `sudo apt-get install openjdk-11-jdk` (Ubuntu/Debian) или `sudo yum install java-11-openjdk-devel` (CentOS/RHEL)

#### 1.2. Проверка Maven

```bash
mvn -version
```

**Ожидаемый результат:**
```
Apache Maven 3.6.0 или выше
```

**Если Maven не установлена:**

**Windows:**
1. Скачайте Maven с [официального сайта](https://maven.apache.org/download.cgi)
2. Распакуйте архив
3. Добавьте путь к `bin` в переменную окружения `PATH`
4. Создайте переменную `JAVA_HOME`, указывающую на папку JDK

**Mac:**
```bash
brew install maven
```

**Linux:**
```bash
sudo apt-get install maven  # Ubuntu/Debian
sudo yum install maven      # CentOS/RHEL
```

#### 1.3. Проверка Git

```bash
git --version
```

**Если Git не установлена:** Скачайте с [официального сайта](https://git-scm.com/downloads)

---

### Шаг 2: Клонирование и подготовка проекта

#### 2.1. Клонирование репозитория

```bash
git clone <repository-url>
cd testingFinal
```

#### 2.2. Установка Maven зависимостей

Выполните команду для загрузки всех зависимостей из `pom.xml`:

```bash
mvn clean install
```

**Что происходит:**
- Maven скачивает все зависимости (Selenium, TestNG, Appium и др.)
- Компилирует исходный код проекта
- Устанавливает проект в локальный репозиторий Maven

**Ожидаемый результат:**
```
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

**Время выполнения:** 2-5 минут (при первом запуске, зависит от скорости интернета)

---

### Шаг 3: Настройка конфигурации

#### 3.1. Редактирование config.properties

Откройте файл `src/test/resources/config.properties` в текстовом редакторе:

```properties
habr.url=https://habr.com
browser=chrome
appium.server.url=http://localhost:4723
appium.app.package=org.wikipedia
appium.app.activity=.main.MainActivity
```

**Параметры:**
- `habr.url` - URL сайта Habr (по умолчанию: https://habr.com)
- `browser` - браузер для веб-тестов (`chrome` или `firefox`)
- `appium.server.url` - URL Appium сервера (по умолчанию: http://localhost:4723)
- `appium.app.package` - Package name приложения Wikipedia
- `appium.app.activity` - Главная Activity приложения

**Примечание:** Для базового запуска веб-тестов изменения не требуются.

---

## 🌐 Пошаговый запуск веб-тестов

### Предварительные требования для веб-тестов

✅ Java 11+ установлена  
✅ Maven 3.6+ установлена  
✅ Зависимости проекта установлены (`mvn clean install` выполнен)  
✅ Google Chrome или Firefox установлен  
✅ Интернет-соединение активно  

### Шаг 1: Проверка готовности

#### 1.1. Проверка установки зависимостей

```bash
cd testingFinal
mvn dependency:tree | head -20
```

Должны быть видны зависимости: selenium-java, testng, webdrivermanager

#### 1.2. Проверка доступности сайта

Откройте браузер и перейдите на https://habr.com - сайт должен открываться.

### Шаг 2: Запуск всех веб-тестов

#### Вариант A: Через TestNG конфигурацию (рекомендуется)

```bash
mvn test -Dsurefire.suiteXmlFile=testng-web.xml
```

**Что происходит:**
1. Maven компилирует тестовые классы
2. WebDriverManager автоматически скачивает ChromeDriver (если нужно)
3. Запускается браузер Chrome
4. Выполняются все тесты из `testng-web.xml`:
   - HabrMainPageTest
   - HabrSearchTest
   - HabrArticleTest
   - HabrNavigationTest
   - HabrCommentsTest

**Ожидаемый результат:**
```
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

**Время выполнения:** 5-15 минут (зависит от скорости интернета и загрузки страниц)

#### Вариант B: Через указание тестовых классов

```bash
mvn test -Dtest=HabrMainPageTest,HabrSearchTest,HabrArticleTest,HabrNavigationTest,HabrCommentsTest
```

### Шаг 3: Запуск конкретного тестового класса

#### 3.1. Запуск теста главной страницы

```bash
mvn test -Dtest=HabrMainPageTest
```

**Что тестируется:**
- Загрузка главной страницы Habr
- Отображение статей на главной странице
- Переход в раздел "Все потоки"

#### 3.2. Запуск теста поиска

```bash
mvn test -Dtest=HabrSearchTest
```

**Что тестируется:**
- Функционал поиска
- Поиск с различными запросами
- Открытие статьи из результатов поиска

#### 3.3. Запуск теста статей

```bash
mvn test -Dtest=HabrArticleTest
```

**Что тестируется:**
- Открытие и отображение статьи
- Наличие содержимого статьи
- Информация об авторе

#### 3.4. Запуск теста навигации

```bash
mvn test -Dtest=HabrNavigationTest
```

**Что тестируется:**
- Навигация по разделам сайта
- Отображение статей в разделе "Все потоки"

#### 3.5. Запуск теста комментариев

```bash
mvn test -Dtest=HabrCommentsTest
```

**Что тестируется:**
- Отображение секции комментариев
- Наличие комментариев на странице статьи
- Отображение текста комментариев
- Наличие формы для добавления комментария

### Шаг 4: Запуск с указанием браузера

#### 4.1. Запуск с Chrome (по умолчанию)

```bash
mvn test -Dbrowser=chrome -Dsurefire.suiteXmlFile=testng-web.xml
```

#### 4.2. Запуск с Firefox

```bash
mvn test -Dbrowser=firefox -Dsurefire.suiteXmlFile=testng-web.xml
```

**Примечание:** Для Firefox необходимо установить geckodriver (WebDriverManager сделает это автоматически).

### Шаг 5: Просмотр результатов

После выполнения тестов результаты доступны в:

```
target/surefire-reports/
├── index.html              # HTML отчет (откройте в браузере)
├── TEST-*.xml              # XML отчеты для каждого теста
└── *.txt                   # Текстовые логи
```

**Открытие HTML отчета:**
```bash
# Mac/Linux
open target/surefire-reports/index.html

# Windows
start target/surefire-reports/index.html

# Linux (если open не работает)
xdg-open target/surefire-reports/index.html
```

---

## 📱 Пошаговый запуск мобильных тестов

### Предварительные требования для мобильных тестов

✅ Все требования для веб-тестов выполнены  
✅ Android Studio установлена  
✅ Android SDK установлен  
✅ Appium Server установлен и запущен  
✅ Android Emulator запущен ИЛИ физическое устройство подключено  
✅ Wikipedia приложение установлено на устройстве/эмуляторе  
✅ ADB работает и видит устройство  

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
```
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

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

### Шаг 6: Просмотр результатов мобильных тестов

Результаты доступны в той же директории:
```bash
open target/surefire-reports/index.html
```

---

## 🎯 Запуск всех тестов (веб + мобильные)

### Полный запуск всех тестов

```bash
mvn test -Dsurefire.suiteXmlFile=testng-all.xml
```

**Время выполнения:** 15-35 минут (зависит от скорости интернета и производительности устройства)

---

## 💻 Запуск через IDE

### IntelliJ IDEA

#### Шаг 1: Импорт проекта

1. Откройте IntelliJ IDEA
2. **File → Open** → выберите папку `testingFinal`
3. Дождитесь индексации проекта и загрузки зависимостей Maven

#### Шаг 2: Запуск веб-тестов

**Вариант A: Через TestNG конфигурацию**
1. Найдите файл `testng-web.xml` в корне проекта
2. Правый клик → **Run 'testng-web.xml'**

**Вариант B: Через тестовый класс**
1. Откройте любой тестовый класс (например, `HabrMainPageTest.java`)
2. Правый клик на имени класса → **Run 'HabrMainPageTest'**

#### Шаг 3: Запуск мобильных тестов

1. Убедитесь, что Appium Server запущен
2. Убедитесь, что эмулятор запущен
3. Найдите файл `testng-mobile.xml`
4. Правый клик → **Run 'testng-mobile.xml'**

### Eclipse

#### Шаг 1: Установка TestNG плагина

1. **Help → Eclipse Marketplace**
2. Найдите "TestNG" и установите

#### Шаг 2: Импорт проекта

1. **File → Import → Maven → Existing Maven Projects**
2. Выберите папку `testingFinal`
3. Нажмите **Finish**

#### Шаг 3: Запуск тестов

1. Откройте `testng-web.xml` или `testng-mobile.xml`
2. Правый клик → **Run As → TestNG Suite**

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

#### 5. HabrCommentsTest (4 теста)
- **testCommentsSectionIsDisplayed**: Проверка отображения секции комментариев на странице статьи
- **testCommentsArePresent**: Проверка наличия комментариев на странице статьи
- **testFirstCommentTextIsDisplayed**: Проверка отображения текста первого комментария
- **testCommentFormIsAvailable**: Проверка наличия формы для добавления комментария

**Всего веб-тестов: 15 тестовых методов**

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

**Общее количество тестов: 25 тестовых методов в 9 тестовых классах**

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

## 📈 Отчеты о тестировании

После запуска тестов отчеты сохраняются в директории `target/surefire-reports/`:

- **index.html** - HTML отчет (откройте в браузере для просмотра)
- **TEST-*.xml** - XML отчеты для каждого тестового класса
- ***.txt** - Текстовые логи выполнения

### Просмотр HTML отчета

```bash
# Mac
open target/surefire-reports/index.html

# Windows
start target/surefire-reports/index.html

# Linux
xdg-open target/surefire-reports/index.html
```

---

## ❗ Решение проблем

### Проблемы с веб-тестами

#### 1. WebDriver не найден

**Симптомы:**
```
Exception: The driver executable does not exist
```

**Решение:**
- WebDriverManager должен автоматически скачать драйверы
- Проверьте интернет-соединение
- Выполните: `mvn clean install` для переустановки зависимостей

#### 2. Элементы не найдены

**Симптомы:**
```
NoSuchElementException
```

**Решение:**
- Проверьте, что сайт habr.com доступен
- Возможно, изменилась структура сайта - обновите локаторы в Page Objects
- Увеличьте время ожидания в WebDriverWait

#### 3. Таймауты при загрузке страниц

**Симптомы:**
```
TimeoutException
```

**Решение:**
- Проверьте скорость интернет-соединения
- Увеличьте таймауты в коде (WebDriverWait)
- Проверьте, не блокирует ли файрвол или прокси доступ к сайту

### Проблемы с мобильными тестами

#### 1. Appium Server не запущен

**Симптомы:**
```
Could not connect to Appium server
```

**Решение:**
- Убедитесь, что Appium Server запущен: `appium`
- Проверьте порт: `curl http://localhost:4723/wd/hub/status`
- Проверьте URL в `config.properties`

#### 2. Устройство не найдено

**Симптомы:**
```
No devices found
```

**Решение:**
- Запустите эмулятор или подключите физическое устройство
- Проверьте подключение: `adb devices`
- Убедитесь, что USB отладка включена на физическом устройстве

#### 3. Приложение не найдено

**Симптомы:**
```
App not found
```

**Решение:**
- Установите Wikipedia: `adb install wikipedia.apk`
- Проверьте package name: `adb shell pm list packages | grep wikipedia`
- Убедитесь, что package name в `config.properties` правильный: `org.wikipedia`

#### 4. Локаторы не работают

**Симптомы:**
```
Element not found
```

**Решение:**
- Используйте Appium Inspector для определения корректных локаторов
- Проверьте версию приложения Wikipedia
- Убедитесь, что приложение полностью загрузилось перед поиском элементов

#### 5. Эмулятор медленно работает

**Решение:**
- Увеличьте RAM для эмулятора в AVD Manager
- Используйте x86/x86_64 системные образы вместо ARM
- Закройте другие приложения для освобождения ресурсов

---

## 📝 Дополнительные команды

### Очистка проекта

```bash
mvn clean
```

### Компиляция без запуска тестов

```bash
mvn compile test-compile
```

### Просмотр зависимостей

```bash
mvn dependency:tree
```

### Запуск с подробным выводом

```bash
mvn test -X -Dsurefire.suiteXmlFile=testng-web.xml
```

---

## 📄 Лицензия

Этот проект создан в образовательных целях.

---

## 📧 Контакты

При возникновении вопросов или проблем, пожалуйста, создайте issue в репозитории.

---

## ✅ Чек-лист для запуска тестов

### Для веб-тестов:
- [ ] Java 11+ установлена и работает
- [ ] Maven 3.6+ установлена и работает
- [ ] Проект склонирован
- [ ] Зависимости установлены (`mvn clean install`)
- [ ] Chrome или Firefox установлен
- [ ] Интернет-соединение активно
- [ ] Сайт habr.com доступен

### Для мобильных тестов:
- [ ] Все пункты для веб-тестов выполнены
- [ ] Android Studio установлена
- [ ] Android SDK установлен и настроен
- [ ] Android Emulator создан и запущен ИЛИ устройство подключено
- [ ] Appium Server установлен и запущен
- [ ] Wikipedia приложение установлено
- [ ] `adb devices` показывает устройство
- [ ] Appium отвечает на http://localhost:4723/wd/hub/status

---

**Удачного тестирования! 🚀**
