# 🛠️ Verificador de Sintaxis Avanzado con Pilas (LIFO)

Este proyecto implementa un verificador léxico capaz de analizar el balanceo y la jerarquía de expresiones matemáticas y etiquetas HTML anidadas, utilizando una pila dinámica (Stack) desarrollada manualmente.

---

## ❓ Preguntas Frecuentes y Fundamentos Teóricos

### ¿Por qué utilizar una Pila (Stack) y no un Arreglo o Lista simple?
¿Cómo sabemos cuál es el último elemento abierto al analizar código anidado como `( [ { } ] )`?
Una lista regular nos obligaría a iterar manualmente buscando el último elemento. En cambio, una pila sigue la filosofía **LIFO (Last-In, First-Out)**: el último símbolo que ingresa es siempre el primero en salir. Esto se adapta de forma natural a los problemas donde las estructuras abiertas deben cerrarse en orden inverso a su llegada.

### ¿Cómo funciona la detección de ubicación exacta (Línea y Columna)?
¿Qué pasa cuando la pila detecta una falla y necesitamos informarle al usuario dónde ocurrió el error?
Para solucionar esto, la clase `Nodo` no solo guarda el carácter o etiqueta, sino que almacena dos coordenadas clave:
1. `linea`: Número de línea en el archivo de texto.
2. `columna`: Posición exacta dentro del renglón.

Cuando se detecta un cierre que no coincide o un símbolo que nunca se cerró, el programa reporta con precisión dichas coordenadas.

---

## ⚙️ Estructura del Proyecto

* **`Nodo.java`**: Representa el elemento individual dentro de la pila con su contenido (`simbolo`), coordenadas de ubicación (`linea`, `columna`) y la referencia al puntero `siguiente`.
* **`ExceptionPilaVacia.java`**: Excepción personalizada para controlar de manera segura situaciones donde se intenta acceder o extraer elementos de una pila vacía.
* **`Pila.java`**: Implementación dinámica de la estructura LIFO con operaciones de `push`, `pop`, `peek` y `isEmpty`.
* **`VerificadorSintaxis.java`**: Motor principal que escanea el texto multilínea con expresiones regulares y realiza el contraste con la pila.

---

## 🚀 Instrucciones de Ejecución

1. Clonar el repositorio o abrir los archivos en el entorno de desarrollo.
2. Compilar los archivos Java:
   ```bash
   javac src/*.java