package com.dam.piedrapapeltijerasinifs;

import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijeraSinIfs {

    private static final String[] OPCIONES = {
            "piedra", "papel", "tijera", "lagarto", "spock"
    };

    private static final int[][] RESULTADOS = {
            {0, -1, 1, 1, -1},
            {1, 0, -1, -1, 1},
            {-1, 1, 0, 1, -1},
            {-1, 1, -1, 0, 1},
            {1, -1, 1, -1, 0}
    };

    public static int resolverResultado(int jugador, int maquina) {
        return RESULTADOS[jugador][maquina];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Elige una opción:");
        for (int i = 0; i < OPCIONES.length; i++) {
            System.out.println((i + 1) + ". " + OPCIONES[i]);
        }

        int jugador = sc.nextInt() - 1;
        int maquina = random.nextInt(OPCIONES.length);

        System.out.println("Tú elegiste: " + OPCIONES[jugador]);
        System.out.println("La máquina eligió: " + OPCIONES[maquina]);

        int resultado = resolverResultado(jugador, maquina);

        switch (resultado) {
            case 0 -> System.out.println("Empate.");
            case 1 -> System.out.println("¡Ganaste!");
            case -1 -> System.out.println("Perdiste.");
        }
    }
}
