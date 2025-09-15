public class Empleado{
    private String nombre;
    private Integer salario;

    public Empleado(String nombre, Integer salario){
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getnombre(){
        return this.nombre;
    }

    public Integer getsalario(){
        return this.salario;
    }
}