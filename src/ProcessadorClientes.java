public class ProcessadorClientes extends ProcessadorArquivo{

    @Override
    protected String getTipoArquivo() {
        return "Clientes";
    }

    @Override
    protected void validarEstrutura() {
        System.out.println("[2] Validando estrutura do arquivo de clientes...");
        System.out.println("  --> Verificando colunas: nome, CPF, e-mail, telefone.");
        System.out.println("  --> Estrutura válida.");
    }

    @Override
    protected void lerDados() {
        System.out.println("[3] Lendo dados de clientes...");
        System.out.println("  --> Linha 1: João Silva | 123.456.789-00 | joao@email.com | (11) 99999-0001");
        System.out.println("  --> Linha 2: Maria Souza | 987.654.321-00 | maria@email.com | (21) 98888-0002");
        System.out.println("  --> 2 registros carregados.");
    }

    @Override
    protected void processarDados() {
        System.out.println("[4] Processando dados de clientes...");
        System.out.println("  --> Validando CPFs...");
        System.out.println("  --> Normalizando e-mails para letras minúsculas...");
        System.out.println("  --> Formatando telefones no padrão nacional...");
        System.out.println("  --> Dados de clientes processados com sucesso.");
    }
}
