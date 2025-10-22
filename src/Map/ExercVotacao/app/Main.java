package Map.ExercVotacao.app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> mapVotacao = new LinkedHashMap<>();

        System.out.print("Entre com o caminho do arquivo: ");
        String caminho = scanner.nextLine();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(caminho))){
            String linha = bufferedReader.readLine();
            while (linha != null){
                String[] dadosSeparados = linha.split(",");
                if (mapVotacao.containsKey(dadosSeparados[0])){
                    mapVotacao.put(dadosSeparados[0], Integer.parseInt(dadosSeparados[1]) + mapVotacao.get(dadosSeparados[0]));
                }
                else {
                    mapVotacao.put(dadosSeparados[0], Integer.parseInt(dadosSeparados[1]));
                }
                linha = bufferedReader.readLine();
            }
            for (String key : mapVotacao.keySet()){
                System.out.println(key + ": " + mapVotacao.get(key));
            }
        } catch (Exception e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}
