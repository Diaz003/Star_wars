# Star Wars: Códigos Secretos

<p align="center"><img src="docs/partida.webp" alt="Una partida entera en la consola: el salto, la llegada a la estación, el panel, la puerta, el reactor y la explosión del final" width="100%"></p>

<p align="center">Cuélate en la estación enemiga y destrúyela. Cada puerta tiene un código, y cada código es una cuenta.<br>Un juego de consola en Java, con los dibujos pintados letra a letra.</p>

## Los cinco niveles

<p align="center">
<img src="docs/nivel-1.webp" width="49%" alt="Nivel 1: la cabina de la nave, con los números del salto en la pantalla">
<img src="docs/nivel-2.webp" width="49%" alt="Nivel 2: la nave se acerca a la estación">
<img src="docs/nivel-3.webp" width="49%" alt="Nivel 3: la tripulación busca el reactor en el plano de la estación">
<img src="docs/nivel-4.webp" width="49%" alt="Nivel 4: el robot, conectado al panel de la puerta acorazada">
<img src="docs/nivel-5.webp" width="49%" alt="Nivel 5: el mecánico pone el temporizador de la bomba junto al reactor">
<img src="docs/final.webp" width="49%" alt="El final: la estación explota y la nave escapa">
</p>

| Nivel | Qué te pide |
|:---:|---|
| 1 | La suma de todos los números entre dos dados |
| 2 | El producto de todos los números entre dos dados |
| 3 | El factorial de `N / 10`, sin decimales |
| 4 | Si un número es primo: `1` si lo es y `0` si no |
| 5 | La suma de dos factoriales |

Los números cambian en cada partida. Tienes tres escudos: si fallas pierdes uno, pero te da una pista. Al acertar, te explica la cuenta. Según los escudos que te queden, acabas de Aprendiz, Oficial o Maestro de las Matemáticas.

## Cómo se juega

Necesitas [Java 17](https://adoptium.net) o más nuevo, y una ventana de al menos 100 letras de ancho.

1. Pulsa *Code* y *Download ZIP*, y descomprímelo.
2. En Windows, doble clic en `jugar.bat`. En Mac o Linux, `sh jugar.sh`.

Si no quieres esperar a que se escriba el texto, pulsa Intro.

| Para | Escribe |
|---|---|
| Ver cada solución antes de contestar (modo profe) | `jugar.bat solucion` |
| Jugar sin dibujos | `jugar.bat texto` |

En la ventana de salida de NetBeans no se puede dibujar: ahí sale solo el texto.

## Por dentro

| Archivo | Qué lleva |
|---|---|
| `star_wars/Star_wars.java` | La historia, los niveles y las cuentas |
| `star_wars/Dibujo.java` | Cómo se pinta en una consola: cada letra `▀` son dos píxeles, uno con su color y otro con el del fondo |
| `star_wars/Pantalla.java` | Los colores, el texto que se escribe solo y las preguntas |
| `dibujos/` | El pixel art. Cada archivo es una tira con los cuadros de la animación, de 100 × 40 píxeles |

Se practican bucles, métodos, sumatorios, productorios, factoriales, números primos y leer del teclado sin que falle si escribes letras.

Hecho como trabajo de clase. La tripulación, la nave y la estación de los dibujos son inventadas. El enunciado y los nombres de la historia vienen de Star Wars, que es de sus dueños: este juego no tiene relación con ellos.
