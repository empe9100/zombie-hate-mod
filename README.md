# Zombie Hate (Minecraft 1.21.1, Fabric)

Spawn a zombie (spawn egg, /summon, spawner, natural) -> it dies instantly and
a waxed oak sign saying "We dont like / zombies" is left where it stood.
Only plain zombies are affected (not husks, drowned, zombie villagers, piglins).

## Build the .jar
Requires JDK 21 (the Gradle wrapper is included):

    ./gradlew build   (Windows: gradlew.bat build)

Jar appears at build/libs/zombie-hate-1.0.0.jar (ignore the -sources jar).
Put it in .minecraft/mods with Fabric Loader 0.16+ for 1.21.1.
(Fabric API is NOT required.)

No local setup? Push this folder to a GitHub repo; the included Action builds the
jar - download it from the run's "Artifacts" section.
