import java.util.Scanner;
 
public class e372 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int trabajadores;
            do {
                System.out.print("Ingrese la cantidad de trabajadores: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    trabajadores = -1;
                } else {
                    trabajadores = sc.nextInt();
                }
                if (trabajadores <= 0) {
                    System.out.println("La cantidad de trabajadores debe ser mayor que cero (Enteros).");
                }
            } while (trabajadores <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: trabajadores y sus grupos de 10 registros.
            for (int i = 1; i <= trabajadores; i++) {
                int totalTrabajador = 0;
                for (int j = 1; j <= 10; j++) {
                    int horas;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Trabajador " + i + ", registro " + j + " (0-240): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            horas = -1;
                        } else {
                            horas = sc.nextInt();
                        }
                        if (horas >= 0 && horas <= 240) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 0 y 240.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (horas < 60) {
                        if (horas < 20) {
                            clasificacion = "Asistencia critica";
                        } else {
                            clasificacion = "Asistencia baja";
                        }
                    } else {
                        // Condicion multiple.
                        if (horas >= 60 && horas <= 119) {
                            clasificacion = "Asistencia regular";
                        } else if (horas >= 120 && horas <= 179) {
                            clasificacion = "Asistencia buena";
                        } else if (horas >= 180 && horas <= 240) {
                            clasificacion = "Asistencia completa";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += horas;
                    totalTrabajador += horas;
                    if (horas > mayorValor) {
                        mayorValor = horas;
                    }
                    if (horas < menorValor) {
                        menorValor = horas;
                    }
                }
                System.out.println("Total procesado del trabajador " + i + ": " + totalTrabajador);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 60) {
                clasificacionFinal = "Cumplimiento laboral bajo";
            } else if (promedio < 120) {
                clasificacionFinal = "Cumplimiento laboral medio";
            } else if (promedio < 180) {
                clasificacionFinal = "Cumplimiento laboral alto";
            } else {
                clasificacionFinal = "Cumplimiento laboral excelente";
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
