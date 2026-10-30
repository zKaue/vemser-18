package exercicios.exercicio02;

public class Carro extends Veiculo {

    private int quantidadePortas;
    private boolean temArCondicionado;

    public Carro(String marca, String modelo, int anoFabricacao, double precoBase, int quantidadePortas, boolean temArCondicionado) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.quantidadePortas = quantidadePortas;
        this.temArCondicionado = temArCondicionado;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public boolean isTemArCondicionado() {
        return temArCondicionado;
    }

    public void setTemArCondicionado(boolean temArCondicionado) {
        this.temArCondicionado = temArCondicionado;
    }

    @Override
    public double calcularImposto(){

        /*

        REGRAS QUE USEI PRA CALCULAR OS IMPOSTOS

        Imposto base de 4% do preço base do carro
        Se tem Ar-Condicionando adiciona 0.5% ao imposto base
        Se tem mais de 4 portas adiciona 0.5% ao imposto base

        */

        double valorImposto = getPrecoBase() * 0.04;

        if(isTemArCondicionado()){
            valorImposto += getPrecoBase() * 0.005;
        }

        if(getQuantidadePortas() > 4){
            valorImposto += getPrecoBase() * 0.005;
        }

        return valorImposto;

    }

}
