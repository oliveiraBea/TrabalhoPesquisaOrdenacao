package arquivo;

import excecoes.ArquivoException;
import excecoes.RegistroInvalidoException;
import modelo.Emprestimo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class LeitorArquivo {

    private static final String BOM = "﻿";

    public ArrayList<Emprestimo> lerEmprestimos(Path arquivo) throws ArquivoException {
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        int numeroLinha = 0;

        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                linha = limpar(linha, numeroLinha);
                if (!linha.isEmpty()) {
                    emprestimos.add(Emprestimo.deLinha(linha));
                }
            }
        } catch (RegistroInvalidoException e) {
            throw new ArquivoException("Registro inválido em " + arquivo.getFileName()
                    + ", linha " + numeroLinha + ": " + e.getMessage(), e);
        } catch (IOException e) {
            throw new ArquivoException("Não foi possível ler o arquivo " + arquivo, e);
        }
        return emprestimos;
    }

    public ArrayList<String> lerNomes(Path arquivo) throws ArquivoException {
        ArrayList<String> nomes = new ArrayList<>();
        int numeroLinha = 0;

        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                linha = limpar(linha, numeroLinha);
                if (!linha.isEmpty()) {
                    nomes.add(linha);
                }
            }
        } catch (IOException e) {
            throw new ArquivoException("Não foi possível ler o arquivo " + arquivo, e);
        }
        return nomes;
    }

    private String limpar(String linha, int numeroLinha) {
        if (numeroLinha == 1 && linha.startsWith(BOM)) {
            linha = linha.substring(BOM.length());
        }
        return linha.trim();
    }
}
