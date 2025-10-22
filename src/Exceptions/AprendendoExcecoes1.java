package Exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AprendendoExcecoes1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            String[] nomes = scanner.nextLine().split(" ");
            System.out.println("Insira o indice do nome no qual voce quer acessar: ");
            int index = scanner.nextInt();
            System.out.println("Nome: " + nomes[index]);
        }
        catch (InputMismatchException e){
            System.out.println("Entrada invalida. Insira um valor valido (Numerico)");
        }
        catch (IndexOutOfBoundsException e){
            System.out.println("Indice maior que o tamanho do array");
        }finally { // O bloco Finally é executado independentemente se deu certo ou não o Try.
            System.out.println("Fim programa");
        }

    }
}
