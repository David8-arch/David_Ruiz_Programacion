import java.util.Scanner;
 
public class e373 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int facturas;
            do {
                System.out.print("Ingrese la cantidad de facturas: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    facturas = -1;
                } else {
                    facturas = sc.nextInt();
                }
                if (facturas <= 0) {
                    System.out.println("La cantidad de facturas debe ser mayor que cero (Enteros).");
                }
            } while (facturas <= 0);
            float totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            float mayorValor = -Float.MAX_VALUE;
            float menorValor = Float.MAX_VALUE;
            // Ciclos anidados: facturas y sus grupos de 10 registros.
            for (int i = 1; i <= facturas; i++) {
                float totalFactura = 0;
                for (int j = 1; j <= 10; j++) {
                    float importe;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Factura " + i + ", registro " + j + " (1-10000): ");
                        if (!sc.hasNextFloat()) {
                            sc.next();
                            importe = -1;
                        } else {
                            importe = sc.nextFloat();
                        }
                        if (importe >= 1 && importe <= 10000) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 1 y 10000.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (importe < 2500) {
                        if (importe < 500) {
                            clasificacion = "Importe minimo";
                        } else {
                            clasificacion = "Importe bajo";
                        }
                    } else {
                        // Condicion multiple.
                        if (importe >= 2500 && importe < 5000) {
                            clasificacion = "Importe medio";
                        } else if (importe >= 5000 && importe < 7500) {
                            clasificacion = "Importe alto";
                        } else if (importe >= 7500 && importe <= 10000) {
                            clasificacion = "Importe muy alto";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += importe;
                    totalFactura += importe;
                    if (importe > mayorValor) {
                        mayorValor = importe;
                    }
                    if (importe < menorValor) {
                        menorValor = importe;
                    }
                }
                System.out.printf("Total procesado de la factura " + i + ": %.2f%n", totalFactura);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 2500) {
                clasificacionFinal = "Facturacion baja";
            } else if (promedio < 5000) {
                clasificacionFinal = "Facturacion media";
            } else if (promedio < 7500) {
                clasificacionFinal = "Facturacion alta";
            } else {
                clasificacionFinal = "Facturacion excelente";
            }
            System.out.println("\nINFORME GENERAL");
            System.out.printf("Total procesado: %.2f%n", totalProcesado);
            System.out.println("Registros validos: " + registrosValidos);
            System.out.println("Registros rechazados: " + registrosRechazados);
            System.out.printf("Promedio: %.2f%n", promedio);
            System.out.printf("Mayor valor: %.2f%n", mayorValor);
            System.out.printf("Menor valor: %.2f%n", menorValor);
            // Calculo del impuesto (IVA 15%) sobre el total procesado.
            float iva = totalProcesado * 0.15f;
            System.out.printf("IVA (15%%): %.2f%n", iva);
            System.out.printf("Total con IVA: %.2f%n", totalProcesado + iva);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("¿Desea realizar otra operacion? (S/N): ");
            repetir = sc.next().trim().toUpperCase().charAt(0);
        } while (repetir == 'S');
        sc.close();
        System.out.println("Programa finalizado.");
    }
}
