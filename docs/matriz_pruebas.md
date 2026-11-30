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
(B agrega sus filas aquí)