package Generics.GenericsClass.entity;

import java.util.List;

public class Print <T>{ // O <T> força que quando instaciado uma dependencia sobre essa classe, seja colocado um tipo para ser trabalhado entre <>

    public void printingList(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }
}
