package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;


public class NoAVL {
    private String nome;
    private ArrayList<Emprestimo> registros;
    private NoAVL esq, dir;
    private int fatorBalanceamento;

    public NoAVL(Emprestimo emprestimo) {
        this.nome = emprestimo.getNomeUsuario();
        this.registros = new ArrayList<>();
        this.registros.add(emprestimo);
        this.esq = null;
        this.dir = null;
        this.fatorBalanceamento = 0;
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

    public NoAVL getEsq() {
        return esq;
    }

    public void setEsq(NoAVL esq) {
        this.esq = esq;
    }

    public NoAVL getDir() {
        return dir;
    }

    public void setDir(NoAVL dir) {
        this.dir = dir;
    }

    public int getFatorBalanceamento() {
        return fatorBalanceamento;
    }

    public void setFatorBalanceamento(int fatorBalanceamento) {
        this.fatorBalanceamento = fatorBalanceamento;
    }

    @Override
    public String toString() {
        return "NoAVL{" +
                "nome='" + nome + '\'' +
                ", registros=" + registros.size() +
                ", fatorBalanceamento=" + fatorBalanceamento +
                '}';
    }
}
