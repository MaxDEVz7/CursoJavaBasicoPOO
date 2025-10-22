package TiposCoringas.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class app {

    public static void main(String[] args) {
        List<Object> objects = new ArrayList<>();
        List<Double> doubles = Arrays.asList(1.2, 1.3);
        List<Integer> integers = Arrays.asList(5 ,1, 2, 3);

        copy(doubles, objects);
        printingList(objects);
        copy(integers, objects);
        System.out.println();
        printingList(objects);
    }

    public static void copy (List<? extends Number> origem, List<? super Number> destino){
        // A lista de origem informada no parametro deste metodo é covariante pela forma que foi instaciado. Listas de tipo coringa com covariancia não podem ser atualizadas/add.
         // Já a lista de destino é contravariante, desta forma é possivel a atualização/inserção de novos elementos na lista, porém, não é possivel obte-los/get.
        for (Number number : origem){
            destino.add(number);
        }
    }

    public static void printingList (List<?> list){
        for (Object object : list){
            System.out.print(object + " ");
        }
    }
}