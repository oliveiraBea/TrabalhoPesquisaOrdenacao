package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public class ArvoreAVL extends EstruturaPesquisa {
    private NoAVL raiz;
    private boolean balancear;
    private int quant;

    public ArvoreAVL() {
        this.raiz = null;
        this.quant = 0;
        this.balancear = false;
    }

    @Override
    public void carregar(ArrayList<Emprestimo> emprestimos) {
        this.raiz = null;
        this.quant = 0;
        this.balancear = false;
        for (Emprestimo e : emprestimos) {
            inserir(e);
        }
    }

    // A pesquisa na AVL é igual à pesquisa na ABB.
    @Override
    public ArrayList<Emprestimo> pesquisar(String nomeUsuario) {
        NoAVL no = pesquisar(nomeUsuario, this.raiz);
        if (no == null) {
            return new ArrayList<>();
        }
        return no.getRegistros();
    }

    private NoAVL pesquisar(String nome, NoAVL no) {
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
        this.raiz = this.inserir(emprestimo, this.raiz);
    }

    private NoAVL inserir(Emprestimo emprestimo, NoAVL no) {
        if (no == null) {
            NoAVL novo = new NoAVL(emprestimo);
            this.balancear = true;
            this.quant++;
            return novo;
        }

        int comparacao = emprestimo.getNomeUsuario().compareTo(no.getNome());
        if (comparacao == 0) {
            // Nome já existe: guarda o empréstimo no mesmo nó.
            // A altura da árvore não muda, então não há o que balancear.
            no.adicionarRegistro(emprestimo);
            this.balancear = false;
            return no;
        }
        if (comparacao < 0) {
            // Insere à esquerda e verifica se precisa balancear à direita
            no.setEsq(this.inserir(emprestimo, no.getEsq()));
            no = this.balancearDir(no);
        } else {
            // Insere à direita e verifica se precisa balancear à esquerda
            no.setDir(this.inserir(emprestimo, no.getDir()));
            no = this.balancearEsq(no);
        }
        return no;
    }

    private NoAVL balancearDir(NoAVL no) {
        if (this.balancear) {
            switch (no.getFatorBalanceamento()) {
                case 1:
                    no.setFatorBalanceamento(0);
                    this.balancear = false;
                    break;
                case 0:
                    no.setFatorBalanceamento(-1);
                    break;
                case -1:
                    no = this.rotacaoDireita(no);
                    break;
            }
        }
        return no;
    }

    private NoAVL balancearEsq(NoAVL no) {
        if (this.balancear) {
            switch (no.getFatorBalanceamento()) {
                case -1:
                    no.setFatorBalanceamento(0);
                    this.balancear = false;
                    break;
                case 0:
                    no.setFatorBalanceamento(1);
                    break;
                case 1:
                    no = this.rotacaoEsquerda(no);
                    break;
            }
        }
        return no;
    }

    // Rotação simples à direita (RD) e rotação dupla à direita (RDD)
    private NoAVL rotacaoDireita(NoAVL no) {
        NoAVL temp1, temp2;
        temp1 = no.getEsq();
        if (temp1.getFatorBalanceamento() == -1) {
            no.setEsq(temp1.getDir());
            temp1.setDir(no);
            no.setFatorBalanceamento(0);
            no = temp1;
        } else {
            temp2 = temp1.getDir();
            temp1.setDir(temp2.getEsq());
            temp2.setEsq(temp1);
            no.setEsq(temp2.getDir());
            temp2.setDir(no);
            // Recalcula o FB do nó à direita na nova árvore
            if (temp2.getFatorBalanceamento() == -1) {
                no.setFatorBalanceamento(1);
            } else {
                no.setFatorBalanceamento(0);
            }
            // Recalcula o FB do nó à esquerda na nova árvore
            if (temp2.getFatorBalanceamento() == 1) {
                temp1.setFatorBalanceamento(-1);
            } else {
                temp1.setFatorBalanceamento(0);
            }
            no = temp2;
        }
        no.setFatorBalanceamento(0);
        this.balancear = false;
        return no;
    }

    // Rotação simples à esquerda (RE) e rotação dupla à esquerda (RDE)
    private NoAVL rotacaoEsquerda(NoAVL no) {
        NoAVL temp1, temp2;
        temp1 = no.getDir();
        if (temp1.getFatorBalanceamento() == 1) {
            no.setDir(temp1.getEsq());
            temp1.setEsq(no);
            no.setFatorBalanceamento(0);
            no = temp1;
        } else {
            temp2 = temp1.getEsq();
            temp1.setEsq(temp2.getDir());
            temp2.setDir(temp1);
            no.setDir(temp2.getEsq());
            temp2.setEsq(no);
            // Recalcula o FB do nó à esquerda na nova árvore
            if (temp2.getFatorBalanceamento() == 1) {
                no.setFatorBalanceamento(-1);
            } else {
                no.setFatorBalanceamento(0);
            }
            // Recalcula o FB do nó à direita na nova árvore
            if (temp2.getFatorBalanceamento() == -1) {
                temp1.setFatorBalanceamento(1);
            } else {
                temp1.setFatorBalanceamento(0);
            }
            no = temp2;
        }
        no.setFatorBalanceamento(0);
        this.balancear = false;
        return no;
    }

    public int getQuant() {
        return quant;
    }
}
