import java.util.Scanner;
 
public class e368 {
 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char repetir;
        do {
            int medidores;
            do {
                System.out.print("Ingrese la cantidad de medidores: ");
                if (!sc.hasNextInt()) {
                    sc.next();
                    medidores = -1;
                } else {
                    medidores = sc.nextInt();
                }
                if (medidores <= 0) {
                    System.out.println("La cantidad de medidores debe ser mayor que cero (Enteros).");
                }
            } while (medidores <= 0);
            int totalProcesado = 0;
            int registrosValidos = 0;
            int registrosRechazados = 0;
            int mayorValor = Integer.MIN_VALUE;
            int menorValor = Integer.MAX_VALUE;
            // Ciclos anidados: medidores y sus grupos de 10 registros.
            for (int i = 1; i <= medidores; i++) {
                int totalMedidor = 0;
                for (int j = 1; j <= 10; j++) {
                    int consumo;
                    // Mientras valida y solicita nuevamente un registro invalido.
                    while (true) {
                        System.out.print("Medidor " + i + ", registro " + j + " (1-1000): ");
                        if (!sc.hasNextInt()) {
                            sc.next();
                            consumo = -1;
                        } else {
                            consumo = sc.nextInt();
                        }
                        if (consumo >= 1 && consumo <= 1000) {
                            break;
                        }
                        registrosRechazados++;
                        System.out.println("Registro invalido. Debe estar entre 1 y 1000.");
                    }
                    String clasificacion;
                    // Condicion doble con decision anidada.
                    if (consumo < 250) {
                        if (consumo < 50) {
                            clasificacion = "Consumo minimo";
                        } else {
                            clasificacion = "Consumo bajo";
                        }
                    } else {
                        // Condicion multiple.
                        if (consumo >= 250 && consumo <= 499) {
                            clasificacion = "Consumo moderado";
                        } else if (consumo >= 500 && consumo <= 749) {
                            clasificacion = "Consumo alto";
                        } else if (consumo >= 750 && consumo <= 1000) {
                            clasificacion = "Consumo excesivo";
                        } else {
                            clasificacion = "Sin clasificacion";
                        }
                    }
                    System.out.println("Clasificacion: " + clasificacion);
                    registrosValidos++;
                    totalProcesado += consumo;
                    totalMedidor += consumo;
                    if (consumo > mayorValor) {
                        mayorValor = consumo;
                    }
                    if (consumo < menorValor) {
                        menorValor = consumo;
                    }
                }
                System.out.println("Total procesado del medidor " + i + ": " + totalMedidor);
            }
            float promedio = registrosValidos == 0 ? 0.0f : (float) totalProcesado / registrosValidos;
            String clasificacionFinal;
            if (promedio < 250) {
                clasificacionFinal = "Demanda energetica baja";
            } else if (promedio < 500) {
                clasificacionFinal = "Demanda energetica moderada";
            } else if (promedio < 750) {
                clasificacionFinal = "Demanda energetica alta";
            } else {
                clasificacionFinal = "Demanda energetica critica";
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
