# Лабораторна робота — WebUI для обчислювальних задач

> **Студент:** `Рубльов Ілля`  
> **Група:** `АП-21`  
> **Дисципліна:** ООП  
> **Тема:** Подієвий інтерфейс користувача для прикладних обчислень  

## Мета роботи

Ознайомитися із засобами Java для створення інтерфейсу користувача та методикою
створення додатків, що реагують на події.

У цій реалізації інтерфейс зроблено як легкий WebUI на основі **Javalin + htmx + Pico CSS**.

## Чому Javalin + htmx + Pico CSS

Для лабораторної потрібен простий інтерфейс: вибір задачі, введення даних, запуск
обчислення і виведення результату. Для цього не потрібен важкий frontend-проєкт,
окрема збірка JavaScript або велика SPA-архітектура.

- **Javalin** дає маленький HTTP-шар у Java: маршрути `GET`/`POST`, обробка форм,
  повернення HTML і запуск як звичайний `.jar`.
- **htmx** дозволяє робити подієву поведінку прямо HTML-атрибутами:
  форма задачі підвантажується через `hx-get`, а результат обчислення — через `hx-post`.
- **Pico CSS** оформлює семантичний HTML без складних класів і без власного UI-kit.
  Тому HTML лишається читабельним: `main`, `article`, `form`, `label`, `input`, `button`.

У результаті Java відповідає за маршрути й формули, htmx — за часткове оновлення
сторінки, Pico CSS — за мінімалістичний вигляд.

## Namespace

```text
gtrd.nb.lpnu
```

Головний клас:

```text
gtrd.nb.lpnu.lab9.Main
```

## Клікабельна навігація

### Запуск

- [`Main`](src/main/java/gtrd/nb/lpnu/lab9/Main.java)
- [`LaboratoryProgram`](src/main/java/gtrd/nb/lpnu/lab9/workflow/LaboratoryProgram.java)
- [`LaboratoryProgram.runServer(...)`](src/main/java/gtrd/nb/lpnu/lab9/workflow/LaboratoryProgram.java)
- [`CommandProcessor`](src/main/java/gtrd/nb/lpnu/lab9/workflow/CommandProcessor.java)

### WebUI

- [`WebServer`](src/main/java/gtrd/nb/lpnu/lab9/webui/WebServer.java)
- [`WebServer.start(...)`](src/main/java/gtrd/nb/lpnu/lab9/webui/WebServer.java)
- [`HtmlPages`](src/main/java/gtrd/nb/lpnu/lab9/webui/HtmlPages.java)
- [`HtmlPages.index(...)`](src/main/java/gtrd/nb/lpnu/lab9/webui/HtmlPages.java)
- [`HtmlPages.form(...)`](src/main/java/gtrd/nb/lpnu/lab9/webui/HtmlPages.java)
- [`HtmlPages.result(...)`](src/main/java/gtrd/nb/lpnu/lab9/webui/HtmlPages.java)

### Предметна логіка

- [`FormulaKey`](src/main/java/gtrd/nb/lpnu/lab9/physics/FormulaKey.java)
- [`FormulaParameter`](src/main/java/gtrd/nb/lpnu/lab9/physics/FormulaParameter.java)
- [`FormulaDefinition`](src/main/java/gtrd/nb/lpnu/lab9/physics/FormulaDefinition.java)
- [`FormulaCatalog`](src/main/java/gtrd/nb/lpnu/lab9/physics/FormulaCatalog.java)
- [`FormulaCatalog.calculate(...)`](src/main/java/gtrd/nb/lpnu/lab9/physics/FormulaCatalog.java)
- [`CalculationResult`](src/main/java/gtrd/nb/lpnu/lab9/physics/CalculationResult.java)

## Реалізовані задачі

WebUI підтримує 16 варіантів з методички: висота польоту, тиск рідини, потенціальна
енергія води, сила Архімеда, радіоактивний розпад, робота сили, кількість теплоти,
закон Гука, нормальне прискорення, швидкість звуку в рідині, ємність конденсатора,
теплота згоряння, потужність, кінетична енергія, дальність польоту, закон Ома.

## Запуск WebUI

```bash
mvn clean package
java -jar target/lab9-oop-webui-1.0.0.jar --port 7070
```

Відкрити:

```text
http://localhost:7070
```

## CLI-режим

```bash
java -jar target/lab9-oop-webui-1.0.0.jar calculate OHMS_LAW voltage=220 resistance=10
```

## Stdin-режим

```text
CALCULATE OHMS_LAW voltage=220 resistance=10
CALCULATE HOOKE_FORCE stiffness=120 extension=0.25
END
```

## Автоматична перевірка

```bash
chmod +x check.sh exec_and_log.sh test.sh
./check.sh
./exec_and_log.sh
```

`check.sh` збирає fat-jar, перевіряє CLI/stdin-режим, запускає WebUI і перевіряє
HTML та htmx-endpoints через `curl`.

## Структура

```text
.
├── README.md
├── pom.xml
├── test.sh
├── check.sh
├── exec_and_log.sh
└── src/main/java/gtrd/nb/lpnu/
    ├── common/io/ConsoleIo.java
    └── lab9/
        ├── Main.java
        ├── physics/
        ├── webui/
        └── workflow/
```

## Приклад результату CLI

```text
formula=OHMS_LAW
title=Закон Ома
result.value=22.000000
result.unit=A
result.text=22.000000 A
```
