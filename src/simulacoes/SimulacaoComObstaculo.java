package simulacoes;

import ambiente.*;
import excecoes.*;
import io.*;
import java.util.ArrayList;
import obstaculos.*;
import robos.*;
import principal.SetupUtils;

public class SimulacaoComObstaculo extends Simulacao { 
    private final RoboNormal roboNormal;
    private final RoboInteligente roboInteligente;
    private final ConsoleReceptor receptor;
    private final ConsoleVisualizador visualizador; 

    public SimulacaoComObstaculo(RoboNormal r1, RoboInteligente r2, ConsoleReceptor rec, ConsoleVisualizador vis) {
        super(vis, r1, r2); 
        this.roboNormal = r1;
        this.roboInteligente = r2;
        this.receptor = rec;
        this.visualizador = vis;
    }

    @Override
    public AreaDeJogo configurarAreaDeJogo() { 
        AreaDeJogo areaComAlimento = SetupUtils.configurarAreaDeJogo(receptor, visualizador);
        if (areaComAlimento == null) {
        return null;
        }

        ConfiguradorDeObstaculos configurador = new ConfiguradorDeObstaculos(visualizador, receptor);
        ArrayList<Obstaculo> obstaculos = configurador.configurar(areaComAlimento.getAlimento());

        AreaDeJogo areaFinal = new AreaDeJogo(areaComAlimento.getAlimento(), obstaculos);
        super.setArea(areaFinal);
        return areaFinal;
    }

    @Override
    public void iniciarSimulacao() {
        visualizador.imprimirPosicao(roboNormal.getX(), roboNormal.getY(), roboNormal.getCor());
        visualizador.imprimirPosicao(roboInteligente.getX(), roboInteligente.getY(), roboInteligente.getCor());

        visualizador.imprimirConjuntoCaracteres();

    while (true) {

        processarTurno(roboNormal);

        processarTurno(roboInteligente);

        visualizador.imprimirMatriz(roboNormal, roboInteligente, super.area, super.area.getObstaculos());
    
        if (roboNormal.isAchouAlimento() || roboInteligente.isAchouAlimento()) {
            break;
        }

        if (roboNormal.isExplodido() && roboInteligente.isExplodido()) {
            visualizador.imprimirEncerrarSemAlimento();
            break;
        } 

        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    super.imprimirResumo();
    }

    private void processarTurno(Robo robo) {
        if (robo.isAchouAlimento() || robo.isExplodido()) {
            return;
        }

        try {
            robo.moverAleatorio(); 
        } catch (MovimentoInvalidoException e) {
            visualizador.imprimirMovimentoInvalido(robo.getCor(), e.getMessage());
        }

        Obstaculo obstaculoEncontrado = super.area.getObstaculoNaPosicao(robo.getX(), robo.getY());

        if (obstaculoEncontrado != null) {

            obstaculoEncontrado.bater(robo);
 
            visualizador.imprimirBateuEmObstaculo(robo.getCor(), obstaculoEncontrado.getId());

            if (obstaculoEncontrado.deveSerRemovido()) {
                super.area.removerObstaculo(obstaculoEncontrado); 
            }
        }

        if (robo.verificarEcontroAlimento(super.area)) {
            visualizador.imprimirAchouAlimento(robo.getCor());
        }
    }
}