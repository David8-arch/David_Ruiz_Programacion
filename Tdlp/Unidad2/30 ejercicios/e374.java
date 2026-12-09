import java.util.Scanner;
 
public class e374 {
 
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
                    int nivel;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Participante " + i + ", registro " + j + " (0-100): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            nivel = -1;
                        } else {
                            nivel = sc.nextInt();
                        }
                        if (nivel >= 0 && nivel <= 100) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 0 y 100.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (nivel < 25) {
                        if (nivel < 10) {
                            clasificacion = "Nivel inicial";
                        } else {
                            clasificacion = "Nivel basico";
                        }
                    } else {
                        // Condicion multiple.
                        if (nivel >= 25 && nivel <= 49) {
                            clasificacion = "Nivel intermedio";
                        } else if (nivel >= 50 && nivel <= 74) {
                            clasificacion = "Nivel avanzado";
                        } else if (nivel >= 75 && nivel <= 100) {
                            clasificacion = "Nivel experto";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += nivel;
                    totalParticipante += nivel;
                    if (nivel > mayorValor) {
                        mayorValor = nivel;
                    }
                    if (nivel < menorValor) {
                        menorValor = nivel;
                    }
                }
                System.out.println("Total procesado del participante " + i + ": " + totalParticipante);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 25) {
                clasificacionFinal = "Progreso bajo";
            } else if (promedio < 50) {
                clasificacionFinal = "Progreso medio";
            } else if (promedio < 75) {
                clasificacionFinal = "Progreso alto";
            } else {
                clasificacionFinal = "Progreso excelente";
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
