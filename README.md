# UI-тесты STALZONE.WIKI и Wikipedia

Проект содержит 14 автоматизированных сценариев на Java и TestNG. Девять проверяют сайт [STALZONE.WIKI](https://stalzone.wiki/) в Chrome, еще пять - приложение Wikipedia на Android.

## Запуск

Команды выполняются из каталога с `pom.xml`. Требуются JDK 17 или новее, Maven 3.9 и доступ в интернет. Maven загружает зависимости из Maven Central при первой сборке.

| Набор | Команда | Что подготовить |
|---|---|---|
| Веб (9) | `mvn "-Dgroups=web" test` | Google Chrome |
| Android (5) | `mvn "-Dgroups=mobile" test` | Эмулятор, Wikipedia и запущенный Appium Server |
| Все (14) | `mvn test` | Оба окружения |

Maven компилирует оба набора вместе. Параметр `-Dgroups` выбирает группу TestNG для запуска. Для группы `web` запускать эмулятор и Appium не нужно. В обоих наборах классы страниц и локаторы находятся в пакете `pages`, сценарии и настройка драйвера - в `tests` внутри соответствующего пакета `web` или `mobile`.

## Веб-окружение

Проверено в Chrome 159 с Selenium 4.27.0 и TestNG 7.10.2. При первом запуске Selenium Manager может потребоваться доступ к серверам загрузки ChromeDriver. Каждый тест открывает отдельную сессию Chrome и закрывает ее даже при ошибке.

По умолчанию браузер работает без окна. Параметр `-Dheadless=false` показывает окно, а `-DbaseUrl=https://stalzone.wiki` задает адрес сайта. Сценарии рассчитаны на русскоязычный интерфейс и конкретные статьи и предметы каталога.

## Каталог WEB-01..04

Запуск с видимым окном Chrome

    mvn "-Dtest=ItemsTest" "-Dheadless=false" test

Запуск без окна

    mvn "-Dtest=ItemsTest" test

- WEB-01 переходит с главной страницы в раздел «Предметы» и проверяет заголовок «СПИСОК ПРЕДМЕТОВ» и путь `/items`.
- WEB-02 открывает категорию «Артефакты» из каталога и проверяет путь и наличие видимых карточек.
- WEB-03 открывает «Морозец» и проверяет заголовок и адрес карточки.
- WEB-04 выбирает класс «Термические» и проверяет состав видимой выдачи.

## Руководства WEB-05..08

Запуск с видимым окном Chrome

    mvn "-Dtest=GuidesTest" "-Dheadless=false" test

Запуск без окна

    mvn "-Dtest=GuidesTest" test

- WEB-05 проверяет переход с главной в раздел руководств.
- WEB-06 открывает статью «Морок и морока» и проверяет заголовок и адрес.
- WEB-07 выбирает «Сначала старые» и проверяет порядок дат публикации.
- WEB-08 проверяет номер второй страницы и отсутствие повторов с первой.

## Поиск через шапку сайта WEB-09

Запуск с видимым окном Chrome

    mvn "-Dtest=SearchTest" "-Dheadless=false" test

Запуск без окна

    mvn "-Dtest=SearchTest" test

- WEB-09 нажимает лупу, вводит «призма», проверяет название и категорию результата, затем открывает карточку и сверяет заголовок и адрес.

## Полный запуск веб-тестов

Запуск с видимым окном Chrome

    mvn "-Dgroups=web" "-Dheadless=false" clean test

Запуск без окна

    mvn "-Dgroups=web" clean test

## Wikipedia для Android

Мобильные тесты используют Appium Java Client 9.4.0 и TestNG 7.10.2.

Окружение для проверки интерфейса - JDK 25, Node.js 24.24.0, npm 11.21.3,
Appium 4.1.0, UiAutomator2 10.8.8, эмулятор Android 17 (API 37), английский язык.
В Android Studio откройте SDK Manager и установите Android SDK Platform 37, Build-Tools, Platform-Tools, Command-line Tools и Android Emulator. В Device Manager создайте виртуальное устройство Medium Phone с образом Android 17 (API 37). Подойдет уже созданное мастером устройство.

Укажите в `JAVA_HOME` каталог JDK, а в `ANDROID_HOME` - каталог Android SDK. Добавьте в `PATH` подкаталоги SDK `platform-tools`, `emulator` и `cmdline-tools/latest/bin`. Проверьте настройки в новом терминале.

    java -version
    mvn -v
    adb version
    emulator -list-avds
    node -v
    npm -v

Установите инструменты один раз в терминале с Node.js 24.

    npm install -g appium@4.1.0
    appium driver install uiautomator2@10.8.8
    appium driver doctor uiautomator2

Запустите эмулятор в Device Manager или в отдельном терминале. Замените имя устройства на значение из `emulator -list-avds`.

    emulator -avd Medium_Phone_API_37.0

В другом терминале проверьте подключение и загрузку устройства.

    adb devices
    adb -s emulator-5554 shell getprop sys.boot_completed

Дождитесь значения `1`. Если идентификатор отличается от `emulator-5554`, замените его в командах ADB и передайте Maven через `-Dudid`.

Скачайте [Wikipedia 50626](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50626-r-2026-12-16.apk)
и выполните следующую команду из каталога с APK.

    adb -s emulator-5554 install -r wikipedia-50626-r-2026-12-16.apk

При первом открытии пройдите приветственные экраны, оставьте English и выберите Skip
на экране персонализации. Откройте Search, закройте предложение виджета и вернитесь
на Home. Тесты сохраняют данные приложения и историю поиска.

Запустите сервер Appium в отдельном терминале и оставьте его работающим.

    appium --address 127.0.0.1 --port 4723

В другом терминале из корня проекта запустите один сценарий или весь набор.

    mvn "-Dtest=WikipediaTest#opensSearch" test
    mvn "-Dgroups=mobile" test

Для другого устройства или сервера добавьте параметры `-Dudid=emulator-5556`
и `-DappiumUrl=http://127.0.0.1:4723` с нужными значениями.

- MOB-01 проверяет доступность строки поиска.
- MOB-02 находит Hydrogen среди результатов.
- MOB-03 сверяет название статьи и описание с атомным номером 1.
- MOB-04 очищает запрос и проверяет возврат к истории поиска.
- MOB-05 открывает раздел History через содержание статьи.

## Пример отчета

[HTML-отчет TestNG по всем 14 сценариям](reports/emailable-report.html)
