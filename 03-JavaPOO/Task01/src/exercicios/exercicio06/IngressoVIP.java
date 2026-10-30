package exercicios.exercicio06;

public class IngressoVIP extends Ingresso {

    private double valorCamarote;
    private boolean temOpenBar;

    public IngressoVIP(String nomeEvento, double precoBase, double valorCamarote, boolean temOpenBar) {
        super(nomeEvento, precoBase);
        this.valorCamarote = valorCamarote;
        this.temOpenBar = temOpenBar;
    }

    public double getValorCamarote() {
        return valorCamarote;
    }

    public void setValorCamarote(double valorCamarote) {
        this.valorCamarote = valorCamarote;
    }

    public boolean isTemOpenBar() {
        return temOpenBar;
    }

    public void setTemOpenBar(boolean temOpenBar) {
        this.temOpenBar = temOpenBar;
    }

    @Override
    public double calcularPrecoFinal() {

        /*

        INGRESSO VIP = PREÇO BASE + VALOR DO CAMAROTE
        CASO TENHA OPENBAR, ACRESCENTE 20% DO VALOR BASE

        */

        double valorTotal = getPrecoBase() + getValorCamarote();

        if(isTemOpenBar()){
            valorTotal += getPrecoBase() * 0.2;
        }
        return valorTotal;
    }
}
