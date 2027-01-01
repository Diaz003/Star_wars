# Star Wars: Códigos Secretos

<p align="center"><img src="docs/partida.webp" alt="Una partida entera en la consola: el salto, la llegada a la estación, el panel, la puerta, el reactor y la explosión del final" width="100%"></p>

<p align="center">Cuélate en la estación enemiga y destrúyela.<br>Cada puerta tiene un código, y cada código es una cuenta.</p>

## Los cinco niveles

<table>
<tr>
<td width="50%" align="center"><img src="docs/nivel-1.webp" width="100%" alt="La cabina de la nave, con los números del salto en la pantalla"><br><b>1.</b> Una suma</td>
<td width="50%" align="center"><img src="docs/nivel-2.webp" width="100%" alt="La nave se acerca a la estación"><br><b>2.</b> Un producto</td>
</tr>
<tr>
<td align="center"><img src="docs/nivel-3.webp" width="100%" alt="La tripulación busca el reactor en el plano de la estación"><br><b>3.</b> Un factorial</td>
<td align="center"><img src="docs/nivel-4.webp" width="100%" alt="El robot, conectado al panel de la puerta acorazada"><br><b>4.</b> ¿Es primo?</td>
</tr>
<tr>
<td align="center"><img src="docs/nivel-5.webp" width="100%" alt="El mecánico pone el temporizador de la bomba junto al reactor"><br><b>5.</b> Dos factoriales</td>
<td align="center"><img src="docs/final.webp" width="100%" alt="La estación explota y la nave escapa"><br>Y a correr</td>
</tr>
</table>

Tienes tres escudos. Si fallas pierdes uno, pero te llevas una pista.

## Cómo se juega

1. Instala [Java 17](https://adoptium.net) o más nuevo.
2. [Descarga el juego](https://github.com/Diaz003/Star_wars/archive/refs/heads/main.zip) y descomprímelo.
3. Abre `jugar.bat`. En Mac o Linux, `sh jugar.sh`.

<details>
<summary>Trucos</summary>
<br>

- **Ver las soluciones:** `jugar.bat solucion`
- **Jugar sin dibujos:** `jugar.bat texto`
- **Saltar el texto:** pulsa Intro.
- **Si los dibujos salen rotos:** ensancha la ventana hasta 100 letras.

</details>

<details>
<summary>Cómo está hecho</summary>
<br>

Java, sin librerías. Cada letra `▀` de la consola son dos píxeles: uno con su color y otro con el del fondo.

- [`Star_wars.java`](star_wars/Star_wars.java): la historia y las cuentas.
- [`Dibujo.java`](star_wars/Dibujo.java): pinta los dibujos.
- [`Pantalla.java`](star_wars/Pantalla.java): los colores y las preguntas.
- [`dibujos`](dibujos): el pixel art.

</details>

<sub>Trabajo de clase con dibujos propios. Star Wars es de sus dueños y este juego no tiene relación con ellos.</sub>
