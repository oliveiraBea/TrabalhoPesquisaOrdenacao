package pesquisa;

import modelo.Emprestimo;

import java.util.ArrayList;

public abstract class EstruturaPesquisa {

    public abstract void carregar(ArrayList<Emprestimo> emprestimos);

    public abstract ArrayList<Emprestimo> pesquisar(String nomeUsuario);
}
