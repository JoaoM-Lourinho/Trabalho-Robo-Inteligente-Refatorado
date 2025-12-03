package robos;

import excecoes.MovimentoInvalidoException;
import io.IVisualizador;
import java.util.Random;

public class RoboInteligente extends Robo {
    private String ultimoMovimentoInvalido = null;
    private final Random random;

    public RoboInteligente(String cor, IVisualizador visualizador) {
        super(cor, visualizador);
        this.random = new Random();
    }

    @Override
    public void mover(Direcao direcao) throws MovimentoInvalidoException {
        try {
            super.mover(direcao); 

            if (direcao.getNome().equals(this.ultimoMovimentoInvalido)) {
                this.ultimoMovimentoInvalido = null;
            }

        } catch(MovimentoInvalidoException e) {

            if(e.getTipoErro().equals(MovimentoInvalidoException.FORA_DA_AREA)) { 
                this.ultimoMovimentoInvalido = direcao.getNome();
            }
            
            throw e;
        }
    }

    @Override
    public void moverAleatorio() { 
        Direcao direcaoEscolhida;
        Direcao[] todasDirecoes = Direcao.values(); 

        while (true) {
            int index = random.nextInt(todasDirecoes.length);
            direcaoEscolhida = todasDirecoes[index];

            if (direcaoEscolhida.getNome().equals(this.ultimoMovimentoInvalido)) {
                continue; 
            }

            try {
                super.mover(direcaoEscolhida); 
                return; 
            } catch (MovimentoInvalidoException e) {
                if(e.getTipoErro().equals(MovimentoInvalidoException.FORA_DA_AREA)) {
                    this.ultimoMovimentoInvalido = direcaoEscolhida.getNome();
                }
            }
        }
    }
}