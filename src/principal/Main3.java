package principal;

import ambiente.AreaDeJogo;
import io.*;
import robos.*;
import simulacoes.SimulacaoInteligente;

public class Main3 {
    public static void main(String[] args) {
        ConsoleReceptor receptor = new ConsoleReceptor();
        ConsoleVisualizador visualizador = new ConsoleVisualizador();
        RoboNormal robo1 = new RoboNormal("azul", visualizador);
        RoboInteligente robo2 = new RoboInteligente("vermelho", visualizador);
        visualizador.boasVindas();
        
        AreaDeJogo area = SetupUtils.configurarAreaDeJogo(receptor, visualizador);

        if (area == null) {
            visualizador.encerrarProgramaSemFruta();
            return;
        }

        SimulacaoInteligente simulador = new SimulacaoInteligente(robo1, robo2, area, visualizador);
        simulador.iniciarSimulacao();
    }
}
