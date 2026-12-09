import java.util.Scanner;
 
public class e369 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int pacientes;
            do {
                System.out.print("Ingrese la cantidad de pacientes: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    pacientes = -1;
                } else {
                    pacientes = sc.nextInt();
                }
                if (pacientes <= 0) {
                    System.out.println("La cantidad de pacientes debe ser mayor que cero (Enteros).");
                }
            } while (pacientes <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: pacientes y sus grupos de 10 registros.
            for (int i = 1; i <= pacientes; i++) {
                int totalPaciente = 0;
                for (int j = 1; j <= 10; j++) {
                    int prioridad;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Paciente " + i + ", registro " + j + " (1-100): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            prioridad = -1;
                        } else {
                            prioridad = sc.nextInt();
                        }
                        if (prioridad >= 1 && prioridad <= 100) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 1 y 100.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (prioridad < 25) {
                        if (prioridad < 10) {
                            clasificacion = "Prioridad minima";
                        } else {
                            clasificacion = "Prioridad baja";
                        }
                    } else {
                        // Condicion multiple.
                        if (prioridad >= 25 && prioridad <= 49) {
                            clasificacion = "Prioridad media";
                        } else if (prioridad >= 50 && prioridad <= 74) {
                            clasificacion = "Prioridad alta";
                        } else if (prioridad >= 75 && prioridad <= 100) {
                            clasificacion = "Prioridad critica";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += prioridad;
                    totalPaciente += prioridad;
                    if (prioridad > mayorValor) {
                        mayorValor = prioridad;
                    }
                    if (prioridad < menorValor) {
                        menorValor = prioridad;
                    }
                }
                System.out.println("Total procesado del paciente " + i + ": " + totalPaciente);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 25) {
                clasificacionFinal = "Atencion de rutina";
            } else if (promedio < 50) {
                clasificacionFinal = "Atencion normal";
            } else if (promedio < 75) {
                clasificacionFinal = "Atencion preferente";
            } else {
                clasificacionFinal = "Atencion urgente";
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
