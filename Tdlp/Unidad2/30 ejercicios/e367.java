import java.util.Scanner;
 
public class e367 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int lectores;
            do {
                System.out.print("Ingrese la cantidad de lectores: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    lectores = -1;
                } else {
                    lectores = sc.nextInt();
                }
                if (lectores <= 0) {
                    System.out.println("La cantidad de lectores debe ser mayor que cero (Enteros).");
                }
            } while (lectores <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: lectores y sus grupos de 10 registros.
            for (int i = 1; i <= lectores; i++) {
                int totalLector = 0;
                for (int j = 1; j <= 10; j++) {
                    int librosPrestados;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Lector " + i + ", registro " + j + " (0-30): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            librosPrestados = -1;
                        } else {
                            librosPrestados = sc.nextInt();
                        }
                        if (librosPrestados >= 0 && librosPrestados <= 30) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 0 y 30.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (librosPrestados < 8) {
                        if (librosPrestados < 3) {
                            clasificacion = "Prestamo muy bajo";
                        } else {
                            clasificacion = "Prestamo bajo";
                        }
                    } else {
                        // Condicion multiple.
                        if (librosPrestados >= 8 && librosPrestados <= 15) {
                            clasificacion = "Prestamo medio";
                        } else if (librosPrestados >= 16 && librosPrestados <= 23) {
                            clasificacion = "Prestamo alto";
                        } else if (librosPrestados >= 24 && librosPrestados <= 30) {
                            clasificacion = "Prestamo muy alto";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += librosPrestados;
                    totalLector += librosPrestados;
                    if (librosPrestados > mayorValor) {
                        mayorValor = librosPrestados;
                    }
                    if (librosPrestados < menorValor) {
                        menorValor = librosPrestados;
                    }
                }
                System.out.println("Total procesado del lector " + i + ": " + totalLector);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 8) {
                clasificacionFinal = "Uso bibliotecario bajo";
            } else if (promedio < 16) {
                clasificacionFinal = "Uso bibliotecario medio";
            } else if (promedio < 24) {
                clasificacionFinal = "Uso bibliotecario alto";
            } else {
                clasificacionFinal = "Uso bibliotecario excelente";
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
