package entidades;

import ambiente.AreaDeJogo;
import ambiente.Coordenada; 
import excecoes.CoordenadaInvalidaException;
import io.IVisualizador; 
import java.util.Objects;

public class Alimento {
    private final Coordenada posicao; 

    public Alimento(int x, int y) throws CoordenadaInvalidaException {
        if(!AreaDeJogo.isCoordenadaValida(x, y)) {
            throw new CoordenadaInvalidaException(x, y); 
        }
        this.posicao = new Coordenada(x, y);
    }

    public int getX() {
        return posicao.getX();
    }

    public int getY() {
        return posicao.getY();
    }
    
    public Coordenada getPosicao() {
        return posicao;
    }

    public String getRepresentacao(IVisualizador visualizador) { 
        if (visualizador instanceof io.ConsoleVisualizador consoleVisualizador) {
            return consoleVisualizador.getRepresentacaoAlimento();
        }
        return "F";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Alimento alimento = (Alimento) o;
        return Objects.equals(posicao, alimento.posicao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(posicao);
    }
}