package obstaculos;

import ambiente.Coordenada; 
import java.util.Objects;
import robos.Robo;

public abstract class Obstaculo {
    protected String id;
    private final Coordenada posicao; 

    public Obstaculo(String id, int x, int y) {
        this.id = id;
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
    
    public String getId() { 
        return id; 
    }
    
    public abstract void bater(Robo robo);

    public abstract boolean deveSerRemovido();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Obstaculo obstaculo = (Obstaculo) o;
        return Objects.equals(posicao, obstaculo.posicao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(posicao);
    }
}