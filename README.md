# Christmas Game - MVC

Това е Java Swing игра „Дядо Коледа събира подаръци“, организирана по MVC модел.

## Къде да сложиш PNG файловете

Създай папка `assets` в главната папка на проекта и сложи в нея:

```text
background.png  - 800x600
santa.png       - 80x80
redgift.png     - 40x40
bluegift.png    - 40x40
greengift.png   - 40x40
coal.png        - 40x40
```

Кодът проверява и `src/main/resources/assets`, ако използваш стандартната Maven структура.

## Стартиране в IntelliJ

1. Замени съдържанието на съществуващия `ChristmasgameApplication.java` с файла от `src/main/java`.
2. Копирай пакетите `model`, `view` и `controller` в същия пакет `com.example.christmasgame`.
3. Копирай папката `assets` в главната папка на проекта или в `src/main/resources`.
4. Стартирай `ChristmasgameApplication.main()`.

Spring Boot не е необходим. MVC тук е архитектурен модел за разделяне на кода, а прозорецът се визуализира с Java Swing.

## Управление

- Стрелка наляво - движение наляво
- Стрелка надясно - движение надясно
- R - рестарт след край на играта
