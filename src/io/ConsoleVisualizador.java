package io;

import ambiente.AreaDeJogo;
import excecoes.CoordenadaInvalidaException;
import java.util.List;
import obstaculos.Obstaculo;
import robos.Robo;

public class ConsoleVisualizador implements IVisualizador {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_CINZA = "\u001B[90m";
    public static final String ANSI_VERDE_BRILHANTE = "\u001B[1;32m";
    public static final String ANSI_AZUL_BRILHANTE = "\u001B[1;34m";
    public static final String ANSI_VERMELHO_BRILHANTE = "\u001B[1;31m";
    public static final String ANSI_AMARELO_BRILHANTE = "\u001B[1;33m";
    public static final String ANSI_PRETO_FUNDO_CINZA = "\u001B[47;30m";
    
    public static final String REPRESENTACAO_ALIMENTO = ANSI_VERDE_BRILHANTE + "F" + ANSI_RESET;
    public static final String REPRESENTACAO_BOMBA = ANSI_VERMELHO_BRILHANTE + "B" + ANSI_RESET;
    public static final String REPRESENTACAO_ROCHA = ANSI_AMARELO_BRILHANTE + "R" + ANSI_RESET;
    public static final String REPRESENTACAO_VAZIO = ANSI_PRETO_FUNDO_CINZA + " " + ANSI_RESET;

    
    public String getRepresentacaoAlimento() {
        return REPRESENTACAO_ALIMENTO;
    }
    
    public String getRepresentacaoRobo(Robo robo) {
        return robo.getCor().equals("azul") ? ANSI_AZUL_BRILHANTE + "A" + ANSI_RESET : ANSI_VERMELHO_BRILHANTE + "V" + ANSI_RESET;
    }

    private void imprimirMatriz(String[][] matriz) {
        for (String[] matriz1 : matriz) {
            System.out.print(ANSI_CINZA + "| " + ANSI_RESET);
            for (String matriz11 : matriz1) {
                System.out.print(matriz11 + " " + ANSI_CINZA + "|" + ANSI_RESET + " ");
            }
            System.out.println();
        }
    }

