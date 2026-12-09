import java.util.Scanner;
 
public class e366 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int conductores;
            do {
                System.out.print("Ingrese la cantidad de conductores: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    conductores = -1;
                } else {
                    conductores = sc.nextInt();
                }
                if (conductores <= 0) {
                    System.out.println("La cantidad de conductores debe ser mayor que cero (Enteros).");
                }
            } while (conductores <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: conductores y sus grupos de 10 registros.
            for (int i = 1; i <= conductores; i++) {
                int totalConductor = 0;
                for (int j = 1; j <= 10; j++) {
                    int distancia;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Conductor " + i + ", registro " + j + " (1-500): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            distancia = -1;
                        } else {
                            distancia = sc.nextInt();
                        }
                        if (distancia >= 1 && distancia <= 500) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 1 y 500.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (distancia < 125) {
                        if (distancia < 25) {
                            clasificacion = "Recorrido muy corto";
                        } else {
                            clasificacion = "Recorrido corto";
                        }
                    } else {
                        // Condicion multiple.
                        if (distancia >= 125 && distancia <= 249) {
                            clasificacion = "Recorrido medio";
                        } else if (distancia >= 250 && distancia <= 374) {
                            clasificacion = "Recorrido largo";
                        } else if (distancia >= 375 && distancia <= 500) {
                            clasificacion = "Recorrido muy largo";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += distancia;
                    totalConductor += distancia;
                    if (distancia > mayorValor) {
                        mayorValor = distancia;
                    }
                    if (distancia < menorValor) {
                        menorValor = distancia;
                    }
                }
                System.out.println("Total procesado del conductor " + i + ": " + totalConductor);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 125) {
                clasificacionFinal = "Actividad de transporte baja";
            } else if (promedio < 250) {
                clasificacionFinal = "Actividad de transporte media";
            } else if (promedio < 375) {
                clasificacionFinal = "Actividad de transporte alta";
            } else {
                clasificacionFinal = "Actividad de transporte excelente";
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
