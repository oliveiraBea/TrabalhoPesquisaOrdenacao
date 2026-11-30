package experimento;

public class ResultadoTempo {

    private final String nomeMetodo;
    private final String arquivoEntrada;
    private final double tempoMedioMs;

    public ResultadoTempo(String nomeMetodo, String arquivoEntrada, double tempoMedioMs) {
        this.nomeMetodo = nomeMetodo;
        this.arquivoEntrada = arquivoEntrada;
        this.tempoMedioMs = tempoMedioMs;
    }

    public String getNomeMetodo() {
        return nomeMetodo;
    }

    public String getArquivoEntrada() {
        return arquivoEntrada;
    }

    public double getTempoMedioMs() {
        return tempoMedioMs;
    }
}
