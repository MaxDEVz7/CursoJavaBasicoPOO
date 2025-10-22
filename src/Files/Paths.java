package Files;

import java.io.File;
import java.io.FileReader;
import java.util.Scanner;

public class Paths {



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira um caminho: ");
        String caminho = sc.nextLine();

        File path = new File(caminho);

        File[] folders = path.listFiles(File::isDirectory);

        for (File folder : folders){
            System.out.println(folder);
        }
        boolean sucess = new File(caminho + "\\Nova Pasta").mkdir();
        if (sucess){
            System.out.println("Nova pasta criada no caminho: C:\\Users\\max.silva\\Downloads");
        }
    }
}
