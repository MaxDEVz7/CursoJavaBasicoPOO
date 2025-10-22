package ExercBasicsPOO.PooComModAcesso.util;

import ExercBasicsPOO.PooComModAcesso.entity.ContaBancaria;

import java.util.Scanner;

public class AberturaConta {

    public static ContaBancaria aberturaDeConta() {

        double depositoEsaque;
        String numConta;
        String nomeTitular;
        int escolha;
        Scanner sc = new Scanner(System.in);

        System.out.println("Abertura de conta:\n");

        System.out.print("Digite o número da conta nova: ");
        numConta = sc.nextLine();
        System.out.print("\nQual o nome do titular da conta?");
        nomeTitular = sc.nextLine();
        System.out.print("\nDeseja abrir sua conta com um deposito inicial? ([1] sim [0] não)");
        escolha = sc.nextInt();
        if (escolha == 1) {
            System.out.println("Qual valor do deposito inicial?");
            depositoEsaque = sc.nextDouble();
            return new ContaBancaria(numConta, nomeTitular, depositoEsaque);
        } else {
            return new ContaBancaria(numConta, nomeTitular);
        }
    }
}
