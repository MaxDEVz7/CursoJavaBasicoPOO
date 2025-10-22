package ProgamFuncEFuncLamb.Predicate.app;

import ProgamFuncEFuncLamb.SortCLambda.app.model.Entities.Produtos;

import java.util.ArrayList;
import java.util.List;

public class app {

    public static void main(String[] args) {

        List<Produtos> produtos = new ArrayList<>();

        produtos.add(new Produtos("teste", 988.0));
        produtos.add(new Produtos("PRODUTO1", 999.0));
        produtos.add(new Produtos("ola", 1000.6));

        produtos.removeIf(p -> p.getPrice() > 990); // o argumento é predicado criado por expressão lambda.
        // Caso prefira, pode se criar uma classe que implementa a classe predicate, e passar um objeto dela como parametro.


    }
}
