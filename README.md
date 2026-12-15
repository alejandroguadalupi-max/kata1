# Kata 1 · Person

Kata 1 de Ingeniería de Software 2 (ULPGC). El objetivo es ganar soltura con IntelliJ
(atajos, ejecución, depurador y refactorización) y con el flujo de Git y GitHub,
repitiendo el mismo microproyecto varias veces.

## Estructura

    src/main/java/software/ulpgc/katas/
        Person.java      clase de dominio: nombre, fecha de nacimiento y edad
        Main.java        punto de entrada: crea una persona y muestra sus datos
    src/test/java/software/ulpgc/katas/
        PersonTest.java  7 tests JUnit 5
    pom.xml              proyecto Maven (Java 21, JUnit 5)

Paquete base: `software.ulpgc.katas` (convención `software.ulpgc` + nombre del proyecto).

## Diseño

- `Person` es un **record** con `name` y `birthday`: sus atributos son privados y finales,
  y Java genera el constructor y los métodos de consulta `name()` y `birthday()`.
  Su constructor compacto rechaza valores nulos con `Objects.requireNonNull`.
- `age()` es el valor derivado. Se calcula con
  `Period.between(birthday, LocalDate.now()).getYears()`.
  La versión inicial dividía los días entre 365, y eso suma un año de más el día antes
  del cumpleaños, porque los años bisiestos añaden días.
- `Main` solo orquesta: crea una persona y muestra sus datos, sin lógica de negocio.

## Requisitos y JDK

- JDK 21 (Temurin 21)
- Maven 3.x (JUnit 5 se descarga como dependencia de test)

**Nota sobre el JDK:** el proyecto base venía configurado para Java 26, que no estaba
instalado. Se cambió `maven.compiler.source/target` a 21 en el `pom.xml` y el SDK del
proyecto en IntelliJ (File → Project Structure → SDK 21).

## Compilar, probar y ejecutar

Desde IntelliJ: abrir `Main` y pulsar `Shift+F10`, o usar la configuración de ejecución
«Main». Los tests se lanzan desde `PersonTest` con `Ctrl+Shift+F10`.

Desde la terminal:

    mvn test
    java -cp target/classes software.ulpgc.katas.Main

## Clonar y comprobar fuera de la carpeta original

    git clone https://github.com/alejandroguadalupi-max/kata1.git kata1-clone
    cd kata1-clone
    mvn test
    java -cp target/classes software.ulpgc.katas.Main

## Flujo Git

- `master`: rama principal, con la versión final evaluable.
- `develop`: rama de trabajo. Todos los commits se hacen aquí.
- Cada repetición hace tres commits en `develop` (creación, implementación y
  limpieza/documentación), se integra en `master` con `git merge --no-ff develop`
  y se suben las dos ramas con `git push origin master develop`.

Para ver el historial: `git log --oneline --graph --all`.

## Atajos de IntelliJ usados

| Atajo | Para qué |
|---|---|
| `Alt+Insert` | Crear clases (Java Class / Record) |
| `psvm` + `Tab`, `sout` + `Tab` | Plantillas del método `main` y de `System.out.println` |
| `Ctrl+Espacio` | Autocompletar |
| `Alt+Enter` | Importar clases y arreglos rápidos |
| `Ctrl+N` / `Ctrl+E` / `Ctrl+B` | Buscar clase / ficheros recientes / ir a la declaración |
| `Shift+F10` / `Ctrl+Shift+F10` | Ejecutar / ejecutar los tests |
| `Ctrl+F8` / `Shift+F9` / `F9` / `Alt+F8` | Breakpoint / depurar / continuar / evaluar expresión |
| `Shift+F6` | Renombrar (refactorización) |
| `Ctrl+Alt+L` / `Ctrl+Alt+O` | Formatear / ordenar imports |
| `Ctrl+K` / `Alt+F12` | Commit / terminal |

## Verificación

- 7 tests JUnit en `PersonTest`: casos normales, cumpleaños hoy, día anterior al
  cumpleaños, bebé nacido hoy, años bisiestos y rechazo de valores nulos.
  Antes de la Rep 1, con el cálculo antiguo (días / 365), fallaban 4 de ellos.
- Ejecución de `Main` desde IntelliJ y desde la configuración de ejecución generada.
- Depuración con breakpoints en el constructor y en `age()`, y evaluación de expresiones
  con `Alt+F8`.
- Refactorización con `Shift+F6` (variable en la Rep 2 y método `age` en el vídeo).
- Clonado del repositorio en otra carpeta, `mvn test` y ejecución de `Main`.

## Repeticiones de la kata

Cada repetición reconstruye Person y Main desde cero en develop,
con tres commits (creación, implementación y limpieza/documentación)
marcados con el prefijo "Rep N:", y termina con merge en master y push.

| Repetición | Fecha | Tiempo | Variación |
|---|---|---|---|
| Rep 1 | 14/12/2026 | 15 min | Ninguna |
| Rep 2 | 14/12/2026 | 15 min | Variable renombrada con Shift+F6 |
| Rep 3 | 14/12/2026 | 10 min | Navegación solo con teclado |

Conclusión: en la última repetición tardé 10 minutos frente a los 15 de la primera, sobre todo gracias a las plantillas (psvm, sout) y a moverme entre clases con Ctrl+N y Ctrl+E sin usar el ratón.

## Vídeo

**PENDIENTE — pega aquí el enlace**
