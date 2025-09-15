import java.util.Scanner;

public class Main {

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese nombre: ");
        String nombreEmple = sc.nextLine();
        System.out.print("Ingrese el saldo: ");
        Integer saldoEmple = sc.nextInt();
        sc.nextLine();
        Empleado empleado = new Empleado(nombreEmple, saldoEmple);

        System.out.print("Ingrese el nombre: ");
        String nombreGere = sc.nextLine();
        System.out.print("Ingrese el saldo");
        Integer saldoGere = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el departamento");
        String departamento = sc.nextLine();
        Gerente gerente = new Gerente(nombreGere, saldoGere, departamento );

        System.out.println("Información del empleado");
        System.out.println("El nombre es: " + nombreEmple);
        System.out.println("El saldo es: " + saldoEmple);

        System.out.println("Información del gerente");
        System.out.println("El nombre del gerente es: " + nombreGere);
        System.out.println("El saldo es: " + saldoGere);
        System.out.println("El departamento es: " + departamento);
    }
}

