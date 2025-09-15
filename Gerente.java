public class Gerente extends Empleado {
    private String departamento;

    public Gerente(String nombre, Integer salario, String departamento){
        super(nombre, salario);
        this.departamento = departamento;
    }

    public String getdepartamento(){
        return this.departamento;
    }
}
