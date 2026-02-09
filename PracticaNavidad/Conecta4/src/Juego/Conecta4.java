package Juego;
import java.util.Arrays;
import java.util.Scanner;

public class Conecta4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre;

        int filas = 6;
        int columnas = 7;
        char jugador = 'X';
        char maquina = 'O';

        char[][] tablero = new char[filas][columnas];

        System.out.print("Ingresa tu nombre para jugar: ");
        nombre = teclado.nextLine();

        for (char[] fila : tablero) {
            Arrays.fill(fila, ' ');
        }

        mostrarTablero(tablero);

        boolean juegoActivo = true;
        char jugadorActual = jugador;

        while (juegoActivo) {
            if (jugadorActual == jugador) {
                jugarTurnoHumano(tablero, nombre, jugador, teclado);
            } else {
                jugarTurnoMaquina(tablero, maquina);
            }

            mostrarTablero(tablero);
            if (haGanado(tablero, jugadorActual)) {
                if (jugadorActual == jugador) {
                    System.out.println(nombre + " ha ganado!");
                } else {
                    System.out.println("Oh no! Has perdido, Intentalo de nuevo!");
                }
                juegoActivo = false;
            } else if (tableroLleno(tablero)) {
                System.out.println("Empate! \nIntentalo de nuevo");
                juegoActivo = false;
                //sin duda lo peor, forzar el empate con la maquina
            }

            jugadorActual = (jugadorActual == jugador) ? maquina : jugador;
        }

        teclado.close();
    }

    public static void mostrarTablero(char[][] tablero) {
        for (char[] fila : tablero) {
            System.out.println(Arrays.toString(fila));
        }
    }

    public static void jugarTurnoHumano(char[][] tablero, String nombre, char jugador, Scanner teclado) {
        System.out.print(nombre + ", elige una columna (1-7): ");
        int columna = teclado.nextInt() - 1;

        while (columna < 0 || columna >= tablero[0].length || tablero[0][columna] != ' ') {
            System.out.print("Columna invalida. Elige otra columna: ");
            columna = teclado.nextInt() - 1;
        }

        for (int i = tablero.length - 1; i >= 0; i--) {
            if (tablero[i][columna] == ' ') {
                tablero[i][columna] = jugador;
                break;
            }
        }
    }

    public static void jugarTurnoMaquina(char[][] tablero, char maquina) {
        int columna = (int) (Math.random() * tablero[0].length);

        while (tablero[0][columna] != ' ') {
            columna = (int) (Math.random() * tablero[0].length);
        }

        for (int i = tablero.length - 1; i >= 0; i--) {
            if (tablero[i][columna] == ' ') {
                tablero[i][columna] = maquina;
                break;
            }
        }

        System.out.println("La maquina ha puesto una ficha en la columna " + (columna + 1));
    }

    public static boolean haGanado(char[][] tablero, char jugador) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j <= tablero[0].length - 4; j++) {
                if (tablero[i][j] == jugador &&
                        tablero[i][j + 1] == jugador &&
                        tablero[i][j + 2] == jugador &&
                        tablero[i][j + 3] == jugador) {
                    return true;
                }
            }
        }

        for (int i = 0; i <= tablero.length - 4; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] == jugador &&
                        tablero[i + 1][j] == jugador &&
                        tablero[i + 2][j] == jugador &&
                        tablero[i + 3][j] == jugador) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean tableroLleno(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
