package robos;

import excecoes.MovimentoInvalidoException;
import io.IVisualizador;
import java.util.Random;

public class RoboNormal extends Robo {

    private final Random random;

    public RoboNormal(String cor, IVisualizador visualizador) {
        super(cor, visualizador);
        this.random = new Random();
    }

    @Override
    public void moverAleatorio() throws MovimentoInvalidoException {
        int numeroAleatorio = random.nextInt(1, 5); 
        
        Direcao direcao = Direcao.fromInt(numeroAleatorio);
        
        super.mover(direcao); 
    }
}