package arquivo;

import excecoes.ArquivoException;
import modelo.Emprestimo;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class EscritorArquivo {

    public void gravarEmprestimos(Path arquivo, ArrayList<Emprestimo> emprestimos) throws ArquivoException {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
            for (Emprestimo e : emprestimos) {
                escritor.write(e.paraLinhaArquivo());
                escritor.newLine();
            }
        } catch (IOException e) {
            throw new ArquivoException("Não foi possível gravar o arquivo " + arquivo, e);
        }
    }

    public void gravarTexto(Path arquivo, String conteudo) throws ArquivoException {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
            escritor.write(conteudo);
        } catch (IOException e) {
            throw new ArquivoException("Não foi possível gravar o arquivo " + arquivo, e);
        }
    }
}
