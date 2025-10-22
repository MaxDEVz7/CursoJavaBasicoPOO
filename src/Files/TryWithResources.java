package Files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResources {

    public static void main(String[] args) {
        String caminho = "C:\\Users\\max.silva\\Downloads\\teste.txt";

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(caminho))){ // Instanciando direto na chamada do try
            String line = bufferedReader.readLine();

            while (line != null){
                System.out.println(line);
                line = bufferedReader.readLine();
            }
        }
        catch (IOException e){
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}
