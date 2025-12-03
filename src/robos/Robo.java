package robos;

import ambiente.AreaDeJogo;
import ambiente.Coordenada; 
import entidades.Alimento;
import excecoes.MovimentoInvalidoException;
import io.IVisualizador;

public abstract class Robo {
    protected String cor;
    private Coordenada posicao; 
    private Coordenada posicaoAnterior;   
    protected int jogadasValidas;
    protected int jogadasInvalidas;
    private boolean achouAlimento;
    protected boolean explodido; 

    private final IVisualizador visualizador; 

    public Robo(String cor, IVisualizador visualizador) {
        this.cor = cor;
        this.posicao = new Coordenada(0, 0); 
        this.jogadasValidas = 0; 
        this.jogadasInvalidas = 0;
        this.achouAlimento = false;
        this.visualizador = visualizador;
        this.posicaoAnterior = new Coordenada(0, 0); 
        this.explodido = false;
    }

    public String getCor() {
        return cor;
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

    public int getJogadasValidas() {
        return jogadasValidas;
    }

    public int getJogadasInvalidas() {
        return jogadasInvalidas;
    }

    public boolean isAchouAlimento() {
        return achouAlimento;
    }

    public boolean isExplodido() {
        return explodido;
    }

    public void setAchouAlimento(boolean achouAlimento) {
        this.achouAlimento = achouAlimento;
    }

    public void mover(Direcao direcao) throws MovimentoInvalidoException {
        this.posicaoAnterior = this.posicao; 
        
        int novoX = this.posicao.getX() + direcao.getDeltaX();
        int novoY = this.posicao.getY() + direcao.getDeltaY();
        
        if (!AreaDeJogo.isCoordenadaValida(novoX, novoY)) {
            jogadasInvalidas++;
            visualizador.imprimirMovimentoInvalido(cor, MovimentoInvalidoException.FORA_DA_AREA);
            throw new MovimentoInvalidoException(direcao.getNome(), MovimentoInvalidoException.FORA_DA_AREA); 
        }

        this.posicao = new Coordenada(novoX, novoY);
        jogadasValidas++;
        
        visualizador.imprimirPosicao(this.posicao.getX(), this.posicao.getY(), this.cor);
    }
    
    public void mover(int numero) throws MovimentoInvalidoException {
        Direcao direcao = Direcao.fromInt(numero);
        if (direcao == null) {
             throw new MovimentoInvalidoException(String.valueOf(numero), MovimentoInvalidoException.COMANDO_DESCONHECIDO);
        }
        mover(direcao);
    }

    public void mover(String nome) throws MovimentoInvalidoException {
        Direcao direcao = Direcao.fromString(nome);
        if (direcao == null) {
             throw new MovimentoInvalidoException(nome, MovimentoInvalidoException.COMANDO_DESCONHECIDO);
        }
        mover(direcao);
    }
    
    public void voltarPosicaoAnterior() {
        this.posicao = this.posicaoAnterior;
    }

    public void explodirRobo() {
        this.explodido = true;
        visualizador.imprimirExplodiu(this.cor);
    }
    
    public boolean verificarEcontroAlimento(AreaDeJogo area) {
        Alimento alimento = area.getAlimento();
        
        if (alimento.getPosicao().equals(this.posicao)) { 
            setAchouAlimento(true);
            return true;
        }
        return false;
    }
    
    public abstract void moverAleatorio() throws MovimentoInvalidoException;
}