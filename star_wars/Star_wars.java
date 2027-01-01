package star_wars;

import static star_wars.Pantalla.*;

/**
 *     #########################################################################
 *
 *                                 EJERCICIO Star_wars
 *
 *     #########################################################################
 *     #                                                                       #
 *     #    Autor: Zaid                                Fecha: 16 dic 2025      #
 *     #   ------------------------------            ---------------------     #
 *     #                                                                       #
 *     #########################################################################
 *
 *                                    DESCRIPCIÓN:
 *                                   --------------
 *
 *          Desarrollar un pequeño videojuego educativo para adolescentes
 *          llamado ‘Star Wars Códigos Secretos’ que fomente la comprensión
 *          lectora y la competencia matemática. Estará ambientado en el
 *          universo de Star Wars con un estilo de aventura conversacional
 *          sencillo en el que el usuario tendrá que superar varias pruebas
 *          matemáticas para conseguir destruir la estrella de la muerte.
 *
 *     #########################################################################
 *
 *     Segunda version, enero de 2027 : dibujos en la consola, escudos y pistas
 */
public class Star_wars {

    static final int ESCUDOS = 3;
    static final int NIVELES = 5;

    // Colores de los numeros que salen dentro de los dibujos
    static final int ROJO_PANTALLA = 0xFFFF6B6B;
    static final int VERDE_PANTALLA = 0xFF9DFFB0;
    static final int AZUL_PANTALLA = 0xFF8FE6FF;
    static final int AMARILLO_PANTALLA = 0xFFFFD45C;

    static int escudos;
    static boolean verSolucion;

    public static void main(String[] args) {

        boolean conDibujos = true;

        for (String arg : args) {
            // Modo profe : enseña cada respuesta antes de preguntar
            if (arg.equalsIgnoreCase("solucion")) verSolucion = true;
            if (arg.equalsIgnoreCase("texto")) conDibujos = false;
        }

        Pantalla.preparar(conDibujos);

        do {
            jugar();
        } while (leer("\n¿Otra misión? (s/n) : ").equalsIgnoreCase("s"));

        System.out.println(AMARILLO + "\nGracias por jugar :D" + RESET);
        System.out.flush();
    }

    static void jugar() {

        escudos = ESCUDOS;
        introduccion();

        // En cuanto un nivel devuelve false, los siguientes ya no se juegan
        if (nivel1() && nivel2() && nivel3() && nivel4() && nivel5()) {
            ganar();
        } else {
            perder();
        }
    }

    static void introduccion() {

        Dibujo titulo = Dibujo.abrir("titulo");

        Pantalla.limpiar();
        if (titulo != null) titulo.animar(220, 1);
        else galaxia();

        contar("\nHace mucho tiempo, en una galaxia muy, muy lejana…", AZUL);
        contar("La Princesa Leia, Luke Skywalker, Han Solo, Chewbacca, C3PO y R2D2 viajan en una nave "
                + "imperial robada en una misión secreta para infiltrarse en otra estrella de la muerte que el "
                + "imperio está construyendo para destruirla.", AMARILLO);
        continuar();
    }


    // ETAPA : NIVEL 1, sumatorio

    static boolean nivel1() {

        final int S1 = aleatorio(1, 10);
        final int S2 = aleatorio(20, 30);

        empezar(1, "nivel1", 5, String.format("%02d %02d ?", S1, S2), 36, 31, ROJO_PANTALLA);

        contar("Los problemas empiezan cuando deben realizar un salto hiperespacial hasta el sistema *" + S1
                + "* en el sector *" + S2 + "*, pero el sistema de navegación está estropeado y el computador tiene "
                + "problemas para calcular parte de las coordenadas de salto. Chewbacca, piloto experto, se da "
                + "cuenta que falta el cuarto número de la serie. Recuerda de sus tiempos en la academia de pilotos "
                + "que para calcularlo hay que calcular el sumatorio entre el nº del sistema y el nº del sector "
                + "(ambos inclusive). ¿Qué debe introducir?", VERDE);

        long suma = 0;
        for (int i = S1; i <= S2; i++) suma += i;

        if (!resolver(suma, "Suma todos los números desde el " + S1 + " hasta el " + S2 + " : "
                + serie(S1, S2, "+") + ". Truco : el primero más el último, por cuántos hay, entre 2.")) return false;

        // En la pantalla de la nave sale ya el numero que faltaba
        String numero = Long.toString(suma);
        Dibujo salto = Dibujo.abrir("salto");
        if (salto != null) salto.escribir(numero, 50 - numero.length() * 2, 31, VERDE_PANTALLA);

        acertar(salto, 110, serie(S1, S2, "+") + " = " + conPuntos(suma)
                + ". Con el truco : (" + S1 + " + " + S2 + ") × " + (S2 - S1 + 1) + " ÷ 2");
        return true;
    }


