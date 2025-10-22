package Files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriter {

    public static void main(String[] args) {

        String[] lines = {"ola", "mundo", "how are you?"};
        String caminho = "C:\\Users\\max.silva\\Downloads\\out.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))){ // Ao instanciar o FileWriter com (caminho, true). Tudo será adicionado e não sobrescrito.
            for (String line : lines){
                bw.write(line);
                bw.newLine();
            }
        }
        catch (IOException e){
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}
