import java.util.Scanner;

public class ape10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final float PRECIO_CAFE = 1.50f;
        final float PRECIO_SANDWICH = 2.50f;
        final float PRECIO_JUGO = 2.00f;

        int numClientes;
        float totalRecaudado = 0.0f;

        System.out.print("Ingrese la cantidad de clientes a atender: ");
        numClientes = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= numClientes; i++) {
            String nombreCliente;
            int tipoProducto;
            int cantidad;
            float precioUnitario = 0.0f;
            float totalCliente = 0.0f;
            String agregarOtro;

            System.out.println("\nCliente # " + i);
            System.out.print("Nombre del cliente: ");
            nombreCliente = scanner.nextLine();

            do {
                do {
                    System.out.print("Tipo de producto (1 = Cafe [$1.50], 2 = Sandwich [$2.50], 3 = Jugo natural [$2.00]): ");
                    tipoProducto = scanner.nextInt();

                    if (tipoProducto < 1 || tipoProducto > 3) {
                        System.out.println("Error, numero de producto invalido. Intente nuevamente.");
                    }
                } while (tipoProducto < 1 || tipoProducto > 3);

                System.out.print("Cantidad de productos que desea comprar: ");
                cantidad = scanner.nextInt();
                scanner.nextLine();

                switch (tipoProducto) {
                    case 1:
                        precioUnitario = PRECIO_CAFE;
                        break;
                    case 2:
                        precioUnitario = PRECIO_SANDWICH;
                        break;
                    case 3:
                        precioUnitario = PRECIO_JUGO;
                        break;
                }

                totalCliente += precioUnitario * cantidad;

                System.out.print("¿Desea añadir otro producto? (s/n): ");
                agregarOtro = scanner.nextLine().trim().toLowerCase();
            } while (agregarOtro.equals("s") || agregarOtro.equals("si"));

            totalRecaudado += totalCliente;

            System.out.printf("Cliente: %s | Valor a pagar: $%.2f%n", nombreCliente, totalCliente);
        }

        System.out.printf("Total recaudado por todas las ventas: $%.2f%n", totalRecaudado);

        scanner.close();
    }
}