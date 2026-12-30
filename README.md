# kata1: familiarización con IntelliJ IDEA y flujo Git/GitHub

Kata 1 de Ingeniería de Software 2 (ULPGC). Es un microproyecto Java pensado para ganar soltura con IntelliJ IDEA (crear, ejecutar, depurar, navegar y refactorizar) y con el flujo básico de Git y GitHub (ramas `main` y `develop`, commits pequeños, merge, push y clone).

El programa crea un objeto `Student` con un nombre y una fecha de nacimiento, calcula su edad en años y la muestra por consola.

**Vídeo explicativo (máximo 7 minutos):** [PENDIENTE: pegar aquí el enlace]

## Requisitos y dependencias

- **JDK 26** (`openjdk-26`). Se necesita Java 25 o superior, porque `Main` usa `static void main()` sin `String[] args`, una forma que solo acepta el lanzador desde Java 25.
- **Maven**, gestionado por IntelliJ IDEA. El `pom.xml` fija `maven.compiler.source` y `maven.compiler.target` en 26.
- **Sin dependencias externas.** Solo se usa la biblioteca estándar de Java (`java.time.LocalDate`).
- **Nota sobre el JDK:** en mi equipo el JDK por defecto de la terminal es Java 27 y el que usa IntelliJ en el proyecto es `openjdk-26`. La entrega se ha compilado y ejecutado con el 26 desde IntelliJ.

## Cómo compilar y ejecutar

Es el procedimiento que he comprobado:

1. Clonar el repositorio: `git clone https://github.com/bezz75/kata1.git`
2. En IntelliJ IDEA: *File → Open* y elegir la carpeta clonada.
3. En *Project Structure* (`Ctrl+Alt+Shift+S`), comprobar que el SDK del proyecto es `openjdk-26` y esperar a que Maven termine de cargar.
4. Abrir `Main` y ejecutarlo con `Ctrl+Shift+F10` (la primera vez crea la configuración de ejecución `Main`) o con `Shift+F10` (relanza la última).

La salida es una línea con la edad en años, por ejemplo `20`.

## Estructura del código

Paquete base: `software.ulpgc.katas` (en `src/main/java/software/ulpgc/katas`).

| Clase | Responsabilidad |
|---|---|
| `Student` | `record` de dominio con los atributos `name` y `birthday` (`LocalDate`). `age()` calcula la edad a partir de la fecha de nacimiento y la fecha de hoy. `toYears(long days)` es un método privado auxiliar que convierte días en años, dividiendo entre la constante `DAYS_PER_YEAR` (365,25) |
| `Main` | Punto de entrada. Solo orquesta: crea un `Student`, llama a `age()` y muestra el resultado |

Decisiones de diseño: `Main` no contiene lógica de cálculo (cohesión y responsabilidad única); los atributos son privados porque un `record` no expone campos públicos y se lee con `name()` y `birthday()`; `age()` calcula el valor en lugar de guardarlo, para que no quede desfasado.

Otros archivos: `pom.xml`, `.gitignore` (el generado por IntelliJ más `out/`, `*.class`, `*.jar`, `*.war`, `*.log` y `bin/`) y los archivos mínimos de `.idea`. No se suben `target/`, `out/` ni binarios.

## Flujo Git y GitHub

- Ramas **`main`** (versión final evaluable) y **`develop`** (trabajo diario).
- Todo el trabajo se hace en `develop`, con commits pequeños. Al terminar cada repetición se integra en `main` con `git merge --no-ff develop`, que deja un commit de merge visible en el historial, y se hace push.
- Cada repetición queda marcada con una etiqueta: `rep-1`, `rep-2` y `rep-3`. Desde la repetición 2 los commits empiezan por `Rep 2:` y `Rep 3:`.
- Comandos principales: `git switch -c develop`, `git branch -m main`, `git merge --no-ff`, `git tag`, `git push -u origin main`, `git push -u origin develop`, `git push origin rep-N`, `git clone`, `git fetch` y `git pull`.

La rama `main` contiene la versión de la repetición 3, con la entidad `Student`. Las repeticiones 1 y 2 usan `Person` y se pueden ver en el historial y con las etiquetas `rep-1` y `rep-2`.

## Comprobar que se puede clonar y ejecutar

