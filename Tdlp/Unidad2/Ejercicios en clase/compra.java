import java.util.Scanner;

// Una persona realiza compras e ingresa el precio de cada producto.
// Calcula cuántos productos compró y el total.
// Si compra más de 100$, aplica un 5% de descuento.

public class compra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float precio;
        float total = 0;
        int cantidadProductos = 0;

        while (true) {
            System.out.print("Ingrese el precio del producto (0 para terminar): ");
            precio = sc.nextFloat();

            if (precio == 0) {
                break;
            }

            if (precio > 0) {
                cantidadProductos++;
                total += precio;
            } else {
                System.out.println("El precio debe ser mayor que 0.");
            }
        }

        float descuento = 0;
        if (total > 100) {
            descuento = total * 0.05f;
        }

        float totalFinal = total - descuento;

        System.out.println("Cantidad de productos: " + cantidadProductos);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total a pagar: $%.2f%n", totalFinal);

        sc.close();
    }
}