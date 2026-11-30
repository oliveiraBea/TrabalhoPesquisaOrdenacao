package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public class NoHash {
    private String nome;
    private ArrayList<Emprestimo> registros;
    private NoHash proximo;

    public NoHash(Emprestimo emprestimo, NoHash proximo) {
        this.nome = emprestimo.getNomeUsuario();
        this.registros = new ArrayList<>();
        this.registros.add(emprestimo);
        this.proximo = proximo;
    }

    public void adicionarRegistro(Emprestimo emprestimo) {
        this.registros.add(emprestimo);
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Emprestimo> getRegistros() {
        return new ArrayList<>(registros);
    }

    public NoHash getProximo() {
        return proximo;
    }

    @Override
    public String toString() {
        return "NoHash{" +
                "nome='" + nome + '\'' +
                ", registros=" + registros.size() +
                '}';
    }
}
