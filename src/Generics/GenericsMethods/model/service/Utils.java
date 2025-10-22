package Generics.GenericsMethods.model.service;
import Generics.GenericsMethods.entities.Product;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static <T extends Comparable<? super T>> T max (List<T> list) throws Exception {

        if (list.isEmpty()){
            throw new Exception("Lista Vazia");
        }
        T max = list.get(0);
        for (T element : list){
            if(element.compareTo(max) > 0){
                max = element;
            }
        }
        return max;
    }
}
