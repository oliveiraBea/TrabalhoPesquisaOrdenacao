package experimento;

import arquivo.EscritorArquivo;
import arquivo.LeitorArquivo;
import excecoes.ArquivoException;
import modelo.Emprestimo;
import ordenacao.Ordenacao;

import java.nio.file.Path;
import java.util.ArrayList;

public class ExperimentoOrdenacao extends Experimento {

    private final Ordenacao ordenacao;
    private final LeitorArquivo leitor;
    private final EscritorArquivo escritor;

    public ExperimentoOrdenacao(String nomeMetodo, String prefixoArquivoSaida, Ordenacao ordenacao,
                                LeitorArquivo leitor, EscritorArquivo escritor) {
        super(nomeMetodo, prefixoArquivoSaida);
        this.ordenacao = ordenacao;
        this.leitor = leitor;
        this.escritor = escritor;
    }

    @Override
    protected void executarUmaVez(Path arquivoEntrada, Path arquivoSaida) throws ArquivoException {
        ArrayList<Emprestimo> emprestimos = leitor.lerEmprestimos(arquivoEntrada);
        ordenacao.ordenar(emprestimos);
        escritor.gravarEmprestimos(arquivoSaida, emprestimos);
    }
}
