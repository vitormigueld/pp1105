public class Main {
    public static void main(String[] args) {

        System.out.println("||   SISTEMA DE PROCESSAMENTO DE ARQUIVOS           ||");
        System.out.println("||   Padrão de Projeto: Template Method             ||");

        System.out.println();

        ProcessadorArquivo processadorClientes = new ProcessadorClientes();
        processadorClientes.processarArquivo();

        ProcessadorArquivo processadorProdutos = new ProcessadorProdutos();
        processadorProdutos.processarArquivo();

        ProcessadorArquivo processadorVendas = new ProcessadorVendas();
        processadorVendas.processarArquivo();

        System.out.println("||   Todos os arquivos foram processados!           ||");
        System.out.println("||   Fluxo padronizado garantido pelo Template      ||");
        System.out.println("||   Method em ProcessadorArquivo.                  ||");
    }

    }
