# Star Wars: Códigos Secretos

Juego de consola en Java. Te cuelas en la Estrella de la Muerte y, para abrir cada puerta, tienes que resolver una cuenta. Los números cambian en cada partida.

## Los cinco niveles

| Nivel | Qué te pide |
|:---:|---|
| 1 | La suma de todos los números entre dos dados |
| 2 | El producto de todos los números entre dos dados |
| 3 | El factorial de `N / 10`, redondeando hacia abajo |
| 4 | Decir si un número es primo: `1` si lo es y `0` si no |
| 5 | La suma de dos factoriales |

Si fallas una, se acaba la misión. Si aciertas las cinco, ganas.

## Cómo se juega

Con Java 18 o más nuevo:

```bash
java Star_wars.java
```

Con uno más antiguo (desde Java 11):

```bash
javac -encoding UTF-8 -d salida Star_wars.java
java -cp salida star_wars.Star_wars
```

Si en Windows las tildes salen raras, escribe antes `chcp 65001`.

### Modo profe

Para probarlo sin hacer las cuentas, enseña cada solución antes de preguntar:

```bash
java Star_wars.java solucion
```

## Qué se practica

Bucles, `switch`, leer del teclado sin que falle si escribes letras, sumatorios, productorios, factoriales y números primos.
