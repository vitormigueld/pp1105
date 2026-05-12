public abstract class ProcessadorArquivo {

    public final void processarArquivo() {
        System.out.println("=".repeat(50));
        System.out.println("Iniciando processamento: " + getTipoArquivo());
        System.out.println("=".repeat(50));

        abrirArquivo();
        validarEstrutura();
        lerDados();
        processarDados();
        salvarResultado();
        fecharArquivo();

        System.out.println("[✔] Processamento de " + getTipoArquivo() + " concluído!");
        System.out.println();
    }

    private void abrirArquivo() {
        System.out.println("[1] Abrindo arquivo de " + getTipoArquivo() + "...");
    }

    private void salvarResultado() {
        System.out.println("[5] Salvando resultado do processamento de " + getTipoArquivo() + "...");
    }

    private void fecharArquivo() {
        System.out.println("[6] Fechando arquivo de " + getTipoArquivo() + ".");
    }

    protected abstract void validarEstrutura();
    protected abstract void lerDados();
    protected abstract void processarDados();

    protected abstract String getTipoArquivo();
}
