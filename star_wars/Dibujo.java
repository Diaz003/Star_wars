package star_wars;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Pinta en la consola los dibujos de la carpeta «dibujos».
 *
 * Cada letra de la consola es el doble de alta que de ancha, asi que en cada
 * una caben dos pixeles : con «▀» el color de la letra es el pixel de arriba y
 * el color del fondo es el de abajo.
 *
 * Cada PNG es una tira : los cuadros de la animacion van uno debajo de otro y
 * miden 100 x 40. Se pueden cambiar con cualquier programa de pixel art.
 *
 * @author Zaid
 */
public class Dibujo {

    static final int ANCHO = 100;
    static final int ALTO = 40;

    // Las letras y numeros que salen dentro de los dibujos, de 3 x 5 pixeles
    private static final String LETRAS = "0123456789:?AEINOPRSTUV ";
    private static final String[] TRAZOS = {
        "### .#. ### ### #.# ### ### ### ### ### ... ### .#. ### ### ##. ### ### ##. ### ### #.# #.# ...",
        "#.# ##. ..# ..# #.# #.. #.. ..# #.# #.# .#. ..# #.# #.. .#. #.# #.# #.# #.# #.. .#. #.# #.# ...",
        "#.# .#. ### .## ### ### ### ..# ### ### ... .## ### ##. .#. #.# #.# ### ##. ### .#. #.# #.# ...",
        "#.# .#. #.. ..# ..# ..# #.# .#. #.# ..# .#. ... #.# #.. .#. #.# #.# #.. #.# ..# .#. #.# #.# ...",
        "### ### ### ### ..# ### ### .#. ### ### ... .#. #.# ### ### #.# ### #.. #.# ### .#. ### .#. ..."};

    private final BufferedImage tira;

    private Dibujo(BufferedImage tira) {
        this.tira = tira;
    }

    // Devuelve null si no se puede dibujar : entonces el juego sigue solo con texto
    public static Dibujo abrir(String nombre) {

        if (!Pantalla.hayDibujos()) return null;

        try {
            return new Dibujo(ImageIO.read(new File("dibujos", nombre + ".png")));
        } catch (IOException e) {
            return null;
        }
    }

    public int cuadros() {
        return tira.getHeight() / ALTO;
    }

    // Escribe algo dentro del dibujo, en todos sus cuadros
    public Dibujo escribir(String texto, int x, int y, int color) {

        for (int cuadro = 0; cuadro < cuadros(); cuadro++) {
            for (int i = 0; i < texto.length(); i++) {
                int letra = LETRAS.indexOf(texto.charAt(i));

                for (int fila = 0; fila < 5; fila++) {
                    for (int col = 0; col < 3; col++) {
                        if (TRAZOS[fila].charAt(letra * 4 + col) == '#') {
                            tira.setRGB(x + i * 4 + col, cuadro * ALTO + y + fila, color);
                        }
                    }
                }
            }
        }

        return this;
    }

    public void pintar(int cuadro) {

        StringBuilder sb = new StringBuilder();

        for (int y = cuadro * ALTO; y < (cuadro + 1) * ALTO; y += 2) {
            int arriba = -1, abajo = -1;

            for (int x = 0; x < ANCHO; x++) {
                int a = tira.getRGB(x, y) & 0xFFFFFF;
                int b = tira.getRGB(x, y + 1) & 0xFFFFFF;

                // El color solo se manda cuando cambia, para que vaya rapido
                if (a != arriba) sb.append(Pantalla.color(a, false));
                if (b != abajo) sb.append(Pantalla.color(b, true));

                sb.append('▀');
                arriba = a;
                abajo = b;
            }
            sb.append(Pantalla.RESET).append('\n');
        }

        System.out.print(sb);
        System.out.flush();
    }

    // Pasa los cuadros uno encima de otro. Al terminar se queda puesto el ultimo
    public void animar(int milisegundos, int vueltas) {

        System.out.print("\033[?25l");  // esconde el cursor

        for (int i = 0; i < cuadros() * vueltas; i++) {
            if (i > 0) System.out.print("\033[" + ALTO / 2 + "A");  // sube al principio del dibujo
            pintar(i % cuadros());
            Pantalla.esperar(milisegundos);
        }

        System.out.print("\033[?25h");
        System.out.flush();
    }
}
