# Kata 1 · Person

Kata 1 de Ingeniería de Software 2 (ULPGC). El objetivo es ganar soltura con IntelliJ
(atajos, ejecución, depurador y refactorización) y con el flujo de Git y GitHub.

## Diseño

- `Person` es un **record** con `name` y `birthday`. Su constructor compacto rechaza
  valores nulos con `Objects.requireNonNull`.
- `age()` calcula la edad con `Period.between(birthday, LocalDate.now()).getYears()`.
  La versión inicial dividía los días entre 365, y eso suma un año de más el día antes
  del cumpleaños, porque los años bisiestos añaden días.
- `Main` solo orquesta: crea una persona y muestra sus datos.

## Requisitos

- JDK 21
- Maven 3.x (JUnit 5 se descarga como dependencia de test)

## Compilar, probar y ejecutar

    mvn test
    java -cp target/classes software.ulpgc.katas.Main

## Verificación

- 7 tests JUnit en `PersonTest`: casos normales, cumpleaños hoy, día anterior al
  cumpleaños, bebé nacido hoy, años bisiestos y rechazo de valores nulos.
  Los tests se escribieron con ayuda de un asistente de IA.
- Depuración con breakpoints en el constructor y en `age()`.
- Refactorización con Shift+F6.
- Clonado del repositorio en otra carpeta, compilación y ejecución.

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