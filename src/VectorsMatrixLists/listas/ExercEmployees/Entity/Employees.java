package VectorsMatrixLists.listas.ExercEmployees.Entity;

public class Employees {

    private Integer idEmployee;
    private String nome;
    private double salar;

    public Employees(int idFunc, String nome, double salar) {
        this.idEmployee = idFunc;
        this.nome = nome;
        this.salar = salar;
    }

    public String toString(){
        return this.nome + ", " + this.salar;
    }

    public Integer getIdEmployee() {
        return idEmployee;
    }

    public void setIdEmployee(Integer idEmployee) {
        this.idEmployee = idEmployee;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalar() {
        return salar;
    }

    public void setSalar(double salar) {
        this.salar = salar;
    }
}
