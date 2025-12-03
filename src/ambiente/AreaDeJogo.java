package ambiente;

import entidades.Alimento;
import excecoes.CoordenadaInvalidaException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import obstaculos.Obstaculo;

public class AreaDeJogo {
    private static final int TAMANHO_AREA = 4;
    
    private final Alimento alimento;
    private final ArrayList<Obstaculo> obstaculos;
    
    public AreaDeJogo(Alimento alimento) {
        this.alimento = alimento;
        this.obstaculos = new ArrayList<>();
    }

    public AreaDeJogo(int xAlimento, int yAlimento) throws CoordenadaInvalidaException {
        this(new Alimento(xAlimento, yAlimento));
    }

    public AreaDeJogo(Alimento alimento, ArrayList<Obstaculo> obstaculos) {
        this(alimento);
        if (obstaculos != null) {
            this.obstaculos.addAll(obstaculos);
        }
    }

    public static int getTAMANHO_AREA() {
        return TAMANHO_AREA;
    }

    public static boolean isCoordenadaValida(int x, int y) {
        return x >= 0 && x < TAMANHO_AREA && y >= 0 && y < TAMANHO_AREA;
    }

    public static void validarCoordenada(int x, int y) throws CoordenadaInvalidaException {
        if (!isCoordenadaValida(x, y)) {
            throw new CoordenadaInvalidaException(x, y);
        }
    }
    
    public Alimento getAlimento() {
        return alimento;
    }

    public List<Obstaculo> getObstaculos() {
        return Collections.unmodifiableList(obstaculos); 
    }
    
    public void removerObstaculo(Obstaculo obs) {
        this.obstaculos.remove(obs);
    }

    public boolean isPosicaoOcupada(Coordenada p) {
        if (p.equals(alimento.getPosicao())) {
            return true;
        }

        for (Obstaculo obs : obstaculos) {
            if (p.equals(obs.getPosicao())) {
                return true;
            }
        }
        return false;
    }
    
    public Obstaculo getObstaculoNaPosicao(Coordenada p) {
        for (Obstaculo obs : obstaculos) {
            if (p.equals(obs.getPosicao())) {
                return obs;
            }
        }
        return null;
    }

    public Obstaculo getObstaculoNaPosicao(int x, int y) {
        Coordenada p = new Coordenada(x, y);

        return getObstaculoNaPosicao(p); 
    }

    public static boolean existeObstaculoNaPosicao(int x, int y, List<Obstaculo> obstaculos) {
        Coordenada p = new Coordenada(x, y);
        for (Obstaculo obs : obstaculos) {
            if (p.equals(obs.getPosicao())) {
                return true;
            }
        }
        return false;
    }
}