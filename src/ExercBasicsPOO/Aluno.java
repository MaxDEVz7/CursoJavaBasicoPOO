package ExercBasicsPOO;

public class Aluno {

    public String name;
    public double notaTrimestre1;
    public double notaTrimestre2;
    public double notaTrimestre3;

    public double totalNota() {
        double totalNotas = notaTrimestre1 + notaTrimestre2 + notaTrimestre3;
        return totalNotas;
    }

    public boolean aprovado(){
        return totalNota() >= 60;
    }

    public double notaFaltante (){
        return 60 - totalNota();
    }
}