    // ETAPA : NIVEL 2, productorio

    static boolean nivel2() {

        final int P1 = aleatorio(1, 7);
        final int P2 = aleatorio(8, 12);

        Dibujo espacio = Dibujo.abrir("nivel2");
        if (espacio != null) espacio.escribir("PUERTO " + P1, 28, 32, AZUL_PANTALLA);
        empezar(2, espacio, 6, "NAVE " + P2, 15, 10, AMARILLO_PANTALLA);

        contar("Gracias a Chewbacca consiguen llegar al sistema correcto y ven a lo lejos la estrella de la muerte. "
                + "Como van en una nave imperial robada se aproximan lentamente con la intención de pasar "
                + "desapercibidos. De repente suena el comunicador. «Aquí agente de espaciopuerto *" + P1
                + "* contactando con nave imperial *" + P2 + "*. No están destinados en este sector. ¿Qué hacen "
                + "aquí?». Han Solo coge el comunicador e improvisa. «Eh… tenemos un fallo en el… eh… condensador de "
                + "fluzo... Solicitamos permiso para atracar y reparar la nave». El agente, que no se anda con "
                + "tonterías, responde «Proporcione código de acceso o abriremos fuego». Han Solo ojea rápidamente el "
                + "manual del piloto que estaba en la guantera y da con la página correcta. El código es el "
                + "productorio entre el nº del agente y el nº de la nave (ambos inclusive). ¿Cuál es el código?", VERDE);

        long producto = 1;
        for (int i = P1; i <= P2; i++) producto *= i;

        if (!resolver(producto, "Un productorio es como un sumatorio, pero multiplicando : "
                + serie(P1, P2, "×") + ".")) return false;

        acertar(Dibujo.abrir("atraca"), 130, serie(P1, P2, "×") + " = " + conPuntos(producto));
        return true;
    }


    // ETAPA : NIVEL 3, factorial

    static boolean nivel3() {

        final int N = aleatorio(50, 100);

        empezar(3, "nivel3", 2, "" + N, N < 100 ? 83 : 82, 18, AMARILLO_PANTALLA);

        contar("Han Solo proporciona el código correcto. Atracan en la estrella de la muerte, se equipan con trajes "
                + "de soldados imperiales que encuentran en la nave para pasar desapercibidos y bajan. Ahora deben "
                + "averiguar en qué nivel de los *" + N + "* existentes se encuentra el reactor principal. Se dirigen al "
                + "primer panel computerizado que encuentran y la Princesa Leia intenta acceder a los planos de la "
                + "nave pero necesita introducir una clave de acceso. Entonces recuerda la información que le "
                + "proporcionó Lando Calrissian «La clave de acceso a los planos de la nave es el factorial de N/10 "
                + "(redondeando N hacia abajo), donde N es el nº de niveles». ¿Cuál es la clave?", VERDE);

        long clave = factorial(N / 10);

        if (!resolver(clave, N + " entre 10, sin decimales, es " + N / 10 + ". Y su factorial es multiplicar "
                + "desde el 1 hasta él : " + serie(1, N / 10, "×") + ".")) return false;

        acertar(null, 0, N + " ÷ 10 → " + N / 10 + " y " + N / 10 + "! = " + serie(1, N / 10, "×")
                + " = " + conPuntos(clave));
        return true;
    }


    // ETAPA : NIVEL 4, numeros primos

    static boolean nivel4() {

        boolean primera = true;

        while (true) {
            final int P = aleatorio(10, 100);

            empezar(4, "nivel4", 4, P + (P < 100 ? "?" : ""), 82, 17, ROJO_PANTALLA);

            if (primera) {
                contar("Gracias a la inteligencia de Leia llegan al nivel correcto y encuentran la puerta acorazada que "
                        + "da al reactor principal. R2D2 se conecta al panel de acceso para intentar hackear el sistema "
                        + "y abrir la puerta. Para desencriptar la clave necesita verificar si el número *" + P
                        + "* es primo o no. Si es primo introduce un 1, si no lo es introduce un 0.", VERDE);
            } else {
                contar("El panel cambia de número. ¿Es primo el *" + P + "*? Si es primo introduce un 1, si no lo es "
                        + "introduce un 0.", VERDE);
            }

            int divisor = primerDivisor(P);
            long respuesta = preguntar(divisor == P ? 1 : 0);

            while (respuesta != 0 && respuesta != 1) {
                System.out.println(ROJO + "Error : Solo vale 0 o 1" + RESET);
                respuesta = leerNumero("Su respuesta : ");
            }

            String motivo = divisor == P
                    ? "El " + P + " es primo : solo se puede dividir entre 1 y entre " + P + "."
                    : "El " + P + " no es primo : " + divisor + " × " + P / divisor + " = " + P + ".";

            if (respuesta == (divisor == P ? 1 : 0)) {
                Dibujo puerta = Dibujo.abrir("abre");
                if (puerta != null) puerta.escribir(divisor == P ? "SI" : "NO", 84, 17, VERDE_PANTALLA);

                acertar(puerta, 120, motivo);
                return true;
            }

            // Solo hay dos respuestas, asi que al fallar se cambia el numero
            if (!gastarEscudo(motivo + " Prueba a dividir entre 2, 3, 5 y 7 : si con ninguno sale exacto, es primo.")) return false;
            continuar();
            primera = false;
        }
    }


