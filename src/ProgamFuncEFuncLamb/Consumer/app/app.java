package ProgamFuncEFuncLamb.Consumer.app;

import ProgamFuncEFuncLamb.SortCLambda.app.model.Entities.Produtos;

import java.util.ArrayList;
import java.util.List;

public class app {

    public static void main(String[] args) {

        List<Produtos> produtos = new ArrayList<>(); // a interface List, possui o método foreach, que realiza um for em cada item da lista.
        // Este método precisa ser chamado com um Consumer como parametro. Este consumer por sua vez realiza uma ação.

        produtos.add(new Produtos("teste", 988.0));
        produtos.add(new Produtos("PRODUTO1", 999.0));
        produtos.add(new Produtos("ola", 1000.6));


        produtos.forEach(Produtos::aumentaPrecoProd);
        // o argumento é um predicado criado por expressão lambda.
        // Caso prefira, pode se criar uma classe que implementa a classe predicate, e passar um objeto dela como parametro.

    }
}
