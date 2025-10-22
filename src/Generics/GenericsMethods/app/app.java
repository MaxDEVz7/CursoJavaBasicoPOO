package Generics.GenericsMethods.app;

import Generics.GenericsMethods.entities.Product;
import Generics.GenericsMethods.model.service.Utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class app {

    public static void main(String[] args) {
        String arquivo = "C:\\Users\\max.silva\\Downloads\\in2.csv";
        List<Product> list = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(arquivo))){

            String linha = bufferedReader.readLine();

            while (linha != null) {
                linha = linha.replaceAll("\"", "");
                String[] dadosSeparados = linha.split(",");
                list.add(new Product(dadosSeparados[0], Double.parseDouble(dadosSeparados[1])));
                linha = bufferedReader.readLine();
            }

            System.out.println("Produto mais caro: " + Utils.max(list));

        }
        catch (Exception e){
            System.out.println("ERRO: "+ e.getMessage());
        }
    }
}
