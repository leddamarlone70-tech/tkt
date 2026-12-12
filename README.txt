NETHERITE COLORS - mod 100% client (Fabric, Minecraft 1.21.11, mappings Yarn)

1. https://fabricmc.net/develop/template/ -> Minecraft 1.21.11, Yarn, Fabric API.
   NE COCHE PAS "Split client and common sources" (tout est dans src/main).
2. Remplace le dossier src/ du template par celui de ce zip.
3. gradle.properties : ajoute  modmenu_version=<version pour 1.21.11>
   (cherche-la sur https://maven.terraformersmc.com/ ou la page Mod Menu sur Modrinth)
4. build.gradle :
     repositories { maven { url = "https://maven.terraformersmc.com/" } }
     dependencies {
         modCompileOnly "com.terraformersmc:modmenu:${project.modmenu_version}"
         modLocalRuntime "com.terraformersmc:modmenu:${project.modmenu_version}"
     }
5. ./gradlew build -> jar dans build/libs/ (celui sans "-sources").
6. En jeu : Mods > Netherite Colors > Configurer, ou la commande /couleurs.
