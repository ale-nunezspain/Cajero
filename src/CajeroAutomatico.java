import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String claveCorrecta = "caca123";

        System.out.print("Ingrese contraseña: ");
        String clave = teclado.nextLine();

        if(!clave.equals(claveCorrecta)){
            System.out.println("Contraseña incorrecta.");
            return;
        }

        double saldo = 1000;
        int opcion;

        do {
            System.out.println("\n===== CAJERO AUTOMÁTICO =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("\nPlata: $" + saldo);
                    break;

                case 2:
                    System.out.print("Ingrese monto a depositar: ");
                    double deposito = teclado.nextDouble();
                    saldo += deposito;
                    System.out.println("\nDepósito realizado.");
                    break;

                case 3:
                    System.out.print("Ingrese monto a retirar: ");
                    double retiro = teclado.nextDouble();

                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("\nRetiro realizado.");
                    } else {
                        System.out.println("\nNo hay plata.");
                    }
                    break;

                case 4:
                    System.out.println("\nGracias por usar el cajero.");
                    break;

                default:
                    System.out.println("\nOpción inválida.");
            }

        } while (opcion != 4);

        teclado.close();
    }
}