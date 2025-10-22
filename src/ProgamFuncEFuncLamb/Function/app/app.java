package ProgamFuncEFuncLamb.Function.app;

import ProgamFuncEFuncLamb.SortCLambda.app.model.Entities.Produtos;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class app {

    public static void main(String[] args) {
        List<Produtos> produtos = new ArrayList<>();

        produtos.add(new Produtos("teste", 988.0));
        produtos.add(new Produtos("PRODUTO1", 999.0));
        produtos.add(new Produtos("ola", 1000.6));

        Function<Produtos, String> func = p -> p.getNome().toUpperCase();

        List<String> nomes = produtos.stream().map(func).toList();

        nomes.forEach(System.out:: println);
    }
}
