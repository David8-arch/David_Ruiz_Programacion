import java.util.Scanner;

public class ConversorCoordenadas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String entradax;

        do {
            System.out.print("Ingrese la coordenada X (o escriba 'salir' para terminar): ");
            entradax = scanner.next();

            if (!entradax.equalsIgnoreCase("salir")) {
                System.out.print("Ingrese la coordenada Y: ");
                String entraday = scanner.next();

                double x = Double.parseDouble(entradax);
                double y = Double.parseDouble(entraday);
                double latitud = x * 0.008983;
                double longitud = y * 0.008983;

                String cuadrante;
                if (x > 0 && y > 0) {
                    cuadrante = "Primer cuadrante (+, +)";
                } else if (x < 0 && y > 0) {
                    cuadrante = "Segundo cuadrante (-, +)";
                } else if (x < 0 && y < 0) {
                    cuadrante = "Tercer cuadrante (-, -)";
                } else if (x > 0 && y < 0) {
                    cuadrante = "Cuarto cuadrante (+, -)";
                } else {
                    cuadrante = "Sobre uno de los ejes";
                }

                double anguloRadianes = Math.atan2(y, x);
                double anguloGrados = Math.toDegrees(anguloRadianes);

                String orientacion;
                if (x == 0 && y == 0) {
                    orientacion = "Origen (0, 0)";
                } else if (y >= 0) {
                    if (x >= 0) {
                        orientacion = "Noreste (NE)";
                    } else {
                        orientacion = "Noroeste (NO)";
                    }
                } else {
                    if (x >= 0) {
                        orientacion = "Sureste (SE)";
                    } else {
                        orientacion = "Suroeste (SO)";
                    }
                }

                System.out.println("\n Coordenadas geográficas");
                System.out.println("Latitud: " + latitud);
                System.out.println("Longitud: " + longitud);
                System.out.println("Cuadrante: " + cuadrante);
                System.out.println("Rumbo / Ángulo: " + String.format("%.2f", anguloGrados) + "°");
                System.out.println("Orientación: " + orientacion);
            }
            
        } while (!entradax.equalsIgnoreCase("salir"));

        System.out.println("Saliendo del programa...");
        scanner.close();
    }
}