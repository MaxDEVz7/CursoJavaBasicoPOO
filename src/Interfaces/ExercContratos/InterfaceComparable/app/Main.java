package Interfaces.ExercContratos.InterfaceComparable.app;

import Interfaces.ExercContratos.InterfaceComparable.entities.Funcionario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        String caminhoCsv = "C:\\Users\\max.silva\\Downloads\\in2.csv";
        List<Funcionario> funcionarios = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(caminhoCsv))){

            String linha = bufferedReader.readLine();

            while (linha != null){
                linha = linha.replaceAll("\"", "");
                String[] dadosSeparados = linha.split(",");
                funcionarios.add(new Funcionario(dadosSeparados[0], Double.parseDouble(dadosSeparados[1])));
                linha = bufferedReader.readLine();
            }

            Collections.sort(funcionarios);
        for (Funcionario funcionario : funcionarios){
            System.out.println(funcionario.getNome() + ", " + funcionario.getSalario());
        }

        }catch (IOException e){
            System.out.println("ERRO: " + e.getMessage() + " || " + e.getCause());
        }
    }
}