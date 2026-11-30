package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public class HashingEncadeado extends EstruturaPesquisa {
    private static final int BASE = 31;

    private NoHash[] tabela;
    private int quant;

    public HashingEncadeado() {
        this.tabela = new NoHash[1];
        this.quant = 0;
    }

    @Override
    public void carregar(ArrayList<Emprestimo> emprestimos) {
        this.tabela = new NoHash[proximoPrimo(emprestimos.size())];
        this.quant = 0;
        for (Emprestimo e : emprestimos) {
            inserir(e);
        }
    }

    @Override
    public ArrayList<Emprestimo> pesquisar(String nomeUsuario) {
        NoHash no = buscarNo(nomeUsuario, hash(nomeUsuario));
        if (no == null) {
            return new ArrayList<>();
        }
        return no.getRegistros();
    }

    public void inserir(Emprestimo emprestimo) {
        int posicao = hash(emprestimo.getNomeUsuario());
        NoHash existente = buscarNo(emprestimo.getNomeUsuario(), posicao);
        if (existente != null) {
            existente.adicionarRegistro(emprestimo);
        } else {
            // insere no início da lista encadeada daquela posição
            this.tabela[posicao] = new NoHash(emprestimo, this.tabela[posicao]);
            this.quant++;
        }
    }

    private NoHash buscarNo(String nome, int posicao) {
        NoHash atual = this.tabela[posicao];
        while (atual != null) {
            if (atual.getNome().equals(nome)) {
                return atual;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    private int hash(String nome) {
        long valor = 0;
        for (int i = 0; i < nome.length(); i++) {
            valor = (valor * BASE + nome.charAt(i)) % this.tabela.length;
        }
        return (int) valor;
    }

    private int proximoPrimo(int numero) {
        int candidato = Math.max(numero, 2);
        while (!ehPrimo(candidato)) {
            candidato++;
        }
        return candidato;
    }

    private boolean ehPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        for (int divisor = 2; (long) divisor * divisor <= numero; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public int getQuant() {
        return quant;
    }
}
