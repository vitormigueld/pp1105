public class ProcessadorVendas extends ProcessadorArquivo{
    @Override
    protected String getTipoArquivo() {
        return "Vendas";
    }

    @Override
    protected void validarEstrutura() {
        System.out.println("[2] Validando estrutura do arquivo de vendas...");
        System.out.println("  --> Verificando colunas: data, produto, quantidade, valor total.");
        System.out.println("  --> Verificando formato de datas (dd/MM/yyyy)...");
        System.out.println("  --> Estrutura válida.");
    }

    @Override
    protected void lerDados() {
        System.out.println("[3] Lendo dados de vendas...");
        System.out.println("  --> Linha 1: 02/05/2025 | Notebook Gamer | Qtd: 2 | Total: R$ 9.999,80");
        System.out.println("  --> Linha 2: 05/05/2025 | Mouse Sem Fio  | Qtd: 5 | Total: R$   949,50");
        System.out.println("  --> Linha 3: 10/05/2025 | Notebook Gamer | Qtd: 1 | Total: R$ 4.999,90");
        System.out.println("  --> 3 registros carregados.");
    }

    @Override
    protected void processarDados() {
        System.out.println("[4] Processando dados de vendas...");
        System.out.println("  --> Calculando total geral de vendas: R$ 15.949,20");
        System.out.println("  --> Identificando produto mais vendido: Notebook Gamer (3 unidades).");
        System.out.println("  --> Agrupando vendas por período...");
        System.out.println("  --> Dados de vendas processados com sucesso.");
    }
}