Se clonó el repositorio desde GitHub en una carpeta distinta de la de trabajo (`git clone`), se abrió en IntelliJ con `openjdk-26`, compiló sin errores y `Main` imprimió la edad. Con `git switch develop` se comprobó también que la rama `develop` existe en la copia clonada.

## Repeticiones realizadas

La kata se ha construido tres veces con el mismo alcance: clase de dominio, `Main`, ejecución y uso básico del depurador, siempre trabajando en `develop` e integrando en `main`.

| Repetición | Dónde | Qué se hizo y qué varió |
|---|---|---|
| 1 (`rep-1`) | Carpeta original | Aprendizaje guiado con `Person`: clase vacía, atributo, constructor y getter, conversión a `record`, atributo `birthday`, `age()` y `Main`. Al final, `ToYears` se renombró a `toYears` con la refactorización de IntelliJ (`Shift+F6`) |
| 2 (`rep-2`) | Copia clonada de GitHub | Mismo alcance con `Person`. Variaciones: datos propios en `Main` y el método se escribe ya como `toYears` |
| 3 (`rep-3`) | Carpeta original, tras `git pull` | Mismo alcance con la entidad `Student` en lugar de `Person`, y datos propios en `Main` |

Incidencia: la primera versión de la repetición 3 se hizo sin haber hecho `git pull` antes, y su `develop` local divergió del de GitHub. Se descartó y la repetición se rehízo desde cero sobre `origin/develop`. A partir de ahí, antes de empezar una repetición en una carpeta se hace `git pull`.

## Verificación

Verificación manual, repetida en cada repetición:

- `Main` se ejecuta desde IntelliJ (`Ctrl+Shift+F10`) y desde la configuración generada (`Shift+F10`) e imprime la edad. En la repetición 1, con nacimiento el 26/09/2006, imprimió `20`.
- **Depurador:** un breakpoint en la cabecera del `record` (que es donde IntelliJ detiene la ejecución al construir el objeto, porque el constructor lo genera Java) y otro en la línea de `toYears`. Con `Shift+F9` se lanza el depurador, y el panel *Variables* muestra `name` y `birthday`. Con `Alt+F8` se evaluó `days / DAYS_PER_YEAR`, que daba un número con decimales (20,2...) y `(int)` los recorta.
- **Refactorización:** `ToYears` pasó a `toYears` con `Shift+F6`, que actualizó la declaración y la llamada.
- **GitHub:** existen `main`, `develop` y las etiquetas `rep-1`, `rep-2` y `rep-3`.
- **Clonado:** el repositorio clonado en otra carpeta compila y se ejecuta.

## Limitación conocida

`age()` convierte días en años dividiendo entre 365,25, una media que no coincide con el calendario. En algunos cumpleaños devuelve un año de menos. Por ejemplo, con nacimiento el 26/09/2006, el 26/09/2027 han pasado 7670 días, 7670 / 365,25 = 20,9993 y el resultado es 20 en lugar de 21. Con esa fecha falla en 14 de los 54 cumpleaños entre 2007 y 2060. Se mantiene el cálculo de la solución de referencia. Una solución exacta sería `Period.between(birthday, LocalDate.now()).getYears()`, que cuenta años de calendario.

## Atajos de IntelliJ IDEA usados

| Atajo | Para qué |
|---|---|
| `Alt+1` | Abrir y cerrar el panel *Project* |
| `Alt+Insert` | Crear paquete o clase; generar constructor y getter |
| `Alt+Enter` | Acciones rápidas: importar clase, convertir a `record` |
| `Ctrl+Space` | Autocompletar |
| `Ctrl+Shift+N` | Ir a un archivo por su nombre |
| `Ctrl+Q` | Ver la documentación de un elemento |
| `Ctrl+B` | Ir a la declaración |
| `Shift+F6` | Renombrar con refactorización |
| `Ctrl+Shift+F10` y `Shift+F10` | Ejecutar el archivo actual y relanzar la última configuración |
| `Shift+F9` | Ejecutar en modo depuración |
| `Ctrl+F8` | Poner o quitar un breakpoint |
| `F8` y `F9` | *Step over* y *Resume* en el depurador |
| `Alt+F8` | Evaluar una expresión |
| `Ctrl+K` | Abrir la ventana de commit |
| `Alt+F12` | Abrir la terminal integrada |