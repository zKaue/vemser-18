package exercicios.exercicio02;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Veiculo> frota = new ArrayList<>();

        for (int i = 0; i < 2; i++) {

            if (i == 0) {

                System.out.println("DIGITE OS DADOS DO CARRO");

                System.out.print("MARCA: ");
                String marca = teclado.nextLine();

                System.out.print("MODELO: ");
                String modelo = teclado.nextLine();

                System.out.print("ANO DE FABRICAÇÃO: ");
                int anoFabricacao = teclado.nextInt();

                System.out.print("PREÇO BASE: ");
                double precoBase = teclado.nextDouble();

                System.out.print("QUANTIDADE DE PORTAS: ");
                int quantidadePortas = teclado.nextInt();

                System.out.print("POSSUI AR-CONDICIONADO? (0 = NÃO) (1 = SIM): ");
                boolean temArCondicionado = teclado.nextInt() == 1 ? true : false;

                Veiculo carro = new Carro(marca, modelo, anoFabricacao, precoBase, quantidadePortas, temArCondicionado);
                frota.add(carro);

                teclado.nextLine();

            } else {

                System.out.println("\nDIGITE OS DADOS DO CAMINHÃO");

                System.out.print("MARCA: ");
                String marcaCaminhao = teclado.nextLine();

                System.out.print("MODELO: ");
                String modeloCaminhao = teclado.nextLine();

                System.out.print("ANO DE FABRICAÇÃO: ");
                int anoFabricacaoCaminhao = teclado.nextInt();

                System.out.print("PREÇO BASE: ");
                double precoBaseCaminhao = teclado.nextDouble();

                System.out.print("CAPACIDADE DE CARGA (TONELADAS): ");
                double capacidadeCargaToneladas = teclado.nextDouble();

                System.out.print("QUANTIDADE DE EIXOS: ");
                int quantidadeEixos = teclado.nextInt();

                Veiculo caminhao = new Caminhao(marcaCaminhao, modeloCaminhao, anoFabricacaoCaminhao, precoBaseCaminhao, capacidadeCargaToneladas, quantidadeEixos);
                frota.add(caminhao);

                teclado.nextLine();
            }
        }

        System.out.println("\nRESULTADO DOS VEÍCULOS:");

        for (Veiculo veiculo : frota) {

            System.out.println("\nMARCA: " + veiculo.getMarca());
            System.out.println("MODELO: " + veiculo.getModelo());
            System.out.println("ANO DE FABRICAÇÃO: " + veiculo.getAnoFabricacao());
            System.out.println("PREÇO BASE: R$ " + veiculo.getPrecoBase());
            System.out.printf("IMPOSTO: R$ %.2f\n", veiculo.calcularImposto());

        }

        teclado.close();
    }
}