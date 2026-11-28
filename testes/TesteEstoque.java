package testes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.PrintWriter;

public class TesteEstoque {

    static Path estoque = Path.of("estoque.csv");
    static Path movimentacoes = Path.of("movimentacoes.txt");
    static PrintWriter evidencia;

    public static void main(String[] args) throws Exception {

        Files.createDirectories(Path.of("evidencias"));

        try (PrintWriter arquivo = new PrintWriter(
                "evidencias/resultados.txt")) {

            evidencia = arquivo;

            // Testes de consulta.
            consultar("CT01", "");
            consultar("CT02", "A001;10");
            consultar("CT03", "B001;10");
            consultar("CT04", null);

            imprimir("CT05 - Não executado: falha durante leitura.");

            consultar("CT06", ";");
            consultar("CT07", "A001;abc");

            // Testes de registro de saída.
            saida("CT08", "A001;10", 5, false);
            saida("CT09", "A001;10", 15, false);
            saida("CT10", "A001;10", 5, true);

            imprimir("CT11 - Não executado: falha durante escrita.");

            saida("CT12", "A001;abc", 5, false);

            // Testes complementares.
            saida("CT13", "A001;10", 10, false);
            saida("CT15", "A001;10", 0, false);
            saida("CT16", "A001;10", -5, false);

            imprimir("\nTestes finalizados.");
        }
    }

    // Prepara os arquivos fictícios para cada teste.
    static void preparar(String conteudo, boolean falha)
            throws Exception {

        Files.deleteIfExists(estoque);
        Files.deleteIfExists(movimentacoes);

        if (conteudo != null) {
            Files.writeString(estoque, conteudo);
        }

        if (falha) {
            Files.createDirectory(movimentacoes);
        }
    }

    // Testa a consulta nas duas versões.
    static void consultar(String id, String conteudo)
            throws Exception {

        imprimir("\n" + id + " - consultarQuantidade()");

        preparar(conteudo, false);

        try {
            original.EstoqueArquivo original =
                    new original.EstoqueArquivo();

            imprimir("Original: "
                    + original.consultarQuantidade("A001"));

        } catch (Exception e) {
            imprimir("Original: " + e.getClass().getSimpleName());
        }

        preparar(conteudo, false);

        try {
            revisado.EstoqueArquivo revisado =
                    new revisado.EstoqueArquivo();

            imprimir("Revisado: "
                    + revisado.consultarQuantidade("A001"));

        } catch (Exception e) {
            imprimir("Revisado: " + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }
    }

    // Testa o registro de saída nas duas versões.
    static void saida(String id, String conteudo,
                      int quantidade, boolean falha)
            throws Exception {

        imprimir("\n" + id + " - registrarSaida()");
        imprimir("Quantidade: " + quantidade);

        preparar(conteudo, falha);

        original.EstoqueArquivo original =
                new original.EstoqueArquivo();

        try {
            imprimir("Original: "
                    + original.registrarSaida("A001", quantidade));

        } catch (Exception e) {
            imprimir("Original: " + e.getClass().getSimpleName());
        }

        imprimir("Estoque original: "
                + Files.readString(estoque).strip());

        imprimir("Última movimentação original: "
                + original.getUltimaMovimentacao());

        preparar(conteudo, falha);

        revisado.EstoqueArquivo revisado =
                new revisado.EstoqueArquivo();

        try {
            imprimir("Revisado: "
                    + revisado.registrarSaida("A001", quantidade));

        } catch (Exception e) {
            imprimir("Revisado: " + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }

        imprimir("Estoque revisado: "
                + Files.readString(estoque).strip());

        imprimir("Última movimentação revisada: "
                + revisado.getUltimaMovimentacao());

        if (Files.isRegularFile(movimentacoes)) {
            imprimir("Movimentações revisadas: "
                    + Files.readString(movimentacoes).strip());
        }
    }

    // Exibe e salva os resultados.
    static void imprimir(String mensagem) {
        System.out.println(mensagem);
        evidencia.println(mensagem);
    }
}