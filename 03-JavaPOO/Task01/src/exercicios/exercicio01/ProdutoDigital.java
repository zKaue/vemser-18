package exercicios.exercicio01;

public class ProdutoDigital extends Produto {

    private double tamanhoArquivoMB;

    public ProdutoDigital(String nome, double precoBase, double tamanhoArquivoMB) {
        super(nome, precoBase);
        this.tamanhoArquivoMB = tamanhoArquivoMB;
    }

    public double getTamanhoArquivoMB() {
        return tamanhoArquivoMB;
    }

    public void setTamanhoArquivoMB(double tamanhoArquivoMB) {
        this.tamanhoArquivoMB = tamanhoArquivoMB;
    }

    @Override
    public double calcularPrecoFinal(){
        return getPrecoBase() + (getTamanhoArquivoMB() * 0.10); //CALCULO COM BASE EM 10% DO PESO DO ARQUIVO
    }



}
