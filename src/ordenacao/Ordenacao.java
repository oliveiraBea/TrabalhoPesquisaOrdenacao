package ordenacao;

import modelo.Emprestimo;

import java.util.ArrayList;

// Classe base dos métodos de ordenação.
// Todos ordenam pelo nome do usuário e, em caso de nome igual, pelo código do empréstimo
// (Emprestimo.compararCom), o que garante uma ordem única para registros de mesmo nome.
public abstract class Ordenacao {

    public abstract void ordenar(ArrayList<Emprestimo> lista);

    protected void trocar(ArrayList<Emprestimo> lista, int i, int j) {
        Emprestimo temp = lista.get(i);
        lista.set(i, lista.get(j));
        lista.set(j, temp);
    }
}
