import java.util.Scanner;
public class Ejercicio{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nombre:");
        String nombre = sc.nextLine();
        System.out.println("Cédula:");
        String cedula = sc.nextLine();
        System.out.println("Edad:");
        int edad = sc.nextInt();

        if (edad < 18) {
            System.out.println("Debe ser mayor de edad para registrarse.");
            return;
        }
        System.out.println("Tipo de habitación (sencilla doble suite):");
        sc.nextLine();
        String tipoHabitacion = sc.nextLine();
        System.out.println("Cantidad de habitaciones:");
        int numerodehabitaciones = sc.nextInt();

        EjercicioHotel registro = new EjercicioHotel(nombre , cedula, edad, tipoHabitacion, numerodehabitaciones);

        System.out.println("registro");
        System.out.println("NúmeroRegistro: " + registro.Registro());
        System.out.println("Nombre: " + registro.getNombre());
        System.out.println("Habitacion: " + registro.getTipoHabitacion());
        System.out.println("Cantidad: " + registro.getNumerodehabitaciones());
        System.out.println("Total a pagar: " + registro.CalcularPago());
    }
}