    private String[][] inicializarMatriz(int tamanho, int xAlimento, int yAlimento, List<Obstaculo> obstaculos) {
        String[][] matriz = new String[tamanho][tamanho];

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                matriz[i][j] = REPRESENTACAO_VAZIO;
            }
        }

        matriz[yAlimento][xAlimento] = REPRESENTACAO_ALIMENTO;

        if (obstaculos != null) {
             for (Obstaculo obs : obstaculos) {
                matriz[obs.getY()][obs.getX()] = obs.getId().equals("B") ? REPRESENTACAO_BOMBA : REPRESENTACAO_ROCHA;
            }
        }
       
        return matriz;
    }
    
    private void colocarRoboNaMatriz(String[][] matriz, Robo robo, String representacao) {
        if (!robo.isExplodido()) {
            matriz[robo.getY()][robo.getX()] = representacao;
        }
    }

    public void imprimirJogadasValidas(String corRobo, int jogadas) {
        System.out.println(ANSI_AZUL_BRILHANTE + "Robô " + corRobo.toUpperCase() + ": Jogadas Válidas: " + jogadas + ANSI_RESET);
    }

    public void imprimirJogadasInvalidas(String corRobo, int jogadas) {
        System.out.println(ANSI_VERMELHO_BRILHANTE + "Robô " + corRobo.toUpperCase() + ": Jogadas Inválidas: " + jogadas + ANSI_RESET);
    }

    public static void imprimirErroCoordenadaInvalida(CoordenadaInvalidaException e) {
        System.err.println(ANSI_VERMELHO_BRILHANTE + "Erro de Coordenada: " + e.getMessage() + ANSI_RESET);
    }

    public static void imprimirErroInputInvalido() {
        System.err.println(ANSI_VERMELHO_BRILHANTE + "Entrada inválida. Por favor, digite um número inteiro." + ANSI_RESET);
    }

    public static void imprimirTipoObstaculoInvalido() {
        System.err.println(ANSI_VERMELHO_BRILHANTE + "Tipo de obstáculo inválido. Use 'R' para Rocha ou 'B' para Bomba." + ANSI_RESET);
    }
    
    
    @Override
    public void boasVindas() {
        System.out.println("\n" + ANSI_AZUL_BRILHANTE + "========================================" + ANSI_RESET);
        System.out.println(ANSI_AZUL_BRILHANTE + "||" + ANSI_RESET + "  Bem-vindo à Simulação de Robôs!   " + ANSI_AZUL_BRILHANTE + "||" + ANSI_RESET);
        System.out.println(ANSI_AZUL_BRILHANTE + "========================================" + ANSI_RESET + "\n");
    }

    @Override
    public void encerrarProgramaSemFruta() {
        System.out.println(ANSI_VERMELHO_BRILHANTE + "\nCoordenadas do Alimento Inválidas. O programa será encerrado." + ANSI_RESET);
    }

    public void imprimirEncerrarSemAlimento() {
        System.out.println("--------------------------------------------------");
        System.out.println("               FIM DA SIMULAÇÃO!                  ");
        System.out.println("--------------------------------------------------");
        System.out.println("⚠️ Ambos os robôs foram destruídos. O alimento não foi encontrado.");
        System.out.println("A simulação encerrou sem sucesso.");
    }
    
    @Override
    public void imprimirConjuntoCaracteres() {
        System.out.println(ANSI_AZUL_BRILHANTE + "\n--- Legenda ---" + ANSI_RESET);
        System.out.println(ANSI_VERDE_BRILHANTE + "F" + ANSI_RESET + " = Fruta/Alimento");
        System.out.println(ANSI_AZUL_BRILHANTE + "A" + ANSI_RESET + " = Robô Azul");
        System.out.println(ANSI_VERMELHO_BRILHANTE + "V" + ANSI_RESET + " = Robô Vermelho");
        System.out.println(REPRESENTACAO_ROCHA + " = Rocha (Recua o robô)");
        System.out.println(REPRESENTACAO_BOMBA + " = Bomba (Explode o robô e é removida)");
        System.out.println(ANSI_PRETO_FUNDO_CINZA + " " + ANSI_RESET + " = Posição Vazia");
        System.out.println(ANSI_AZUL_BRILHANTE + "---------------" + ANSI_RESET);
    }

    @Override
    public void mover() {
        System.out.print(ANSI_AZUL_BRILHANTE + "Digite a direção (1=UP, 2=DOWN, 3=RIGHT, 4=LEFT ou nome): " + ANSI_RESET);
    }

    @Override
    public void imprimirErroGenerico(String mensagem) {
        System.err.println(ANSI_VERMELHO_BRILHANTE + "Erro: " + mensagem + ANSI_RESET);
    }

    public void imprimirMatriz(Robo robo, AreaDeJogo area, List<Obstaculo> obstaculos) {
        int tamanho = AreaDeJogo.getTAMANHO_AREA();
        int xAlimento = area.getAlimento().getX();
        int yAlimento = area.getAlimento().getY();
        
        String[][] matriz = inicializarMatriz(tamanho, xAlimento, yAlimento, obstaculos);

        if (robo != null) colocarRoboNaMatriz(matriz, robo, getRepresentacaoRobo(robo));

        imprimirMatriz(matriz);
    }

    public void imprimirMatriz(Robo robo1, Robo robo2, AreaDeJogo area, List<Obstaculo> obstaculos) {
        int tamanho = AreaDeJogo.getTAMANHO_AREA();
        int xAlimento = area.getAlimento().getX();
        int yAlimento = area.getAlimento().getY();
        
        String[][] matriz = inicializarMatriz(tamanho, xAlimento, yAlimento, obstaculos);

        Robo primeiroRobo = robo1.isAchouAlimento() ? robo2 : robo1;
        Robo segundoRobo = robo1.isAchouAlimento() ? robo1 : robo2;
        
        if (primeiroRobo != null) colocarRoboNaMatriz(matriz, primeiroRobo, getRepresentacaoRobo(primeiroRobo));
        if (segundoRobo != null) colocarRoboNaMatriz(matriz, segundoRobo, getRepresentacaoRobo(segundoRobo));
        
        imprimirMatriz(matriz);
    }

    @Override
    public void imprimirMatriz(Robo robo, List<Obstaculo> obstaculos) {
    }

    @Override
    public void imprimirMatriz(Robo robo1, Robo robo2, List<Obstaculo> obstaculos) {
    }
    
    @Override
    public void imprimirPosicao(int x, int y, String cor) {
        System.out.println(ANSI_AZUL_BRILHANTE + "\nO Robô " + cor.toUpperCase() + " moveu para (" + x + ", " + y + ")" + ANSI_RESET);
    }

    @Override
    public void imprimirAchouAlimento(String corRobo) {
        System.out.println(ANSI_VERDE_BRILHANTE + "\nO Robô " + corRobo.toUpperCase() + " achou o alimento!" + ANSI_RESET);
    }

    @Override
    public void imprimirExplodiu(String corRobo) {
        System.out.println(ANSI_VERMELHO_BRILHANTE + "O Robô " + corRobo.toUpperCase() + " explodiu e saiu da simulação!" + ANSI_RESET);
    }

    @Override
    public void imprimirMovimentoInvalido(String corRobo, String tipoErro) {
    }

    @Override
    public void imprimirBateuEmObstaculo(String corRobo, String idObstaculo) {
        String representacaoObstaculo = idObstaculo.equals("B") ? "Bomba" : "Rocha";
        System.out.println(ANSI_VERMELHO_BRILHANTE + "O Robô " + corRobo.toUpperCase() + " bateu no obstáculo " + idObstaculo + " (" + representacaoObstaculo + ")." + ANSI_RESET);
    }
    
    @Override
    public void solicitarPosicaoXDoAlimento() {
        System.out.print(ANSI_AZUL_BRILHANTE + "Digite a posição X do alimento (0 a " + (AreaDeJogo.getTAMANHO_AREA() - 1) + "): " + ANSI_RESET);
    }

    @Override
    public void solicitarPosicaoYDoAlimento() {
        System.out.print(ANSI_AZUL_BRILHANTE + "Digite a posição Y do alimento (0 a " + (AreaDeJogo.getTAMANHO_AREA() - 1) + "): " + ANSI_RESET);
    }
    
    @Override
    public void solicitarNumObstaculos() {
        System.out.print(ANSI_AMARELO_BRILHANTE + "Quantos obstáculos deseja adicionar? (0 a " + (AreaDeJogo.getTAMANHO_AREA() * AreaDeJogo.getTAMANHO_AREA() - 1) + "): " + ANSI_RESET);
    }

    @Override
    public void solicitarTipoObstaculo(int numero) {
        System.out.print(ANSI_AMARELO_BRILHANTE + "Digite o tipo do obstáculo " + numero + " ('R' para Rocha, 'B' para Bomba): " + ANSI_RESET);
    }

    @Override
    public void solicitarPosicaoXDoObstaculo(String tipo) {
        System.out.print(ANSI_AMARELO_BRILHANTE + "Digite a posição X do " + tipo + " (0 a " + (AreaDeJogo.getTAMANHO_AREA() - 1) + "): " + ANSI_RESET);
    }

    @Override
    public void solicitarPosicaoYDoObstaculo(String tipo) {
        System.out.print(ANSI_AMARELO_BRILHANTE + "Digite a posição Y do " + tipo + " (0 a " + (AreaDeJogo.getTAMANHO_AREA() - 1) + "): " + ANSI_RESET);
    }
}