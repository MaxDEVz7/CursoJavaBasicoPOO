package HerancaEPolimorfismo.ExercProdutos.app;

import HerancaEPolimorfismo.ExercProdutos.entities.Produtos;
import HerancaEPolimorfismo.ExercProdutos.entities.ProdutosImportados;
import HerancaEPolimorfismo.ExercProdutos.entities.ProdutosUsado;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ExerProdutos {

    public static void main(String[] args) throws ParseException {

        List<Produtos> produtosList = new ArrayList<Produtos>();
        SimpleDateFormat formataData = new SimpleDateFormat("dd/MM/yyyy");

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos serão inseridos: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Qual o tipo do produto? (Comum (c), importado (i), usado (u)): ");
            char escolha = sc.next().charAt(0);
            if (escolha == 'c'){
                System.out.print("Nome produto: ");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.print("Preço: ");
                double price = sc.nextDouble();
                produtosList.add(new Produtos(nome, price));
            }
            else if (escolha == 'i'){
                System.out.print("Nome produto: ");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.print("Preço: ");
                double price = sc.nextDouble();
                System.out.print("Taxa importação: ");
                double taxaImportacao = sc.nextDouble();
                produtosList.add(new ProdutosImportados(nome, price, taxaImportacao));
            } else if (escolha == 'u') {
                System.out.print("Nome produto: ");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.print("Preço: ");
                double price = sc.nextDouble();
                System.out.println("Data de fabricação: ");
                Date dataFabricacao = formataData.parse(sc.next());
                produtosList.add(new ProdutosUsado(nome, price, dataFabricacao));
            }
        }
        for (Produtos produto : produtosList){
            System.out.println(produto.tagPrice());
        }
    }
}
