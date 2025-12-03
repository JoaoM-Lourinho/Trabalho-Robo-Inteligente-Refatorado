package io;

import excecoes.CoordenadaInvalidaException;

public interface IVisualizador {
    
    void boasVindas();
    void encerrarProgramaSemFruta();
    void imprimirConjuntoCaracteres();
    void mover();
    void imprimirErroGenerico(String mensagem);
    
    void imprimirMatriz(robos.Robo robo, java.util.List<obstaculos.Obstaculo> obstaculos);
    void imprimirMatriz(robos.Robo robo1, robos.Robo robo2, java.util.List<obstaculos.Obstaculo> obstaculos);
    void imprimirPosicao(int x, int y, String cor);
    void imprimirAchouAlimento(String corRobo);
    void imprimirExplodiu(String corRobo);
    void imprimirMovimentoInvalido(String corRobo, String tipoErro);
    void imprimirBateuEmObstaculo(String corRobo, String idObstaculo);

    void solicitarPosicaoXDoAlimento();
    void solicitarPosicaoYDoAlimento();
    void solicitarNumObstaculos();
    void solicitarTipoObstaculo(int numero);
    void solicitarPosicaoXDoObstaculo(String tipo);
    void solicitarPosicaoYDoObstaculo(String tipo);
    
    static void imprimirErroCoordenadaInvalida(CoordenadaInvalidaException e) {}
    static void imprimirErroInputInvalido() {}
    static void imprimirTipoObstaculoInvalido() {}
}