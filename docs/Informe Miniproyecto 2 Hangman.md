# Miniproyecto 2: Hangman en JavaFX

**Informe del grupo (parte de yair moreno)**

Integrantes: Nombre: yair moreno, código: 2536905 · Rodrigo, código: \[código B\]

## Enlaces

- Repositorio: https://github.com/6SOSA9/hangman-javafx.git
- Commit de la versión mostrada en el video: \[enlace al commit estable\]
- Video de sustentación: \[enlace al video\]
- Anexos (UML y matriz de pruebas): \[enlace a la carpeta docs del repositorio\]

## Análisis y organización

Dividimos el trabajo en dos módulos que podían desarrollarse y probarse por separado, porque no podíamos trabajar al mismo tiempo. Antes de empezar acordamos un contrato de clases y lo publicamos en el README del repositorio. Así cada uno sabía qué firmas debía respetar el otro.

**Mi responsabilidad Yair moreno:**

- Crear el repositorio, el proyecto Maven con JavaFX, la estructura de paquetes y el contrato en el README.
- Paquete `model`: la clase `Juego` y los enums `ResultadoJugada` y `EstadoJuego`.
- Paquete `controller`: `HangmanController` y las interfaces `VistaJuego` y `Persistencia`.
- Pruebas de la lógica (`JuegoPruebas`) y del controlador (`ControllerPruebas`).
- La integración final de las dos ramas y el armado del informe.

**Orden en que abordé las tareas:**

1. Repositorio, proyecto base y contrato de clases.
2. Lógica del juego (`Juego`) con pruebas: 9 verificaciones en `[OK]`.
3. Controlador con una vista y una persistencia falsas: 14 verificaciones en `[OK]`.
4. Vista y persistencia provisionales (`AppProvisional`) para probar con teclado real mientras la parte de la Persona B no estaba lista.
5. Matriz de pruebas, registros de corrección y documentación.
6. Integración con la vista y el `RepositorioArchivos` de la Persona B, video e informe.

Cada tarea se verificó con una prueba antes de pasar a la siguiente.

## Evolución y aporte personal

**Decisión que cambió.** Había planteado que el controlador llamara directamente a las clases de mi compañero (la vista y el repositorio de archivos). Como esas clases aún no existían, el controlador no podía compilarse ni probarse. Lo ajusté introduciendo dos interfaces, `VistaJuego` y `Persistencia`, de las que ahora depende el controlador. Con ellas pude probarlo con una vista y una persistencia falsas en memoria (`ControllerPruebas`). Además, en la integración mi compañero solo necesita agregar `implements` a sus clases. Comprobé el resultado ejecutando las 14 pruebas del controlador y después `AppProvisional` con teclado real.

**Aporte propio.** `Juego`, los enums, `HangmanController`, las interfaces y las pruebas. Evidencia: \[enlace al commit "Agrega HangmanController, interfaces VistaJuego/Persistencia y pruebas"\] y \[enlace al commit "Agrega clase Juego, enums y pruebas de la logica"\].

**Cómo se integra con el equipo.** El contrato del README define las firmas compartidas. El aporte se une al de mi compañero haciendo merge de las ramas `feature/modelo-controlador` y `feature/archivos-vista` en `main`, y conectando la vista y el repositorio de archivos al controlador.

## Pruebas y correcciones

Mis escenarios de la matriz de pruebas están en el anexo `docs/matriz_pruebas.md`. Resumen (el resultado observado se anota tal como ocurrió, aunque falle):

| ID | Condiciones iniciales | Acción | Resultado esperado | Resultado observado |
| --- | --- | --- | --- | --- |
| A1 | `palabras.txt` con una sola palabra, "palabra" | Teclear "a" | Se revelan las 3 posiciones: \_ a \_ a \_ \_ a | pasa esxactamente lo esperado|
| A2 | Partida en curso, 6 intentos | Teclear una letra incorrecta por primera vez | Intentos de 6 a 5 | baja la cantidad de intentos a 5|
| A3 | Letra incorrecta ya probada | Teclear la misma letra | Mensaje de letra repetida, intentos sin cambio | no pasa nada|
| A4 | Partida en curso | Teclear "5" | Mensaje de dato inválido, intentos sin cambio | arroja mensaje "dato invalido: solo letras de la a a la z|
| A5 | Partida en curso | Revelar toda la palabra | Se muestra "Victoria" y la palabra | pasa lo esperado|
| A6 | Partida en curso | Cometer 6 errores | Se muestra "Derrota" y la palabra | muestra lo esperado|
| A7 | Partida terminada | Teclear otra letra | Nada cambia y no se agrega otro registro | sin cambios|

Pruebas sin interfaz: `JuegoPruebas` 9/9 `[OK]` y `ControllerPruebas` 14/14 `[OK]`.

### Registro de corrección 1: el build fallaba por paquetes vacíos

- **Problema:** no corrían `HelloApplication` ni `ControllerPruebas`; el build terminaba con error.
- **Cómo lo reproduje:** `module-info.java` declaraba `exports hangman.persistence;` y `exports hangman.view;` cuando esos paquetes aún no tenían clases.
- **Causa:** Java no permite exportar un paquete vacío. El mensaje era "package is empty or does not exist".
- **Qué cambié:** quité los `exports` y `opens` de los paquetes vacíos. Se agregarán de nuevo cuando la parte de mi compañero los llene. Commit: \[enlace\].
- **Resultado al repetir la prueba:** el build compiló, `ControllerPruebas` mostró 14 `[OK]` y `HelloApplication` abrió su ventana.
- **Evidencia:** captura del error (antes) y de la ejecución (después).

### Registro de corrección 2

&#91;Completar con un fallo real que aparezca al probar A1 a A7 con la interfaz: problema, pasos para reproducirlo, causa, cambio realizado, resultado de la nueva prueba y enlace al commit.\]

## Aprendizaje y declaración de uso de IA

**Aprendizaje.** Comprendí que el evento `KEY_TYPED` entrega el carácter escrito y que el foco decide quién lo recibe: si el `TextField` del nombre conserva el foco, consume las teclas. Por eso, al iniciar la partida, el foco pasa a un panel con `requestFocus()`, y el filtro de eventos se registra en la `Scene`. Esto condicionó mi decisión de procesar el teclado en la escena y no en un campo de texto. **Mejora pendiente:** 

**Uso de IA.** Usé Claude (Anthropic) para planificar la división del trabajo, generar borradores de `Juego`, `HangmanController` y de las pruebas, y diagnosticar errores de Git, de `pom.xml` y de `module-info.java`. Verifiqué lo incorporado ejecutando las pruebas, probando la aplicación con teclado real y comparando el comportamiento con el enunciado. 

## Anexos

- UML de clases inicial y final: \[enlace\]
- Matriz de pruebas: \[enlace a `docs/matriz_pruebas.md`\]
- Registros de corrección: \[enlaces a los commits\]
