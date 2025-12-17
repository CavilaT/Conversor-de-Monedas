import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);

    public void mostrar() {
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("************************************************");
            System.out.println(" CONVERSOR DE MONEDAS - CHALLENGE ALURA");
            System.out.println("1 - CLP → USD");
            System.out.println("2 - CLP → EUR");
            System.out.println("3 - CLP → ARS");
            System.out.println("4 - CLP → PEN");
            System.out.println("5 - Salir");
            System.out.print("Seleccione una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("❌ Entrada inválida");
                sc.next();
                continue;
            }

            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                convertir(opcion);
            }
        }
        System.out.println("Gracias por usar el conversor");
    }

    private void convertir(int opcion) {
        System.out.print("Ingrese el monto: ");

        if (!sc.hasNextDouble()) {
            System.out.println("❌ Monto inválido");
            sc.next();
            return;
        }

        double monto = sc.nextDouble();
        if (monto <= 0) {
            System.out.println("❌ El monto debe ser mayor a 0");
            return;
        }

        String destino = switch (opcion) {
            case 1 -> "USD";
            case 2 -> "EUR";
            case 3 -> "ARS";
            case 4 -> "PEN";
            default -> "";
        };

        try {
            double resultado = Conversor.convertir(monto, "CLP", destino);
            System.out.println("Resultado: " + resultado + " " + destino);
        } catch (Exception e) {
            System.out.println("❌ Error en la conversión");
        }
    }
}