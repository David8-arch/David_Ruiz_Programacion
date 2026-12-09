import java.util.Scanner;
 
public class e371 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int huespedes;
            do {
                System.out.print("Ingrese la cantidad de huespedes: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    huespedes = -1;
                } else {
                    huespedes = sc.nextInt();
                }
                if (huespedes <= 0) {
                    System.out.println("La cantidad de huespedes debe ser mayor que cero (Enteros).");
                }
            } while (huespedes <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: huespedes y sus grupos de 10 registros.
            for (int i = 1; i <= huespedes; i++) {
                int totalHuesped = 0;
                for (int j = 1; j <= 10; j++) {
                    int noches;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Huesped " + i + ", registro " + j + " (1-30): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            noches = -1;
                        } else {
                            noches = sc.nextInt();
                        }
                        if (noches >= 1 && noches <= 30) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 1 y 30.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (noches < 8) {
                        if (noches < 3) {
                            clasificacion = "Estancia muy corta";
                        } else {
                            clasificacion = "Estancia corta";
                        }
                    } else {
                        // Condicion multiple.
                        if (noches >= 8 && noches <= 15) {
                            clasificacion = "Estancia media";
                        } else if (noches >= 16 && noches <= 23) {
                            clasificacion = "Estancia larga";
                        } else if (noches >= 24 && noches <= 30) {
                            clasificacion = "Estancia muy larga";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += noches;
                    totalHuesped += noches;
                    if (noches > mayorValor) {
                        mayorValor = noches;
                    }
                    if (noches < menorValor) {
                        menorValor = noches;
                    }
                }
                System.out.println("Total procesado del huesped " + i + ": " + totalHuesped);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 8) {
                clasificacionFinal = "Ocupacion baja";
            } else if (promedio < 16) {
                clasificacionFinal = "Ocupacion media";
            } else if (promedio < 24) {
                clasificacionFinal = "Ocupacion alta";
            } else {
                clasificacionFinal = "Ocupacion excelente";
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
