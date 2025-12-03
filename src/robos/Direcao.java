package robos;

import java.util.HashMap;
import java.util.Map;

public enum Direcao {
    UP(1, "up", 0, 1), 
    DOWN(2, "down", 0, -1), 
    RIGHT(3, "right", 1, 0), 
    LEFT(4, "left", -1, 0);

    private final int codigo; 
    private final String nome;
    private final int deltaX;
    private final int deltaY;

    private static final Map<String, Direcao> MAPA_NOMES = new HashMap<>();
    private static final Map<Integer, Direcao> MAPA_CODIGOS = new HashMap<>();

    static { // Bloco estático para popular os mapas
        for (Direcao d : Direcao.values()) {
            MAPA_NOMES.put(d.nome.toLowerCase(), d);
            MAPA_CODIGOS.put(d.codigo, d);
        }
    }

    Direcao(int codigo, String nome, int deltaX, int deltaY) {
        this.codigo = codigo;
        this.nome = nome;
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }

    public static Direcao fromString(String nome) {
        return MAPA_NOMES.get(nome.toLowerCase()); 
    }
    
    public static Direcao fromInt(int codigo) {
        return MAPA_CODIGOS.get(codigo);
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getDeltaX() {
        return deltaX;
    }
    
    public int getDeltaY() {
        return deltaY;
    }
}