    // ETAPA : NIVEL 5, suma de factoriales

    static boolean nivel5() {

        final int M = aleatorio(5, 10);
        final int S = aleatorio(5, 10);

        empezar(5, "nivel5", 3, String.format("%02d:%02d", M, S), 42, 26, ROJO_PANTALLA);

        contar("Consiguen entrar al reactor. Ya solo queda que Luke Skywalker coloque la bomba, programe el "
                + "temporizador y salir de allí corriendo. Necesita programarlo para que explote en exactamente *" + M
                + "* minutos y *" + S + "* segundos, el tiempo suficiente para escapar antes de que explote pero sin que el "
                + "sistema de seguridad anti-explosivos detecte y desactive la bomba. Pero el temporizador utiliza un "
                + "reloj Zordgiano un tanto peculiar. Para convertir los minutos y segundos al sistema Zordgiano hay que "
                + "sumar el factorial de M y el factorial de S. ¿Qué valor debe introducir?", VERDE);

        long total = factorial(M) + factorial(S);

        if (!resolver(total, "Calcula los dos por separado y súmalos : " + M + "! = " + serie(1, M, "×") + " y "
                + S + "! = " + serie(1, S, "×") + ".")) return false;

        acertar(null, 0, M + "! + " + S + "! = " + conPuntos(factorial(M)) + " + " + conPuntos(factorial(S))
                + " = " + conPuntos(total));
        return true;
    }


    // ETAPA : GANAR

    static void ganar() {

        Dibujo explosion = Dibujo.abrir("final");

        Pantalla.limpiar();
        if (explosion != null) explosion.animar(150, 1);

        contar("\nLuke Skywalker introduce el tiempo correcto, activa el temporizador y empiezan a sonar las alarmas. "
                + "Salen de allí corriendo, no hay tiempo que perder. La nave se convierte en un hervidero de soldados "
                + "de arriba a abajo y entre el caos que les rodea consiguen llegar a la nave y salir de allí a toda "
                + "prisa. A medida que se alejan observan por la ventana la imagen de la colosal estrella de la muerte "
                + "explotando en el silencio del espacio, desapareciendo para siempre junto a los restos del malvado "
                + "imperio.", AZUL);

        String rango = escudos == ESCUDOS ? "Maestro de las Matemáticas"
                : escudos == ESCUDOS - 1 ? "Oficial de las Matemáticas" : "Aprendiz de las Matemáticas";

        contar("\n¡Has salvado la galaxia gracias a la Fuerza Jedi de las matemáticas! Enhorabuena ;D", AMARILLO);
        System.out.println("Escudos : " + corazones() + "   Tu rango : " + AMARILLO + rango + RESET);
    }


    // ETAPA : PERDER

    static void perder() {

        Dibujo celda = Dibujo.abrir("fracaso");

        Pantalla.limpiar();
        if (celda != null) celda.animar(350, 3);

        contar("\nEse no era el código correcto… La misión ha sido un fracaso… :( :( :(", ROJO);
        contar("Todavía no eres un Maestro Jedi de las Matemáticas. ¡Vuelve a intentarlo!", ROJO);
    }


    // LO QUE SE REPITE EN TODOS LOS NIVELES

    // Limpia la pantalla, pinta el dibujo con sus numeros dentro y pone el titulo
    static void empezar(int nivel, String dibujo, int vueltas, String numeros, int x, int y, int color) {
        empezar(nivel, Dibujo.abrir(dibujo), vueltas, numeros, x, y, color);
    }

    static void empezar(int nivel, Dibujo dibujo, int vueltas, String numeros, int x, int y, int color) {

        Pantalla.limpiar();
        if (dibujo != null) dibujo.escribir(numeros, x, y, color).animar(1200 / (vueltas * dibujo.cuadros()) + 60, vueltas);
        else System.out.println(AMARILLO + "\n" + "#".repeat(ANCHO));

        System.out.println(AMARILLO + "NIVEL " + nivel + " DE " + NIVELES + RESET + "   Escudos : " + corazones());
    }

