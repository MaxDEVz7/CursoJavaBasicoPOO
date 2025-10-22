package Métods_statics;

import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("valor dol: ");
        double dolar= sc.nextDouble();

        System.out.println("quantos dol voce deseja comprar: ");
        double compra = sc.nextDouble();

        System.out.printf("valor da compra: %.2f\n", CalculatorForConversion.converteBRL(compra, dolar));
    }
}
