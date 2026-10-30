package exercicios.exercicio06;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Ingresso> ingressos = new ArrayList<>();

        int opcao = 0;

        while (opcao != 3) {

            System.out.println("\nCADASTRO DE INGRESSOS");
            System.out.println("1 - INGRESSO VIP");
            System.out.println("2 - INGRESSO MEIA");
            System.out.println("3 - FINALIZAR CADASTRO");
            System.out.print("ESCOLHA UMA OPÇÃO: ");
            opcao = teclado.nextInt();

            teclado.nextLine();

            if (opcao == 1) {

                System.out.println("\nDIGITE OS DADOS DO INGRESSO VIP");

                System.out.print("NOME DO EVENTO: ");
                String nomeEvento = teclado.nextLine();

                System.out.print("PREÇO BASE: ");
                double precoBase = teclado.nextDouble();

                System.out.print("VALOR DO CAMAROTE: ");
                double valorCamarote = teclado.nextDouble();

                System.out.print("POSSUI OPEN BAR? (0 = NÃO) (1 = SIM): ");
                boolean temOpenBar = teclado.nextInt() == 1 ? true : false;

                Ingresso ingressoVIP = new IngressoVIP(nomeEvento, precoBase, valorCamarote, temOpenBar);
                ingressos.add(ingressoVIP);

            } else if (opcao == 2) {

                System.out.println("\nDIGITE OS DADOS DO INGRESSO MEIA");

                System.out.print("NOME DO EVENTO: ");
                String nomeEventoMeia = teclado.nextLine();

                System.out.print("PREÇO BASE: ");
                double precoBaseMeia = teclado.nextDouble();

                teclado.nextLine();

                System.out.print("DOCUMENTO COMPROBATÓRIO: ");
                String documentoComprobatorio = teclado.nextLine();

                System.out.print("PERCENTUAL DE DESCONTO: ");
                double percentualDesconto = teclado.nextDouble();

                Ingresso ingressoMeia = new IngressoMeia(nomeEventoMeia, precoBaseMeia, documentoComprobatorio, percentualDesconto);
                ingressos.add(ingressoMeia);

            } else if (opcao != 3) {

                System.out.println("OPÇÃO INVÁLIDA!");

            }
        }

        System.out.println("\nRESULTADO DOS INGRESSOS:");

        for (Ingresso ingresso : ingressos) {

            System.out.println("\nNOME DO EVENTO: " + ingresso.getNomeEvento());
            System.out.println("PREÇO BASE: R$ " + ingresso.getPrecoBase());
            System.out.printf("PREÇO FINAL: R$ %.2f%n", ingresso.calcularPrecoFinal());

        }

        teclado.close();
    }
}