import java.util.Scanner;
 
public class e365 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int operarios;
            do {
                System.out.print("Ingrese la cantidad de operarios: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    operarios = -1;
                } else {
                    operarios = sc.nextInt();
                }
                if (operarios <= 0) {
                    System.out.println("La cantidad de operarios debe ser mayor que cero (Enteros).");
                }
            } while (operarios <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: operarios y sus grupos de 10 registros.
            for (int i = 1; i <= operarios; i++) {
                int totalOperario = 0;
                for (int j = 1; j <= 10; j++) {
                    int produccion;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Operario " + i + ", registro " + j + " (10-2000): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            produccion = -1;
                        } else {
                            produccion = sc.nextInt();
                        }
                        if (produccion >= 10 && produccion <= 2000) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 10 y 2000.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (produccion < 500) {
                        if (produccion < 100) {
                            clasificacion = "Produccion critica";
                        } else {
                            clasificacion = "Produccion baja";
                        }
                    } else {
                        // Condicion multiple.
                        if (produccion >= 500 && produccion <= 999) {
                            clasificacion = "Produccion media";
                        } else if (produccion >= 1000 && produccion <= 1499) {
                            clasificacion = "Produccion alta";
                        } else if (produccion >= 1500 && produccion <= 2000) {
                            clasificacion = "Produccion excelente";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += produccion;
                    totalOperario += produccion;
                    if (produccion > mayorValor) {
                        mayorValor = produccion;
                    }
                    if (produccion < menorValor) {
                        menorValor = produccion;
                    }
                }
                System.out.println("Total procesado del operario " + i + ": " + totalOperario);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 500) {
                clasificacionFinal = "Desempeno bajo";
            } else if (promedio < 1000) {
                clasificacionFinal = "Desempeno medio";
            } else if (promedio < 1500) {
                clasificacionFinal = "Desempeno alto";
            } else {
                clasificacionFinal = "Desempeno excelente";
            }
            System.out.println("\nINFORME GENERAL");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros validos: " + registrosValidos);
            System.out.println("Registros rechazados: " + registrosRechazados);
            System.out.printf("Promedio: %.2f%n", promedio);
            System.out.println("Mayor valor: " + mayorValor);
            System.out.println("Menor valor: " + menorValor);
            System.out.println("Clasificacion final: " + clasificacionFinal);
            System.out.print("¿Desea realizar otra operacion? (S/N): ");
            repetir = sc.next().trim().toUpperCase().charAt(0);
        } while (repetir == 'S');
        sc.close();
        System.out.println("Programa finalizado.");
    }
}
