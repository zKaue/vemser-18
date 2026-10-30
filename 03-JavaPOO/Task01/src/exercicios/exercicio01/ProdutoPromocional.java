package exercicios.exercicio01;

public class ProdutoPromocional extends Produto {

    private int descontoFixo;

    public ProdutoPromocional(String nome, double precoBase, int descontoFixo) {
        super(nome, precoBase);
        this.descontoFixo = descontoFixo;
    }

    public int getDescontoFixo() {
        return descontoFixo;
    }

    public void setDescontoFixo(int descontoFixo) {
        this.descontoFixo = descontoFixo;
    }

    @Override
    public double calcularPrecoFinal(){
        return getPrecoBase() * (1 - descontoFixo / 100); //CALCULO COM BASE NA %
    }

}
