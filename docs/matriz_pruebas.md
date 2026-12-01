# Matriz de pruebas

| ID | Condiciones iniciales | Acción | Resultado esperado | Resultado observado | Evidencia |
|----|-----------------------|--------|--------------------|---------------------|-----------|
| A1 | palabras.txt con una sola palabra "palabra" | Teclear "a" | Se revelan las 3 posiciones: _ a _ a _ _ a | (completar) | captura-A1 |
| A2 | Partida en curso, 6 intentos | Teclear letra incorrecta por primera vez | Intentos pasan de 6 a 5 | (completar) | captura-A2 |
| A3 | Letra incorrecta ya probada | Teclear la misma letra | Mensaje "Ya probaste", intentos sin cambio | (completar) | captura-A3 |
| A4 | Partida en curso | Teclear "5" | Mensaje de dato inválido, intentos sin cambio | (completar) | captura-A4 |
| A5 | Partida en curso | Revelar toda la palabra | Muestra "Victoria" y la palabra | (completar) | captura-A5 |
| A6 | Partida en curso | Cometer 6 errores | Muestra "Derrota" y la palabra | (completar) | captura-A6 |
| A7 | Partida terminada | Teclear otra letra | Nada cambia y no se agrega otro registro | (completar) | captura-A7 |

## Pruebas de lógica sin interfaz
- JuegoPruebas: 9/9 [OK] (captura-logica)
- ControllerPruebas: 14/14 [OK] (captura-controlador)

## Filas de Persona B
| ID | Condiciones iniciales | Acción | Resultado esperado | Resultado observado | Evidencia |
|----|-----------------------|--------|--------------------|---------------------|-----------|
| B1 | palabras.txt con 6 palabras; historial.txt no existe | Ejecutar PruebaRepositorio | Lee una palabra de la lista y guarda 2 registros con formato nombre,palabra,resultado,errores | "Palabra elegida: computador", 2 líneas: Sara,palabra,Victoria,2 y Luis,java,Derrota,6 | 01_prueba_repositorio_primera_ejecucion_2_lineas.png |
| B2 | historial.txt con 2 líneas | Ejecutar PruebaRepositorio otra vez | Se conservan las 2 anteriores y se agregan 2 al final | 4 líneas, las 2 primeras se conservaron | 02_prueba_repositorio_segunda_ejecucion_4_lineas.png |
| B3 | App recién abierta | Abrir la aplicación | Ventana con la distribución del boceto | Nombre + Nueva partida arriba, recuadro de palabra secreta, Ver historial abajo | 07_vista_inicial_sin_partida.png |
| B4 | Campo de nombre vacío | Pulsar Nueva partida | No inicia y avisa | "El nombre no puede estar vacío." | 08_vista_nombre_vacio.png |
| B5 | App abierta | Nombre "Car,los" y Nueva partida | No inicia y avisa | "El nombre no puede contener comas." | 18_nombre_con_coma.png |
| B6 | palabras.txt vacío | Nueva partida | Mensaje y Nueva partida disponible | "No se pudo leer palabras.txt: el archivo esta vacio..." | 19_palabras_txt_vacio.png |
| B7 | palabras.txt no existe | Nueva partida | Mensaje y Nueva partida disponible | "No se pudo leer palabras.txt: el archivo no existe..." | 20_palabras_txt_ausente.png |
| B8 | Después de B7, se restaura palabras.txt sin cerrar la app | Pulsar Nueva partida otra vez | La partida inicia | 7 casillas y "6 de 6" | 21_reintento_tras_corregir_palabras.png |
| B9 | historial.txt no existe | Pulsar Ver historial | "No hay partidas guardadas." | "No hay partidas guardadas." | 22_historial_inexistente.png |
| B10 | Dos partidas terminadas | Pulsar Ver historial | Una línea por partida y se conserva la primera | Las anteriores siguen y la nueva aparece al final una sola vez | 13_vista_ver_historial_conserva_anteriores.png |
| B11 | historial.txt en Solo lectura | Ganar una partidaa | Informa el error y el resultado sigue visible | "Victoria. La palabra era: palabra" + "No se pudo guardar en el historial: historial.txt (Acceso denegado)" | 23_fallo_al_guardar_resultado_visible.png |