package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public class ArvoreABB extends EstruturaPesquisa {
    private NoABB raiz;
    private int quant;

    public ArvoreABB() {
        this.raiz = null;
        this.quant = 0;
    }

    @Override
    public void carregar(ArrayList<Emprestimo> emprestimos) {
        this.raiz = null;
        this.quant = 0;
        for (Emprestimo e : emprestimos) {
            inserir(e);
        }
        balancear();
    }

    @Override
    public ArrayList<Emprestimo> pesquisar(String nomeUsuario) {
        NoABB no = pesquisar(nomeUsuario, this.raiz);
        if (no == null) {
            return new ArrayList<>();
        }
        return no.getRegistros();
    }

    private NoABB pesquisar(String nome, NoABB no) {
        if (no == null) {
            return null;
        }
        int comparacao = nome.compareTo(no.getNome());
        if (comparacao == 0) {
            return no;
        }
        if (comparacao < 0) {
            return pesquisar(nome, no.getEsq());
        }
        return pesquisar(nome, no.getDir());
    }

    public void inserir(Emprestimo emprestimo) {
        NoABB existente = pesquisar(emprestimo.getNomeUsuario(), this.raiz);
        if (existente != null) {
            existente.adicionarRegistro(emprestimo);
        } else {
            this.raiz = inserir(new NoABB(emprestimo), this.raiz);
            this.quant++;
        }
    }

    private NoABB inserir(NoABB novo, NoABB no) {
        if (no == null) {
            return novo;
        }
        int comparacao = novo.getNome().compareTo(no.getNome());
        if (comparacao > 0) {
            no.setDir(inserir(novo, no.getDir()));
        } else if (comparacao < 0) {
            no.setEsq(inserir(novo, no.getEsq()));
        }
        return no;
    }

    private ArrayList<NoABB> camCentral() {
        ArrayList<NoABB> vetor = new ArrayList<>();
        return camCentral(this.raiz, vetor);
    }

    private ArrayList<NoABB> camCentral(NoABB no, ArrayList<NoABB> vetor) {
        if (no != null) {
            vetor = camCentral(no.getEsq(), vetor);
            vetor.add(no);
            vetor = camCentral(no.getDir(), vetor);
        }
        return vetor;
    }

    public void balancear() {
        ArvoreABB aux = new ArvoreABB();
        ArrayList<NoABB> vetor = camCentral();
        balancear(vetor, aux, 0, vetor.size() - 1);
        this.raiz = aux.raiz;
        this.quant = aux.quant;
    }

    private void balancear(ArrayList<NoABB> vetor, ArvoreABB aux, int inicio, int fim) {
        int meio;
        if (inicio <= fim) {
            meio = (inicio + fim) / 2;
            aux.raiz = aux.inserir(new NoABB(vetor.get(meio)), aux.raiz);
            aux.quant++;
            balancear(vetor, aux, inicio, meio - 1);
            balancear(vetor, aux, meio + 1, fim);
        }
    }

    public int getQuant() {
        return quant;
    }
}
