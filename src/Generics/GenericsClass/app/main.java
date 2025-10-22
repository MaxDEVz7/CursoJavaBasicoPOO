package Generics.GenericsClass.app;

import Generics.GenericsClass.entity.Print;

import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {

        Print<String> print = new Print<>();
        List<String> listaNomes = new ArrayList<>();

        listaNomes.add("Max");
        listaNomes.add("Ola");
        listaNomes.add("Maria");
        listaNomes.add("assdas");

        print.printingList(listaNomes);

        List<Integer> listaNumeros = new ArrayList<>();

        listaNumeros.add(2);
        listaNumeros.add(4);
        listaNumeros.add(3);
        listaNumeros.add(1);

        Print<Integer> print2 = new Print<>();

        print2.printingList(listaNumeros);
    }
}
