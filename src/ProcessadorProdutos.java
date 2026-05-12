public class ProcessadorProdutos extends ProcessadorArquivo{
    @Override
    protected String getTipoArquivo() {
        return "Produtos";
    }

    @Override
    protected void validarEstrutura() {
        System.out.println("[2] Validando estrutura do arquivo de produtos...");
        System.out.println("  --> Verificando colunas: código, descrição, preço, estoque.");
        System.out.println("  --> Estrutura válida.");
    }

    @Override
    protected void lerDados() {
        System.out.println("[3] Lendo dados de produtos...");
        System.out.println("  --> Linha 1: P001 | Notebook Gamer | R$ 4.999,90 | Estoque: 15 un.");
        System.out.println("  --> Linha 2: P002 | Mouse Sem Fio  | R$   189,90 | Estoque: 83 un.");
        System.out.println("  --> Linha 3: P003 | Teclado RGB    | R$   349,00 | Estoque:  0 un.");
        System.out.println("  --> 3 registros carregados.");
    }

    @Override
    protected void processarDados() {
        System.out.println("[4] Processando dados de produtos...");
        System.out.println("  --> Calculando valor total por produto (preço × estoque)...");
        System.out.println("  --> Identificando produtos com estoque zerado...");
        System.out.println("  --> Produto P003 (Teclado RGB) marcado para reposição.");
        System.out.println("  --> Dados de produtos processados com sucesso.");
    }
}
