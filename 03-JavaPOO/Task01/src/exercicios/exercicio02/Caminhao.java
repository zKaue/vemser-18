package exercicios.exercicio02;

public class Caminhao extends Veiculo {

    private double capacidadeCargaToneladas;
    private int quantidadeEixos;

    public Caminhao(String marca, String modelo, int anoFabricacao, double precoBase, double capacidadeCargaToneladas, int quantidadeEixos) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixos = quantidadeEixos;
    }

    public double getCapacidadeCargaToneladas() {
        return capacidadeCargaToneladas;
    }

    public void setCapacidadeCargaToneladas(double capacidadeCargaToneladas) {
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }

    public void setQuantidadeEixos(int quantidadeEixos) {
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override
    public double calcularImposto(){

        /*

        REGRAS QUE USEI PRA CALCULAR OS IMPOSTOS

        Imposto base de 3% do preço base do caminhão
        Cada eixo acima de 2, acrescenta 0.5%
        Se a capacidade passar de 10 toneladas, acrescenta 1%

        */

        double valorImposto = getPrecoBase() * 0.03;

        if(getQuantidadeEixos() > 2){
            double eixosAdicionais = getQuantidadeEixos() - 2; // "-2" Pq é cada eixo acima de 2
            valorImposto += getPrecoBase() * (eixosAdicionais * 0.005);
        }

        if(getCapacidadeCargaToneladas() > 10){
            valorImposto += getPrecoBase() * 0.01;
        }

        return valorImposto;

    }

}
