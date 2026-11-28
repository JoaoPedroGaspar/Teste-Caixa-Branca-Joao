package revisado;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class EstoqueArquivo {

    private String ultimaMovimentacao = "";

    // Consulta a quantidade disponível de um produto.
    public int consultarQuantidade(String codigo) {

        // Valida o código do produto.
        if (codigo == null || codigo.isBlank()
                || codigo.contains(";")
                || codigo.contains("\n")
                || codigo.contains("\r")) {
            throw new IllegalArgumentException("Código inválido.");
        }

        // Fecha automaticamente o arquivo após a leitura.
        try (BufferedReader leitor = new BufferedReader(
                new FileReader("estoque.csv"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {
                String[] colunas = linha.split(";", -1);

                // Verifica a estrutura do CSV.
                if (colunas.length != 2 || colunas[0].isBlank()) {
                    throw new IllegalStateException("CSV inválido.");
                }

                int quantidade = Integer.parseInt(colunas[1]);

                if (quantidade < 0) {
                    throw new IllegalStateException("Estoque inválido.");
                }

                if (colunas[0].equals(codigo)) {
                    return quantidade;
                }
            }

        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException("Erro ao consultar estoque.", e);
        }

        throw new IllegalArgumentException("Produto não encontrado.");
    }

    // Registra a saída e atualiza a quantidade em estoque.
    public boolean registrarSaida(String codigo, int quantidade) {

        // Impede saídas com quantidades inválidas.
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }

        int disponivel = consultarQuantidade(codigo);

        if (quantidade <= disponivel) {

            try {
                Path caminho = Path.of("estoque.csv");
                List<String> linhas = Files.readAllLines(caminho);

                // Atualiza a quantidade disponível no estoque.
                for (int i = 0; i < linhas.size(); i++) {
                    String[] colunas = linhas.get(i).split(";", -1);

                    if (colunas[0].equals(codigo)) {
                        linhas.set(i, codigo + ";" + (disponivel - quantidade));
                        break;
                    }
                }

                // Registra a saída e fecha automaticamente o arquivo.
                try (FileWriter escrita = new FileWriter(
                        "movimentacoes.txt", true)) {
                    escrita.write(codigo + ";" + quantidade + "\n");
                }

                Files.write(caminho, linhas);

                // Atualiza o atributo após concluir as operações.
                ultimaMovimentacao = codigo;

                return true;

            } catch (IOException e) {
                throw new IllegalStateException("Erro ao registrar saída.", e);
            }
        }

        return false;
    }

    // Retorna o código da última movimentação.
    public String getUltimaMovimentacao() {
        return ultimaMovimentacao;
    }
}