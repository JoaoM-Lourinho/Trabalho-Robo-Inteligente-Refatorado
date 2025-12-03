package io;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReceptor {
    private final Scanner scanner;

    public ConsoleReceptor() {
        this.scanner = new Scanner(System.in);
    }

    private int lerInt() { 
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // limpa o buffer
                return input;
            } catch (InputMismatchException e) {
                ConsoleVisualizador.imprimirErroInputInvalido();
                scanner.nextLine(); // limpa o buffer
            }
        }
    }
    
    public int determinarPosicaoX() {
        return lerInt();
    }

    public int determinarPosicaoY() {
        return lerInt();
    }

    public int determinarNumeroObstaculos() {
        return lerInt();
    }

    public String receberTipoObstaculo() {
        return scanner.nextLine();
    }


    public String mover() {
        return scanner.nextLine();
    }
}