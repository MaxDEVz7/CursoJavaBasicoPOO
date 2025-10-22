package VectorsMatrixLists.Matrix;

import java.util.Scanner;

public class Matrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows;
        int contadorDias = 0;
        int columns;
        System.out.println("Num de linhas");
        rows = sc.nextInt();
        System.out.println("Num de colunas");
        columns = sc.nextInt();

        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Source to:");
        int busca;
        busca = sc.nextInt();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (busca == matrix[i][j]) {
                    System.out.println("position: " + i + ", " + j);

                    if (j > 0) {
                        Integer left = matrix[i][j - 1];
                        System.out.println("left: " + left);
                    }
                    if (j < matrix[i].length - 1) {
                        Integer right = matrix[i][j + 1];
                        System.out.println("right: " + right);
                    }
                    if (i > 0) {
                        Integer up = matrix[i - 1][j];
                        System.out.println("up: " + up);
                    }

                    if (i < matrix.length - 1) {
                        Integer down = matrix[i + 1][j];
                        System.out.println("down: " + down);
                    }
                }
            }
        }
    }
}

