package ordenacao;

import modelo.Emprestimo;

import java.util.ArrayList;

public class HeapSort extends Ordenacao {

    @Override
    public void ordenar(ArrayList<Emprestimo> lista) {
        int quant = lista.size();
        int dir = quant - 1, esq = (dir - 1) / 2;

        while (esq >= 0) {
            refazHeap(lista, esq, quant - 1);
            esq--;
        }
        while (dir > 0) {
            trocar(lista, 0, dir);
            dir--;
            refazHeap(lista, 0, dir);
        }
    }

    private void refazHeap(ArrayList<Emprestimo> lista, int esq, int dir) {
        int i = esq, mF = 2 * i + 1; // maior filho
        Emprestimo raiz = lista.get(i);
        boolean heap = false;

        while ((mF <= dir) && (!heap)) {
            if (mF < dir) {
                if (lista.get(mF).compararCom(lista.get(mF + 1)) < 0) {
                    mF++;
                }
            }
            if (raiz.compararCom(lista.get(mF)) < 0) {
                lista.set(i, lista.get(mF));
                i = mF;
                mF = 2 * i + 1;
            } else {
                heap = true;
            }
        }
        lista.set(i, raiz);
    }
}
