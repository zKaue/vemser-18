package exercicios.exercicio05;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Imovel> imoveis = new ArrayList<>();

        for (int i = 0; i < 2; i++) {

            if (i == 0) {

                System.out.println("DIGITE OS DADOS DO APARTAMENTO");

                System.out.print("ENDEREÇO: ");
                String endereco = teclado.nextLine();

                System.out.print("ÁREA TOTAL: ");
                double areaTotal = teclado.nextDouble();

                System.out.print("VALOR BASE DO ALUGUEL: ");
                double valorBaseAluguel = teclado.nextDouble();

                System.out.print("NÚMERO DO ANDAR: ");
                int numeroAndar = teclado.nextInt();

                System.out.print("VALOR DO CONDOMÍNIO: ");
                double valorCondominio = teclado.nextDouble();

                Imovel apartamento = new Apartamento(endereco, areaTotal, valorBaseAluguel, numeroAndar, valorCondominio);
                imoveis.add(apartamento);

                teclado.nextLine();

            } else {

                System.out.println("\nDIGITE OS DADOS DA CASA");

                System.out.print("ENDEREÇO: ");
                String enderecoCasa = teclado.nextLine();

                System.out.print("ÁREA TOTAL: ");
                double areaTotalCasa = teclado.nextDouble();

                System.out.print("VALOR BASE DO ALUGUEL: ");
                double valorBaseAluguelCasa = teclado.nextDouble();

                System.out.print("TAMANHO DO QUINTAL: ");
                double tamanhoQuintal = teclado.nextDouble();

                System.out.print("POSSUI PISCINA? (0 = NÃO) (1 = SIM): ");
                boolean possuiPiscina = teclado.nextInt() == 1 ? true : false;

                Imovel casa = new Casa(enderecoCasa, areaTotalCasa, valorBaseAluguelCasa, tamanhoQuintal, possuiPiscina);
                imoveis.add(casa);

                teclado.nextLine();
            }
        }

        System.out.println("\nRESULTADO DOS IMÓVEIS:");

        for (Imovel imovel : imoveis) {

            System.out.println("\nENDEREÇO: " + imovel.getEndereco());
            System.out.println("ÁREA TOTAL: " + imovel.getAreaTotal() + " m²");
            System.out.println("VALOR BASE DO ALUGUEL: R$ " + imovel.getValorBaseAluguel());
            System.out.printf("VALOR TOTAL DA LOCAÇÃO: R$ %.2f\n", imovel.calcularValorTotalLocacao());

        }

        teclado.close();
    }
}