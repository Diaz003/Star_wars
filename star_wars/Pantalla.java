package star_wars;

import java.io.Console;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Todo lo que tiene que ver con la consola : colores, textos y preguntas.
 *
 * @author Zaid
 */
public class Pantalla {

    // Paleta de colores
    static final String ROJO = "\033[91m";
    static final String VERDE = "\033[92m";
    static final String AMARILLO = "\033[93m";
    static final String AZUL = "\033[96m";
    static final String GRIS = "\033[90m";
    static final String RESET = "\033[0m";

    static final int ANCHO = 100;
    static final boolean WINDOWS = System.getProperty("os.name").startsWith("Windows");

    private static final Scanner SC = new Scanner(System.in);
    private static boolean consola = false;
    private static boolean todosLosColores = false;

    public static void preparar(boolean conDibujos) {

        consola = conDibujos && esConsola();
        if (!consola) return;

        // En Windows, esto enciende los colores y las tildes
        if (WINDOWS) {
            try {
                new ProcessBuilder("cmd", "/c", "chcp 65001 >nul").inheritIO().start().waitFor();
            } catch (IOException | InterruptedException e) {
                consola = false;
                return;
            }
        } else {
            System.out.print("\033[8;32;104t");  // pide una ventana donde quepa el dibujo
        }

        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), false, StandardCharsets.UTF_8));

        String tipo = System.getenv("COLORTERM");
        todosLosColores = WINDOWS || "truecolor".equals(tipo) || "24bit".equals(tipo);

        // Si se corta con Ctrl + C, deja la consola como estaba
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.print(RESET + "\033[?25h");
            System.out.flush();
        }));
    }

    // La ventana de salida de NetBeans, por ejemplo, no es una consola : ahi no se puede dibujar
    private static boolean esConsola() {

        Console c = System.console();
        if (c == null) return false;

        try {
            return (boolean) Console.class.getMethod("isTerminal").invoke(c);  // desde Java 22
        } catch (ReflectiveOperationException e) {
            return true;
        }
    }

    public static boolean hayDibujos() {
        return consola;
    }

    // El codigo de un color. Si la consola no tiene todos, busca el mas parecido de sus 256
    public static String color(int rgb, boolean fondo) {

        int r = rgb >> 16 & 255, g = rgb >> 8 & 255, b = rgb & 255;
        String codigo = fondo ? "\033[48;" : "\033[38;";

        if (todosLosColores) return codigo + "2;" + r + ";" + g + ";" + b + "m";

        return codigo + "5;" + (16 + 36 * paso(r) + 6 * paso(g) + paso(b)) + "m";
    }

    private static int paso(int valor) {
        return valor < 48 ? 0 : valor < 115 ? 1 : (valor - 35) / 40;
    }

    public static void limpiar() {
        if (consola) System.out.print("\033[2J\033[H");
    }

    public static void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Escribe el texto poco a poco, sin partir palabras. Lo que va entre * sale en amarillo.
    // Si no quieres esperar, pulsa Intro y sale entero
    public static void contar(String texto, String color) {

        int columna = 0;
        boolean deprisa = !consola, resaltado = false;

        System.out.print(color);

        for (String palabra : texto.split(" ")) {
            int largo = palabra.replace("*", "").length();

            if (columna + largo > ANCHO) {
                System.out.println();
                columna = 0;
            }

            for (char letra : (palabra + " ").toCharArray()) {
                if (letra == '*') {
                    resaltado = !resaltado;
                    System.out.print(resaltado ? AMARILLO : color);
                    continue;
                }
                System.out.print(letra);

                if (!deprisa) {
                    System.out.flush();
                    esperar(7);
                    deprisa = hanPulsadoIntro();
                }
            }
            columna += largo + 1;
        }

        System.out.println(RESET);
        System.out.flush();
    }

    private static boolean hanPulsadoIntro() {
        try {
            if (System.in.available() == 0) return false;
            SC.nextLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static String leer(String mensaje) {

        System.out.print(mensaje);
        System.out.flush();

        try {
            return SC.nextLine().trim();
        } catch (NoSuchElementException e) {  // han cerrado la entrada
            System.out.println();
            System.exit(0);
            return "";
        }
    }

    public static void continuar() {
        leer(GRIS + "\n(Pulsa Intro para continuar) " + RESET);
    }

    // Pregunta hasta que le den un numero. Vale con puntos : 5040 o 5.040
    public static long leerNumero(String mensaje) {

        while (true) {
            String respuesta = leer(mensaje).replaceAll("[. ]", "");

            try {
                return Long.parseLong(respuesta);
            } catch (NumberFormatException e) {
                System.out.println(ROJO + "Error : Has introducido un caracter no numerico" + RESET);
            }
        }
    }

    public static String conPuntos(long numero) {
        return String.format("%,d", numero).replaceAll("[^0-9]", ".");
    }
}