    // Pregunta hasta que acierte o se quede sin escudos
    static boolean resolver(long solucion, String pista) {

        while (preguntar(solucion) != solucion) {
            // Con el ultimo escudo, la pista dice un poco mas
            String cifras = Long.toString(solucion);
            String extra = escudos == 2 ? " Tiene " + cifras.length() + " cifras y empieza por " + cifras.charAt(0) + "." : "";

            if (!gastarEscudo(pista + extra)) return false;
        }

        return true;
    }

    static long preguntar(long solucion) {
        if (verSolucion) System.out.println(GRIS + "Solución : " + solucion + RESET);
        return leerNumero("\nSu respuesta : ");
    }

    // Cada fallo cuesta un escudo. Mientras quede alguno, da una pista
    static boolean gastarEscudo(String pista) {

        escudos--;
        if (escudos == 0) return false;

        System.out.println(ROJO + "\nEse no era el código. " + RESET + "Escudos : " + corazones());
        contar("Pista : " + pista, AZUL);
        return true;
    }

    // Enhorabuena, con la animacion que toque y la cuenta explicada
    static void acertar(Dibujo animacion, int milisegundos, String cuenta) {

        if (animacion != null) {
            Pantalla.limpiar();
            animacion.animar(milisegundos, 1);
        }

        System.out.println(VERDE + "\n¡Código correcto!" + RESET);
        contar(cuenta, AZUL);
        continuar();
    }

    static String corazones() {
        return ROJO + "♥ ".repeat(escudos) + GRIS + "♥ ".repeat(ESCUDOS - escudos) + RESET;
    }


    // LAS CUENTAS

    // Un numero al azar entre los dos, incluidos
    static int aleatorio(int minimo, int maximo) {
        return (int) (Math.random() * (maximo - minimo + 1)) + minimo;
    }

    static long factorial(int numero) {

        long resultado = 1;
        for (int i = 2; i <= numero; i++) resultado *= i;

        return resultado;
    }

    // El primer numero que lo divide. Si es el mismo, es que es primo
    static int primerDivisor(int numero) {

        int divisor = 2;
        while (numero % divisor != 0) divisor++;

        return divisor;
    }

    // «3 + 4 + 5 + … + 24». Si son pocos, salen todos
    static String serie(int desde, int hasta, String signo) {

        StringBuilder sb = new StringBuilder();

        for (int i = desde; i <= hasta; i++) {
            if (hasta - desde > 11 && i == desde + 3) {
                sb.append("… ").append(signo).append(' ');
                i = hasta;
            }
            sb.append(i);
            if (i < hasta) sb.append(' ').append(signo).append(' ');
        }

        return sb.toString();
    }


    // El titulo de la primera version, para cuando no se puede dibujar
    static void galaxia() {
        System.out.println(Pantalla.AMARILLO + ".        .          .    .    .            .            .                   .\n" +
        "               .               ..       .       .   .             .\n" +
        " .      .     T h i s   i s   t h e   g a l a x y   o f   . . .             .\n" +
        "                     .              .       .                    .      .\n" +
        ".        .               .       .     .            .\n" +
        "   .           .        .                     .        .            .\n" +
        "             .               .    .          .              .   .         .\n" +
        "               _________________      ____         __________\n" +
        " .       .    /                 |    /    \\    .  |          \\\n" +
        "     .       /    ______   _____| . /      \\      |    ___    |     .     .\n" +
        "             \\    \\    |   |       /   /\\   \\     |   |___>   |\n" +
        "           .  \\    \\   |   |      /   /__\\   \\  . |         _/               .\n" +
        " .     ________>    |  |   | .   /            \\   |   |\\    \\_______    .\n" +
        "      |            /   |   |    /    ______    \\  |   | \\           |\n" +
        "      |___________/    |___|   /____/      \\____\\ |___|  \\__________|    .\n" +
        "  .     ____    __  . _____   ____      .  __________   .  _________\n" +
        "       \\    \\  /  \\  /    /  /    \\       |          \\    /         |      .\n" +
        "        \\    \\/    \\/    /  /      \\      |    ___    |  /    ______|  .\n" +
        "         \\              /  /   /\\   \\ .   |   |___>   |  \\    \\\n" +
        "   .      \\            /  /   /__\\   \\    |         _/.   \\    \\            +\n" +
        "           \\    /\\    /  /            \\   |   |\\    \\______>    |   .\n" +
        "            \\  /  \\  /  /    ______    \\  |   | \\              /          .\n" +
        " .       .   \\/    \\/  /____/      \\____\\ |___|  \\____________/    \n" +
        "                               .                                        .\n" +
        "     .                           .         .               .                 .\n" +
        "                .                                   .            .");
    }
}
