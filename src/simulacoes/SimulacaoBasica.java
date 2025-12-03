package simulacoes;

import ambiente.AreaDeJogo;
import excecoes.MovimentoInvalidoException;
import io.ConsoleReceptor;
import io.ConsoleVisualizador;
import principal.SetupUtils;
import robos.RoboNormal; 

public class SimulacaoBasica extends Simulacao {
    private final RoboNormal robo;
    private final ConsoleReceptor receptor;

    
    public SimulacaoBasica(RoboNormal robo, ConsoleReceptor receptor, ConsoleVisualizador visualizador) {
        super(visualizador, robo);
        this.robo = robo;
        this.receptor = receptor;
    }
    
    @Override
    public AreaDeJogo configurarAreaDeJogo() {
        AreaDeJogo novaArea = SetupUtils.configurarAreaDeJogo(receptor, visualizador); 
        super.setArea(novaArea); 
        return novaArea;
    }

    @Override
    public void iniciarSimulacao() {
        visualizador.imprimirPosicao(robo.getX(), robo.getY(), robo.getCor());

        do { 
            visualizador.mover();
            String mover = receptor.mover();

            try {
                int movimentoInt = Integer.parseInt(mover); 
                robo.mover(movimentoInt);
    
            } catch(NumberFormatException e) {
                try {
                    robo.mover(mover);
                } catch(MovimentoInvalidoException ex) {
                    visualizador.imprimirErroGenerico(ex.getMessage());
                }
            } catch(MovimentoInvalidoException e) {
                visualizador.imprimirErroGenerico(e.getMessage());
            }

            if (robo.verificarEcontroAlimento(super.area)) { 
                visualizador.imprimirAchouAlimento(robo.getCor());
            }

            visualizador.imprimirMatriz(robo, super.area, super.area.getObstaculos()); 

            try {
                Thread.sleep(1500); 
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } while (!robo.isAchouAlimento());

        super.imprimirResumo();
    }
}