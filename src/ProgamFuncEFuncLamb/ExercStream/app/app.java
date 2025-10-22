package ProgamFuncEFuncLamb.ExercStream.app;

import ProgamFuncEFuncLamb.ExercStream.entities.Funcionario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class app {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Funcionario> funcionarios = new ArrayList<>();
        String caminho = "C:\\Users\\max.silva\\Downloads\\in4.txt";

        Double value = scanner.nextDouble();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(caminho))){
            String linha = bufferedReader.readLine();

            while (linha != null){
                linha = linha.replaceAll("\"", "");
                String[] dadosSeparados = linha.split(",");
                funcionarios.add(new Funcionario(dadosSeparados[0], dadosSeparados[1], Double.parseDouble(dadosSeparados[2])));
                linha = bufferedReader.readLine();
            }

            List<String> emailsFunc = funcionarios.stream()
                    .filter(f ->f.getSalario() > value)
                    .map(Funcionario::getEmail).toList();
            emailsFunc = emailsFunc.stream().sorted().toList();
            emailsFunc.forEach(System.out :: println);

            Double sum = funcionarios.stream()
                    .filter(f -> f.getNome().charAt(0) == 'M')
                    .map(Funcionario::getSalario)
                    .reduce(0.0, Double::sum);

            System.out.println(sum);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
