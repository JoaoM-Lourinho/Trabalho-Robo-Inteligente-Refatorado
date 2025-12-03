package principal;

import ambiente.AreaDeJogo;
import io.*;
import robos.*;
import simulacoes.SimulacaoBasica;

public class Main1 {
    public static void main(String[] args) {
        ConsoleReceptor receptor = new ConsoleReceptor();
        ConsoleVisualizador visualizador = new ConsoleVisualizador();
        visualizador.boasVindas();
        
        RoboNormal robo = new RoboNormal("azul", visualizador);
        
        SimulacaoBasica simulador = new SimulacaoBasica(robo, receptor, visualizador);
        AreaDeJogo area = simulador.configurarAreaDeJogo();


        if (area == null) {
            visualizador.encerrarProgramaSemFruta();
            return;
        }

        simulador.iniciarSimulacao();
    }
}