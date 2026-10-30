package exercicios.exercicio01;

public class ProdutoFisico extends Produto {

    private double peso;
    private double taxaFrete;

    public ProdutoFisico(String nome, double precoBase, double taxaFrete, double peso) {
        super(nome, precoBase);
        this.taxaFrete = taxaFrete;
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getTaxaFrete() {
        return taxaFrete;
    }

    public void setTaxaFrete(double taxaFrete) {
        this.taxaFrete = taxaFrete;
    }

    @Override
    public double calcularPrecoFinal(){
        return getPrecoBase() + (getTaxaFrete() * getPeso()); //CALCULO COM BASE NO PESO
    }

}
