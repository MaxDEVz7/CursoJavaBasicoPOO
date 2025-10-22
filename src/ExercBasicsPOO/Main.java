package ExercBasicsPOO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno();

        System.out.println("Nome aluno: ");
        aluno.name = sc.nextLine();
        System.out.println("Nota trimestre 1: ");
        aluno.notaTrimestre1 = sc.nextDouble();
        System.out.println("Nota trimestre 2: ");
        aluno.notaTrimestre2 = sc.nextDouble();
        System.out.println("Nota trimestre 3: ");
        aluno.notaTrimestre3 = sc.nextDouble();

        System.out.println("Total nota:" + aluno.totalNota());
        if (aluno.aprovado()){
            System.out.println("Exerc_Basic_POO.Aluno aprovado");
        }
        else {
            System.out.println("Exerc_Basic_POO.Aluno reprovado");
            System.out.println("Nota faltante: " + aluno.notaFaltante());
        }

    }
}