package simulacoes;

import ambiente.AreaDeJogo;
import io.ConsoleVisualizador;
import robos.Robo;

public abstract class Simulacao {
    protected final ConsoleVisualizador visualizador;
    protected final Robo[] robos; 
    protected AreaDeJogo area;

    public Simulacao(ConsoleVisualizador visualizador, Robo... robos) {
        this.visualizador = visualizador;
        this.robos = robos;
        this.area = null;
    }

    public abstract AreaDeJogo configurarAreaDeJogo(); 

    public void setArea(AreaDeJogo area) {
        this.area = area;
    }

    protected void imprimirResumo() { 
        visualizador.imprimirConjuntoCaracteres();
        for (Robo r : robos) {
            visualizador.imprimirJogadasValidas(r.getCor(), r.getJogadasValidas());
            visualizador.imprimirJogadasInvalidas(r.getCor(), r.getJogadasInvalidas());
            if (r.isExplodido()) {
                visualizador.imprimirExplodiu(r.getCor());
            }
        }
    }

    public abstract void iniciarSimulacao();
}