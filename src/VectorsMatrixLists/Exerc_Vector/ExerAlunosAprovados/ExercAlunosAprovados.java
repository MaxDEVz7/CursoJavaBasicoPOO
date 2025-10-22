package VectorsMatrixLists.Exerc_Vector.ExerAlunosAprovados;

import VectorsMatrixLists.Exerc_Vector.ExerAlunosAprovados.Entity.Alunos;

import java.util.Scanner;

public class ExercAlunosAprovados {

    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        Alunos[] alunos = new Alunos[n];
        scanner.nextLine();

        for (int i = 0; i < alunos.length; i++) {
            alunos[i] = new Alunos(scanner.nextLine(), scanner.nextDouble(), scanner.nextDouble());
            scanner.nextLine();
        }

        System.out.println("Alunos aprovados");
        for (int i = 0; i < alunos.length; i++) {
            if ((alunos[i].getNota1() + alunos[i].getNota2()) / 2 > 6.0){
                System.out.println(alunos[i].getNome());
            }
        }

    }
}
