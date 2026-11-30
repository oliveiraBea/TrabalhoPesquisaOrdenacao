package ordenacao;

import modelo.Emprestimo;

import java.util.ArrayList;

public class QuickSort extends Ordenacao {

    @Override
    public void ordenar(ArrayList<Emprestimo> lista) {
        if (!lista.isEmpty()) {
            ordena(lista, 0, lista.size() - 1);
        }
    }

    protected void ordena(ArrayList<Emprestimo> lista, int esq, int dir) {
        int i = esq, j = dir;
        Emprestimo pivo = lista.get((i + j) / 2);

        do {
            while (lista.get(i).compararCom(pivo) < 0) {
                i++;
            }
            while (lista.get(j).compararCom(pivo) > 0) {
                j--;
            }
            if (i <= j) {
                trocar(lista, i, j);
                i++;
                j--;
            }
        } while (i <= j);

        if (esq < j) {
            ordena(lista, esq, j);
        }
        if (dir > i) {
            ordena(lista, i, dir);
        }
    }
}
