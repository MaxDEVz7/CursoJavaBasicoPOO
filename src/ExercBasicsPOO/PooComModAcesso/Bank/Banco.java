package ExercBasicsPOO.PooComModAcesso.Bank;

import ExercBasicsPOO.PooComModAcesso.entity.ContaBancaria;
import ExercBasicsPOO.PooComModAcesso.util.AberturaConta;
import ExercBasicsPOO.PooComModAcesso.util.Caixa;

import java.util.Scanner;

public class Banco {

    public static void main(String[] args) {


        ContaBancaria contaBancaria;
        Scanner sc = new Scanner(System.in);
        String numConta;
        String nomeTitular;
        int escolha;
        double depositoEsaque;

        contaBancaria = AberturaConta.aberturaDeConta();

        System.out.println("CONTA: " + contaBancaria.toString());

        System.out.println("Qual operaçao deseja fazer? [1] saque [2] deposito [3] sair");
        escolha = sc.nextInt();

        double valor;
        switch (escolha){
            case 1:
                System.out.println("Qual valor deseja sacar");
                depositoEsaque = sc.nextDouble();
                Caixa.saque(contaBancaria, depositoEsaque);
                break;
            case 2:
                System.out.println("Qual valor deseja sacar");
                depositoEsaque = sc.nextDouble();
                Caixa.deposito(contaBancaria, depositoEsaque);
            default: break;
        }
        System.out.println(contaBancaria);
        sc.close();
    }
}