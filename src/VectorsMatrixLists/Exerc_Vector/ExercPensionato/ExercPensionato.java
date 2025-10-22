package VectorsMatrixLists.Exerc_Vector.ExercPensionato;

import VectorsMatrixLists.Exerc_Vector.ExercPensionato.Entity.Estudantes;

import java.util.Scanner;

public class ExercPensionato {
    public static void main(String[] args) {
        int n;
        String nome;
        String email;
        int quartoAlugado;
        System.out.print("Quantos quartos serão alugados: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        sc.nextLine();

        Estudantes[] quartos = new Estudantes[10];

        for (int i = 0; i < n; i++) {
            System.out.print("Nome: ");
            nome = sc.nextLine();
            System.out.print("\nemail: ");
            email = sc.nextLine();
            System.out.print("\nquarto: ");
            quartoAlugado = sc.nextInt();
            sc.nextLine();
            quartos[quartoAlugado] = new Estudantes(nome, email);
        }

        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] != null){
                System.out.println("Quarto: " + i + " alugado por: " + quartos[i].getNome() + " email: " + quartos[i].getEmail());
            }
        }
    }
}
