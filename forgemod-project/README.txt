КАК СОБРАТЬ МОД

1. Установи JDK 21 (Adoptium Temurin 21, https://adoptium.net) и IntelliJ IDEA Community (https://www.jetbrains.com/idea/download/) — берите Community, она бесплатная.

2. Распакуй архив в любую папку (например C:\forgemod).

3. Открой IntelliJ IDEA -> Open -> выбери папку проекта.
   IDEA сама скачает Gradle, Minecraft и библиотеки (нужен интернет, первый раз ~10-15 минут).
   Если спросит про Gradle - выбирай предложенное по умолчанию.

4. Если какой-то код красный - наведи на него и нажми Alt+Enter, IDEA сама добавит импорт.
   (Импорты в файлах уже прописаны, но если что-то подсветится - это чинится одной комбинацией.)

5. Собери мод: справа открой панель Gradle -> forgemod -> Tasks -> build -> build (двойной клик).
   Или в терминале IDEA:  gradlew build   (Windows)  /  ./gradlew build  (Linux, Mac)

6. Готовый мод появится здесь:
   build/libs/forgemod-1.0.0.jar

7. В игре: установи Fabric Loader для Minecraft 1.21.1 (https://fabricmc.net/use/)
   и положи в моды fabric-api (скачать с Modrinth/CurseForge) и этот jar.
   Папка модов: .minecraft/mods

ВАЖНО: мод называется ForgeMod, но написан под FABRIC (Fabric API) - не пытайся ставить его на Forge.
