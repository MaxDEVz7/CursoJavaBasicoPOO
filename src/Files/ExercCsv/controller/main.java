package Files.ExercCsv.controller;

import Files.ExercCsv.model.Produto;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;

public class main {

    public static void main(String[] args) {
        String caminhoCsv = "C:\\Users\\max.silva\\Downloads\\in.csv";
        Collection<Produto> produtos = new ArrayList<>();

        String caminhoDiretorio = new File(caminhoCsv).getParent();

        Boolean sucess = new File(caminhoDiretorio + "\\out").mkdir();

        String caminhoNovoCsv = caminhoDiretorio + "\\out\\summary.csv";




        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(caminhoCsv))){

            String line = bufferedReader.readLine();
            while (line != null){
                line = line.replaceAll("\"", "");
                String[] dadosSeparados = line.split(",");
                String nomeProduto = dadosSeparados[0];
                Double precoUnit = Double.parseDouble(dadosSeparados[1]);
                Integer quantidade = Integer.parseInt(dadosSeparados[2]);
                line = bufferedReader.readLine();
                produtos.add(new Produto(nomeProduto, precoUnit*quantidade));
            }

            try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(caminhoNovoCsv, true))){
                for (Produto produto : produtos){
                    System.out.println("Adicionando em novo arquivo: " + produto.getNomeProduto() + ", " + produto.getValorTotProd());
                    bufferedWriter.write(produto.getNomeProduto() +"," + produto.getValorTotProd()+ "\n");
                }
            }
        }
        catch (IOException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

}
