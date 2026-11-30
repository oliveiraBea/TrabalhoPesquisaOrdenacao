package experimento;

import excecoes.ArquivoException;

import java.nio.file.Path;

public abstract class Experimento {

    private static final int REPETICOES = 5;
    private static final double NANOS_POR_MILISSEGUNDO = 1_000_000.0;

    private final String nomeMetodo;
    private final String prefixoArquivoSaida;

    protected Experimento(String nomeMetodo, String prefixoArquivoSaida) {
        this.nomeMetodo = nomeMetodo;
        this.prefixoArquivoSaida = prefixoArquivoSaida;
    }

    public double medirTempoMedio(Path arquivoEntrada, Path arquivoSaida) throws ArquivoException {
        long inicio = System.nanoTime();
        for (int i = 0; i < REPETICOES; i++) {
            executarUmaVez(arquivoEntrada, arquivoSaida);
        }
        long fim = System.nanoTime();
        return (fim - inicio) / NANOS_POR_MILISSEGUNDO / REPETICOES;
    }

    protected abstract void executarUmaVez(Path arquivoEntrada, Path arquivoSaida) throws ArquivoException;

    public String nomeArquivoSaida(String identificadorEntrada) {
        return prefixoArquivoSaida + identificadorEntrada + ".txt";
    }

    public String getNomeMetodo() {
        return nomeMetodo;
    }
}
