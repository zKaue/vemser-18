package exercicios.exercicio05;

public class Casa extends Imovel {

    private double tamanhoQuintal;
    private boolean possuiPiscina;

    public Casa(String endereco, double areaTotal, double valorBaseAluguel, double tamanhoQuintal, boolean possuiPiscina) {
        super(endereco, areaTotal, valorBaseAluguel);
        this.tamanhoQuintal = tamanhoQuintal;
        this.possuiPiscina = possuiPiscina;
    }

    public double getTamanhoQuintal() {
        return tamanhoQuintal;
    }

    public void setTamanhoQuintal(double tamanhoQuintal) {
        this.tamanhoQuintal = tamanhoQuintal;
    }

    public boolean isPossuiPiscina() {
        return possuiPiscina;
    }

    public void setPossuiPiscina(boolean possuiPiscina) {
        this.possuiPiscina = possuiPiscina;
    }

    @Override
    public double calcularValorTotalLocacao() {

        /*

        REGRAS QUE EU USEI PARA O CALCULO DA LOCAÇÃO
        QUINTAL, R$2.00 A CADA METRO QUADRADO
        SE TIVER PISCINA, ADICIONA 10% DO VALOR BASE

        */

        double valorTotal = getValorBaseAluguel();

        valorTotal += (getTamanhoQuintal() * 2.00);

        if(isPossuiPiscina()){
            valorTotal += getValorBaseAluguel() * 0.10;
        }

        return valorTotal;
    }
}
