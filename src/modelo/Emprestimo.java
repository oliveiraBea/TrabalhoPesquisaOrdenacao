package modelo;

import excecoes.RegistroInvalidoException;

public class Emprestimo {

    private static final String SEPARADOR = ";";
    private static final int QUANTIDADE_CAMPOS = 6;

    private int codigo;
    private String nomeUsuario, tituloLivro, autor, dataEmprestimo, dataDevolucao;

    public Emprestimo(int codigo, String nomeUsuario, String tituloLivro, String autor, String dataEmprestimo, String dataDevolucao) {
        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório (empréstimo " + codigo + ")");
        }
        this.codigo = codigo;
        this.nomeUsuario = nomeUsuario;
        this.tituloLivro = tituloLivro;
        this.autor = autor;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public static Emprestimo deLinha(String linha) throws RegistroInvalidoException {
        String[] campos = linha.split(SEPARADOR, -1);

        if (campos.length != QUANTIDADE_CAMPOS) {
            throw new RegistroInvalidoException("esperados " + QUANTIDADE_CAMPOS
                    + " campos, encontrados " + campos.length + ": " + linha);
        }

        try {
            return new Emprestimo(Integer.parseInt(campos[0].trim()), campos[1].trim(), campos[2].trim(),
                    campos[3].trim(), campos[4].trim(), campos[5].trim());
        } catch (NumberFormatException e) {
            throw new RegistroInvalidoException("código do empréstimo não é numérico: " + linha, e);
        } catch (IllegalArgumentException e) {
            throw new RegistroInvalidoException(e.getMessage(), e);
        }
    }

    public int compararCom(Emprestimo outro) {
        int comparacaoNome = this.nomeUsuario.compareTo(outro.nomeUsuario);
        if (comparacaoNome != 0) {
            return comparacaoNome;
        }
        return Integer.compare(this.codigo, outro.codigo);
    }

    public String paraLinhaArquivo() {
        return codigo + SEPARADOR + nomeUsuario + SEPARADOR + tituloLivro + SEPARADOR
                + autor + SEPARADOR + dataEmprestimo + SEPARADOR + dataDevolucao;
    }

    public String paraResultadoPesquisa() {
        return "Empréstimo: " + codigo + " - Livro: " + tituloLivro + " - Autor: " + autor
                + System.lineSeparator()
                + "Data do empréstimo: " + dataEmprestimo + "  -  Data de devolução: " + dataDevolucao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public String getAutor() {
        return autor;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    @Override
    public String toString() {
        return "Emprestimo{" +
                "codigo=" + codigo +
                ", nomeUsuario='" + nomeUsuario + '\'' +
                '}';
    }
}
