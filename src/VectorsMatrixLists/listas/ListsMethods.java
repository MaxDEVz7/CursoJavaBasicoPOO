package VectorsMatrixLists.listas;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ListsMethods {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();

        //add

        for (int i = 0; i < 5; i++) {
            nomes.add("teste" + i);
        }

        //remove
        for (int i = 0; i < 5; i++) {
            nomes.remove("teste" + i); // pode ser por indices também nomes.remove(1)
        }

        System.out.println(nomes);
        System.out.println("------------------");

        // populando

        nomes.add("Ola mundo");
        nomes.add("Tee");
        nomes.add("Oi"); // Podemos também informar o index que queremos que o elemento seja incluido assim .add(2, "Olamundo")
        nomes.add("TESTE");
        nomes.add("slc");
        nomes.add(1,"mundo");

        System.out.println(nomes);

        System.out.println("-----------------------");
        //removeif

        nomes.removeIf(x -> x.charAt(0) == 'O');

        System.out.println(nomes);
        System.out.println("-----------------------");

        // filter and stream

        List<String> result = nomes.stream().filter(x -> x.charAt(0) == 'T').collect(Collectors.toList()); // podemos trocar o .toList() por .collect(Collectors.toList())
        System.out.println(result);

        // encontrando o primeiro resultado de um filter

        String primeiro = nomes.stream().filter(x -> x.charAt(0) == 'T').findFirst().orElse(null);
        System.out.println(primeiro);
    }
}
