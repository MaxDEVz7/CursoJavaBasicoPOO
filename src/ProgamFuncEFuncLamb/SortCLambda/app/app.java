package ProgamFuncEFuncLamb.SortCLambda.app;

import ProgamFuncEFuncLamb.SortCLambda.app.model.Entities.Produtos;

import java.util.ArrayList;
import java.util.List;

public class app {

    public static void main(String[] args) {
        // Para realizarmos um sort em uma lista de elementos de uma classe que criamos, precisamos instaciar o método ComparateTo para aquela classe como vimos anteriormente.
        // No entanto vamos ver aqui algumas formas diferentes que podemos realizarmos um sort.
        // 1. Criar um classe que implementa a interface comparator e no metodo sort colocar como parametro o objeto instanciado a partir dessa classe.
        // 2. Instaciação do método através de um classe anonima.
        // 3. Fazer uma função de seta ou expressão lambda para definir o metodo de ordenação

        List<Produtos> produtos = new ArrayList<>();

        produtos.add(new Produtos("teste", 988.0));
        produtos.add(new Produtos("PRODUTO1", 999.0));
        produtos.add(new Produtos("ola", 1000.6));

        produtos.sort((p1, p2) -> p1.getNome().toUpperCase().compareTo(p2.getNome().toUpperCase()));

        for (Produtos produto : produtos){
            System.out.println(produto.toString());
        }
    }
}
