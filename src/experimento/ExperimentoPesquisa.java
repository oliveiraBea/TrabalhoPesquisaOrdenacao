package experimento;

import arquivo.EscritorArquivo;
import arquivo.LeitorArquivo;
import excecoes.ArquivoException;
import modelo.Emprestimo;
import pesquisa.EstruturaPesquisa;

import java.nio.file.Path;
import java.util.ArrayList;

public class ExperimentoPesquisa extends Experimento {

    private static final String QUEBRA = System.lineSeparator();

    private final EstruturaPesquisa estrutura;
    private final ArrayList<String> nomesPesquisados;
    private final LeitorArquivo leitor;
    private final EscritorArquivo escritor;

    public ExperimentoPesquisa(String nomeMetodo, String prefixoArquivoSaida, EstruturaPesquisa estrutura,
                               ArrayList<String> nomesPesquisados, LeitorArquivo leitor, EscritorArquivo escritor) {
        super(nomeMetodo, prefixoArquivoSaida);
        this.estrutura = estrutura;
        this.nomesPesquisados = nomesPesquisados;
        this.leitor = leitor;
        this.escritor = escritor;
    }

    @Override
    protected void executarUmaVez(Path arquivoEntrada, Path arquivoSaida) throws ArquivoException {
        estrutura.carregar(leitor.lerEmprestimos(arquivoEntrada));

        StringBuilder resultado = new StringBuilder();
        for (String nome : nomesPesquisados) {
            adicionarResultado(resultado, nome, estrutura.pesquisar(nome));
        }
        escritor.gravarTexto(arquivoSaida, resultado.toString());
    }

    private void adicionarResultado(StringBuilder resultado, String nome, ArrayList<Emprestimo> encontrados) {
        resultado.append("NOME: ").append(nome).append(QUEBRA);

        if (encontrados.isEmpty()) {
            resultado.append("NÃO POSSUI EMPRÉSTIMOS").append(QUEBRA);
        } else {
            for (Emprestimo e : encontrados) {
                resultado.append(e.paraResultadoPesquisa()).append(QUEBRA).append(QUEBRA);
            }
            resultado.append("TOTAL: ").append(encontrados.size()).append(" empréstimos").append(QUEBRA);
        }
        resultado.append(QUEBRA);
    }
}
