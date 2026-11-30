package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public class NoABB {
    private String nome;
    private ArrayList<Emprestimo> registros;
    private NoABB esq, dir;

    public NoABB(Emprestimo emprestimo) {
        this.nome = emprestimo.getNomeUsuario();
        this.registros = new ArrayList<>();
        this.registros.add(emprestimo);
        this.esq = null;
        this.dir = null;
    }

    NoABB(NoABB original) {
        this.nome = original.nome;
        this.registros = original.registros;
        this.esq = null;
        this.dir = null;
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

    public NoABB getEsq() {
        return esq;
    }

    public void setEsq(NoABB esq) {
        this.esq = esq;
    }

    public NoABB getDir() {
        return dir;
    }

    public void setDir(NoABB dir) {
        this.dir = dir;
    }

    @Override
    public String toString() {
        return "NoABB{" +
                "nome='" + nome + '\'' +
                ", registros=" + registros.size() +
                '}';
    }
}
