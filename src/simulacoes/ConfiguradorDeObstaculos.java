package simulacoes;

import ambiente.AreaDeJogo;
import entidades.Alimento;
import excecoes.CoordenadaInvalidaException;
import excecoes.PosicaoOcupadaException;
import io.ConsoleReceptor;
import io.ConsoleVisualizador;
import java.util.ArrayList;
import obstaculos.Bomba;
import obstaculos.Obstaculo;
import obstaculos.Rocha;

public class ConfiguradorDeObstaculos {
    private final ConsoleVisualizador visualizador;
    private final ConsoleReceptor receptor;

    public ConfiguradorDeObstaculos(ConsoleVisualizador visualizador, ConsoleReceptor receptor) {
        this.visualizador = visualizador;
        this.receptor = receptor;
    }

    /**
     * Configura e retorna a lista de Obstáculos, interage com o usuário para obter a entrada.
     * @param alimento O Alimento presente na área de jogo (para checagem de posição).
     * @return Uma lista de Obstáculos válidos.
     */
    public ArrayList<Obstaculo> configurar(Alimento alimento) {
        ArrayList<Obstaculo> obstaculos = new ArrayList<>();

        visualizador.solicitarNumObstaculos();
        int numObstaculos = receptor.determinarNumeroObstaculos();

        for (int i = 1; i <= numObstaculos; i++) {
            Obstaculo novoObstaculo = solicitarEValidarObstaculo(i, alimento, obstaculos);
            if (novoObstaculo != null) {
                obstaculos.add(novoObstaculo);
            }
        }
        
        return obstaculos;
    }

    /**
     * Solicita e valida um único obstáculo, encapsulando o loop de validação de posição.
     * @return Um Obstaculo válido ou null se a criação falhar (o que não deve acontecer aqui).
     */
    private Obstaculo solicitarEValidarObstaculo(int numeroObstaculo, Alimento alimento, ArrayList<Obstaculo> obstaculosExistentes) {
        String tipo = "";
        int x = -1, y = -1;
        boolean posicaoValida = false;
        
        while (!posicaoValida) {
            
            // 1. Receber e validar Tipo
            visualizador.solicitarTipoObstaculo(numeroObstaculo);
            tipo = receptor.receberTipoObstaculo().toUpperCase().trim();
            if (!tipo.equals("R") && !tipo.equals("B")) {
                ConsoleVisualizador.imprimirTipoObstaculoInvalido();
                continue; 
            }

            // 2. Receber Posição
            String nomeTipo = tipo.equals("R") ? "Rocha" : "Bomba";
            visualizador.solicitarPosicaoXDoObstaculo(nomeTipo);
            x = receptor.determinarPosicaoX();
            visualizador.solicitarPosicaoYDoObstaculo(nomeTipo);
            y = receptor.determinarPosicaoY();
            
            // 3. Validar Posição
            try {
                validarPosicao(x, y, alimento, obstaculosExistentes);
                posicaoValida = true;
            } catch (CoordenadaInvalidaException e) {
                ConsoleVisualizador.imprimirErroCoordenadaInvalida(e);
            } catch (PosicaoOcupadaException e) {
                visualizador.imprimirErroGenerico(e.getMessage());
            }
        }
        
        // 4. Criar e retornar o objeto
        return criarObstaculo(tipo, x, y);
    }
    
    /**
     * Valida se a posição é válida (limites, ocupação pelo alimento ou outro obstáculo).
     */
    private void validarPosicao(int x, int y, Alimento alimento, ArrayList<Obstaculo> obstaculosExistentes) throws CoordenadaInvalidaException, PosicaoOcupadaException {
        AreaDeJogo.validarCoordenada(x, y); 

        if (x == alimento.getX() && y == alimento.getY()) {
            throw new PosicaoOcupadaException("o Alimento");
        }
        
        if (obstaculosExistentes.stream().anyMatch(obs -> obs.getX() == x && obs.getY() == y)) {
            throw new PosicaoOcupadaException("outro Obstáculo");
        }
    }
    
    private Obstaculo criarObstaculo(String tipo, int x, int y) {
         if (tipo.equals("R")) {
             return new Rocha(x, y);
         } else if (tipo.equals("B")) {
             return new Bomba(x, y);
         }
        return null;
    }
}