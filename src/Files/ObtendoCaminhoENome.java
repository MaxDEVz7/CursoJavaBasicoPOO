package Files;

import java.io.File;

public class ObtendoCaminhoENome {

    public static void main(String[] args) {
        String caminho = "C:\\Users\\max.silva\\Downloads\\out.txt";

        File path = new File(caminho);

        System.out.println(path.getName()); // Obtendo nome do arquivo
        System.out.println(path.getParent()); // Obtendo caminho sem o nome do arquivo
        System.out.println(path.getPath()); // Obtendo caminho completo

    }
}
