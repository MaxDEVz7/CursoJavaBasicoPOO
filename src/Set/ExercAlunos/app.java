package Set.ExercAlunos;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class app {

    public static void main(String[] args) {
        Set<Integer> alunosA = new HashSet<>();
        Set<Integer> alunosB = new HashSet<>();
        Set<Integer> alunosC = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos alunos há no curso A: ");
        Integer qtdAlunosA = scanner.nextInt();

        for (int i = 0; i < qtdAlunosA; i++) {
            alunosA.add(scanner.nextInt());
        }

        System.out.print("Quantos alunos há no curso B: ");
        Integer qtdAlunosB = scanner.nextInt();

        for (int i = 0; i < qtdAlunosB; i++) {
            alunosB.add(scanner.nextInt());
        }

        System.out.print("Quantos alunos há no curso C: ");
        Integer qtdAlunosC = scanner.nextInt();

        for (int i = 0; i < qtdAlunosC; i++) {
            alunosC.add(scanner.nextInt());
        }

        Set<Integer> todosAlunos = new HashSet<>(alunosA);
        todosAlunos.addAll(alunosB);
        todosAlunos.addAll(alunosC);
        System.out.print("Total de alunos: " + todosAlunos.size());
    }
}
