package excecoes;

public class MovimentoInvalidoException extends Exception {
    
    public static final String COMANDO_DESCONHECIDO = "COMANDO_DESCONHECIDO";
    public static final String FORA_DA_AREA = "FORA_DA_AREA";

    private final String tipoErro;
    private final String movimento;

    public MovimentoInvalidoException(String movimento, String tipoErro) {
        super("Movimento inválido: " + movimento + " (Tipo: " + tipoErro + ")"); 
        this.movimento = movimento;
        this.tipoErro = tipoErro;
    }
    
    public MovimentoInvalidoException(String comandoDesconhecido) {
        this(comandoDesconhecido, COMANDO_DESCONHECIDO);
    }

    public String getTipoErro() {
        return tipoErro;
    }

    public String getMovimento() {
        return movimento;
    }
}