import java.util.Scanner;
 
public class e370 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int participantes;
            do {
                System.out.print("Ingrese la cantidad de participantes: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    participantes = -1;
                } else {
                    participantes = sc.nextInt();
                }
                if (participantes <= 0) {
                    System.out.println("La cantidad de participantes debe ser mayor que cero (Enteros).");
                }
            } while (participantes <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: participantes y sus grupos de 10 registros.
            for (int i = 1; i <= participantes; i++) {
                int totalParticipante = 0;
                for (int j = 1; j <= 10; j++) {
                    int puntuacion;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Participante " + i + ", registro " + j + " (0-500): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            puntuacion = -1;
                        } else {
                            puntuacion = sc.nextInt();
                        }
                        if (puntuacion >= 0 && puntuacion <= 500) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 0 y 500.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (puntuacion < 125) {
                        if (puntuacion < 25) {
                            clasificacion = "Rendimiento deficiente";
                        } else {
                            clasificacion = "Rendimiento bajo";
                        }
                    } else {
                        // Condicion multiple.
                        if (puntuacion >= 125 && puntuacion <= 249) {
                            clasificacion = "Rendimiento regular";
                        } else if (puntuacion >= 250 && puntuacion <= 374) {
                            clasificacion = "Rendimiento bueno";
                        } else if (puntuacion >= 375 && puntuacion <= 500) {
                            clasificacion = "Rendimiento sobresaliente";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += puntuacion;
                    totalParticipante += puntuacion;
                    if (puntuacion > mayorValor) {
                        mayorValor = puntuacion;
                    }
                    if (puntuacion < menorValor) {
                        menorValor = puntuacion;
                    }
                }
                System.out.println("Total procesado del participante " + i + ": " + totalParticipante);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 125) {
                clasificacionFinal = "Desempeno deportivo bajo";
            } else if (promedio < 250) {
                clasificacionFinal = "Desempeno deportivo medio";
            } else if (promedio < 375) {
                clasificacionFinal = "Desempeno deportivo alto";
            } else {
                clasificacionFinal = "Desempeno deportivo excelente";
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
