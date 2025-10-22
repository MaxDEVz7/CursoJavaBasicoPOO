package Exceptions.ExercicioAccountLimitWithDraw.controller;

import Exceptions.ExercicioAccountLimitWithDraw.Entities.Account;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



        System.out.println("Insira os dados da conta: ");
        System.out.println();
        System.out.print("Numero: ");
        Integer numConta = scanner.nextInt();
        System.out.println("Titular: ");
        String nomeTitular = scanner.next();
        scanner.nextLine();
        System.out.println("Saldo inicial: ");
        Double saldoInicial = scanner.nextDouble();
        System.out.println("Limite de saque");
        Double limiteSaque = scanner.nextDouble();
        Account account = new Account(numConta, nomeTitular, saldoInicial, limiteSaque);

        System.out.println("Qual o valor do saque: ");
        Double valorSaque = scanner.nextDouble();

        account.withdraw(valorSaque);
    }

}
