package VectorsMatrixLists.Exerc_Vector;

import java.util.Scanner;

public class ExercVetoresNumNegativos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        System.out.println("Quantos num serão inseridos");
        n = sc.nextInt();
        int[] vect = new int[n];

        for (int i = 0; i < vect.length; i++) {
            vect[i] = sc.nextInt();
        }

        for (int i = 0; i < vect.length; i++) {
            if (vect[i] < 0 ){
                System.out.println(vect[i]);
            }
        }

    }
}
