package exercicios.exercicio01;

public class Main {

    public static void main(String[] args) {

        Produto produtoTeste1 = new ProdutoDigital("ProdutoTeste1", 29.90, 100);
        Produto produtoTeste2 = new ProdutoPromocional("ProdutoTeste2", 39.90, 10);
        Produto produtoTeste3 = new ProdutoFisico("ProdutoTeste3", 49.90, 5, 100);

        double calcularFreteProdutoTeste1 = produtoTeste1.calcularPrecoFinal();
        double calcularFreteProdutoTeste2 = produtoTeste2.calcularPrecoFinal();
        double calcularFreteProdutoTeste3 = produtoTeste3.calcularPrecoFinal();

        System.out.println("Preço final Produto1: " + calcularFreteProdutoTeste1);
        System.out.println("Preço final Produto2: " + calcularFreteProdutoTeste2);
        System.out.println("Preço final Produto3: " + calcularFreteProdutoTeste3);

    }

}
