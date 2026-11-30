package ordenacao;

import modelo.Emprestimo;

import java.util.ArrayList;

public class QuickSortInsercao extends QuickSort {

    private static final int LIMITE_INSERCAO = 20;

    @Override
    protected void ordena(ArrayList<Emprestimo> lista, int esq, int dir) {
        if (dir - esq + 1 <= LIMITE_INSERCAO) {
            insercaoDireta(lista, esq, dir);
        } else {
            super.ordena(lista, esq, dir);
        }
    }

    private void insercaoDireta(ArrayList<Emprestimo> lista, int esq, int dir) {
        int i, j;
        Emprestimo temp;

        for (i = esq + 1; i <= dir; i++) {
            temp = lista.get(i);
            j = i - 1;
            while ((j >= esq) && (lista.get(j).compararCom(temp) > 0)) {
                lista.set(j + 1, lista.get(j));
                j--;
            }
            lista.set(j + 1, temp);
        }
    }
}
