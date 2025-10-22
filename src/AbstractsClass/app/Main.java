package AbstractsClass.app;

import AbstractsClass.entities.Contribuinte;
import AbstractsClass.entities.PessoaFisica;
import AbstractsClass.entities.PessoaJuridica;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Collection<Contribuinte> contribuintes = new ArrayList<>();

        System.out.print("Insira o numero de contribuintes: ");
        BigDecimal numContribuintes = BigDecimal.valueOf(sc.nextInt());

        for (int i = 0; i < numContribuintes.intValue(); i++) {
            System.out.print("Qual será o tipo de contribuinte (F/J):");
            if(sc.next().charAt(0) == 'F'){
                sc.nextLine();
                System.out.print("Qual o nome: ");
                String nome = sc.nextLine();
                System.out.print("Qual a renda anual desta pessoa: ");
                BigDecimal rendaAnual = BigDecimal.valueOf(sc.nextDouble());
                System.out.print("Qual o gasto anual com saude dessa pessoa: ");
                BigDecimal gastoSaude = BigDecimal.valueOf(sc.nextDouble());
                Contribuinte contribuinte = new PessoaFisica(nome, rendaAnual, gastoSaude);
                contribuintes.add(contribuinte);
                contribuinte.imposto();
            }
            else {
                sc.nextLine();
                System.out.print("Qual o nome: ");
                String nome = sc.nextLine();
                System.out.print("Qual a renda anual desta empresa: ");
                BigDecimal rendaAnual = BigDecimal.valueOf(sc.nextDouble());
                System.out.print("Qual o numero de funcionario desta empresa: ");
                BigDecimal numeroFunc = BigDecimal.valueOf(sc.nextInt());
                Contribuinte contribuinte = new PessoaJuridica(nome, rendaAnual, numeroFunc);
                contribuintes.add(contribuinte);
                contribuinte.imposto();
            }
        }

        for (Contribuinte contribuinte : contribuintes) {
            System.out.println("Contribuinte: " + contribuinte.getNome());
            System.out.println("Imposto a pagar: " + contribuinte.getImposto());
        }
    }
}
