package app;

import arquivo.EscritorArquivo;
import arquivo.LeitorArquivo;
import excecoes.ArquivoException;
import experimento.Experimento;
import experimento.ExperimentoOrdenacao;
import experimento.ExperimentoPesquisa;
import experimento.ResultadoTempo;
import ordenacao.HeapSort;
import ordenacao.QuickSort;
import ordenacao.QuickSortInsercao;
import pesquisa.ArvoreABB;
import pesquisa.ArvoreAVL;
import pesquisa.HashingEncadeado;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {

    private static final Path PASTA_ENTRADA = Path.of("arquivos", "entrada");
    private static final Path PASTA_SAIDA = Path.of("arquivos", "saida");
    private static final String ARQUIVO_NOMES = "nomes.txt";
    private static final int[] TAMANHOS = {1000, 5000, 10000, 50000};
    private static final String[] TIPOS = {"alea", "inv", "ord"};

    private static final long TAMANHO_PILHA = 1024L * 1024L * 1024L;

    public static void main(String[] args) throws InterruptedException {
        Thread execucao = new Thread(null, Main::executar, "experimentos", TAMANHO_PILHA);
        execucao.start();
        execucao.join();
    }

    private static void executar() {
        try {
            ArrayList<ResultadoTempo> resultados = rodarExperimentos();
            mostrarTabela(resultados);
        } catch (ArquivoException e) {
            System.err.println("ERRO: " + e.getMessage());
            System.exit(1);
        }
    }

    private static ArrayList<ResultadoTempo> rodarExperimentos() throws ArquivoException {
        criarPastaSaida();

        LeitorArquivo leitor = new LeitorArquivo();
        EscritorArquivo escritor = new EscritorArquivo();
        ArrayList<String> nomes = leitor.lerNomes(PASTA_ENTRADA.resolve(ARQUIVO_NOMES));

        ArrayList<Experimento> experimentos = new ArrayList<>();
        experimentos.add(new ExperimentoOrdenacao("Heapsort", "heap", new HeapSort(), leitor, escritor));
        experimentos.add(new ExperimentoOrdenacao("Quicksort", "quick", new QuickSort(), leitor, escritor));
        experimentos.add(new ExperimentoOrdenacao("Quicksort + Inserção", "QuickIns", new QuickSortInsercao(), leitor, escritor));
        experimentos.add(new ExperimentoPesquisa("ABB", "ABB", new ArvoreABB(), nomes, leitor, escritor));
        experimentos.add(new ExperimentoPesquisa("AVL", "AVL", new ArvoreAVL(), nomes, leitor, escritor));
        experimentos.add(new ExperimentoPesquisa("Hashing Encadeado", "Hash", new HashingEncadeado(), nomes, leitor, escritor));

        ArrayList<ResultadoTempo> resultados = new ArrayList<>();
        for (Experimento experimento : experimentos) {
            System.out.println("=== " + experimento.getNomeMetodo() + " ===");
            for (int tamanho : TAMANHOS) {
                for (String tipo : TIPOS) {
                    String identificador = tamanho + tipo;
                    Path entrada = PASTA_ENTRADA.resolve("emprestimo" + identificador + ".txt");
                    Path saida = PASTA_SAIDA.resolve(experimento.nomeArquivoSaida(identificador));

                    double tempo = experimento.medirTempoMedio(entrada, saida);
                    resultados.add(new ResultadoTempo(experimento.getNomeMetodo(), entrada.getFileName().toString(), tempo));
                    System.out.println(String.format("%-26s -> %-20s %12.3f ms", entrada.getFileName(), saida.getFileName(), tempo));
                }
            }
            System.out.println();
        }
        return resultados;
    }

    private static void criarPastaSaida() throws ArquivoException {
        try {
            Files.createDirectories(PASTA_SAIDA);
        } catch (IOException e) {
            throw new ArquivoException("Não foi possível criar a pasta de saída " + PASTA_SAIDA, e);
        }
    }

    private static void mostrarTabela(ArrayList<ResultadoTempo> resultados) {
        System.out.println("=== TEMPOS MÉDIOS (5 execuções) ===");
        System.out.println(String.format("%-22s %-26s %15s", "Método", "Arquivo", "Tempo (ms)"));
        for (ResultadoTempo r : resultados) {
            System.out.println(String.format("%-22s %-26s %15.3f", r.getNomeMetodo(), r.getArquivoEntrada(), r.getTempoMedioMs()));
        }
    }
}
