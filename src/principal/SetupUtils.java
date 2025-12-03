package principal;

import ambiente.AreaDeJogo;
import excecoes.CoordenadaInvalidaException;
import io.ConsoleReceptor;
import io.IVisualizador; 

public class SetupUtils {
    public static AreaDeJogo configurarAreaDeJogo(ConsoleReceptor receptor, IVisualizador visualizador) {
        visualizador.solicitarPosicaoXDoAlimento();
        int xAlimento = receptor.determinarPosicaoX();
    
        visualizador.solicitarPosicaoYDoAlimento();
        int yAlimento = receptor.determinarPosicaoY();

        try {
            return new AreaDeJogo(xAlimento, yAlimento); 
        } catch (CoordenadaInvalidaException e) {
            io.ConsoleVisualizador.imprimirErroCoordenadaInvalida(e);
            return null;
        }
    }
}