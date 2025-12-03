package simulacoes;

import ambiente.AreaDeJogo;
import excecoes.MovimentoInvalidoException;
import io.ConsoleVisualizador;
import robos.RoboNormal;

public class SimulacaoAleatoria extends Simulacao { 
    
    private final RoboNormal robo1;
    private final RoboNormal robo2;

    public SimulacaoAleatoria(RoboNormal r1, RoboNormal r2, AreaDeJogo area, ConsoleVisualizador visualizador) {
        this(r1, r2, visualizador);
        super.setArea(area);
    }

    public SimulacaoAleatoria(RoboNormal r1, RoboNormal r2, ConsoleVisualizador visualizador) {
        super(visualizador, r1, r2); 
        this.robo1 = r1;
        this.robo2 = r2;
    }

    @Override
    public AreaDeJogo configurarAreaDeJogo() {
        return super.area;
    }

    @Override
    public void iniciarSimulacao() {
        visualizador.imprimirPosicao(robo1.getX(), robo1.getY(), robo1.getCor());
        visualizador.imprimirPosicao(robo2.getX(), robo2.getY(), robo2.getCor());
        
        while (!robo1.isAchouAlimento() && !robo2.isAchouAlimento()) {
            
            if (!robo1.isAchouAlimento()) {
                try {
                    robo1.moverAleatorio(); 
                    if(robo1.verificarEcontroAlimento(super.area)) { 
                        visualizador.imprimirAchouAlimento(robo1.getCor());
                    }
                } catch(MovimentoInvalidoException e) {
                    visualizador.imprimirMovimentoInvalido(robo1.getCor(), e.getMessage());
                }
            }

            if (!robo2.isAchouAlimento()) {
                try {
                    robo2.moverAleatorio();
                    if(robo2.verificarEcontroAlimento(super.area)) { 
                        visualizador.imprimirAchouAlimento(robo2.getCor());
                    }
                } catch(MovimentoInvalidoException e) {
                   visualizador.imprimirMovimentoInvalido(robo2.getCor(), e.getMessage());
                }
            }

            visualizador.imprimirMatriz(robo1, robo2, super.area, super.area.getObstaculos()); 
            
            try {
                Thread.sleep(1500); 
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        super.imprimirResumo();
    }
}