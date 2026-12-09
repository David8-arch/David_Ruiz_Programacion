import java.util.Scanner;
 
public class e817 {
 
    // Constantes del enunciado.
    static final int REGISTROS = 10;
    static final int MINIMO = 0;
    static final int MAXIMO = 30;
    static final int META = 24;
 
    // Variables globales: guardan los resultados para poder consultarlos nuevamente.
    static int grupos = 0;
    static int[] totalGrupo;
    static int[] mayorGrupo;
    static int[] menorGrupo;
    static float[] promedioGrupo;
    static int[] rechazadosGrupo;
    static int[] especialesGrupo;
    static int[] contadorCategoria = new int[5];
    static String[] nombreCategoria = {"Prestamo muy bajo", "Prestamo bajo", "Prestamo medio", "Prestamo alto", "Prestamo muy alto"};
    static int totalGeneral;
    static int registrosValidos;
    static int registrosRechazados;
    static int registrosEspeciales;
    static int valoresLimite;
    static int mayorGeneral;
    static int menorGeneral;
    static int grupoMayor;
    static int grupoMenor;
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean hayResultados = false;
        int opcion;
        // Hacer-Mientras: el menu se muestra al menos una vez.
        do {
            System.out.println("\n===== MENU - PRESTAMOS BIBLIOGRAFICOS =====");
            System.out.println("1. Realizar nueva ejecucion");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Finalizar");
            System.out.print("Seleccione una opcion: ");
            opcion = leerEntero(sc);
            // Condicional multiple.
            switch (opcion) {
                case 1:
                    procesarGrupos(sc);
                    hayResultados = true;
                    informeGeneral();
                    break;
                case 2:
                    // Condicional doble.
                    if (hayResultados) {
                        informeGeneral();
                    } else {
                        System.out.println("No existen resultados. Realice primero una ejecucion.");
                    }
                    break;
                case 3:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion invalida. Ingrese 1, 2 o 3.");
            }
        } while (opcion != 3);
        sc.close();
    }
 
    // Lee un entero; si el dato no es entero devuelve -1 (dato invalido).
    static int leerEntero(Scanner sc) {
        if (!sc.hasNextInt()) {
            sc.next();
            return -1;
        }
        return sc.nextInt();
    }
 
    // Validacion del rango permitido.
    static boolean esValido(int valor) {
        return valor >= MINIMO && valor <= MAXIMO;
    }
 
    // Clasificacion por condiciones anidadas y multiples (devuelve la posicion de la categoria).
    static int clasificar(int valor) {
        int categoria;
        if (valor < 8) {
            if (valor < 3) {
                categoria = 0;
            } else {
                categoria = 1;
            }
        } else if (valor < 16) {
            categoria = 2;
        } else if (valor < 24) {
            categoria = 3;
        } else {
            categoria = 4;
        }
        return categoria;
    }
 
    // Condiciones anidadas segun el valor, el grupo y el promedio del grupo anterior.
    static String evaluarCondicion(int valor, int indiceGrupo, float promedioAnterior) {
        String observacion;
        if (valor == MINIMO || valor == MAXIMO) {
            observacion = "Valor limite";
        } else if (valor >= META) {
            if (indiceGrupo > 0 && valor > promedioAnterior) {
                observacion = "Lector frecuente, supera promedio del grupo anterior";
            } else {
                observacion = "Lector frecuente";
            }
        } else {
            if (indiceGrupo > 0 && valor < promedioAnterior) {
                observacion = "Normal, bajo promedio del grupo anterior";
            } else {
                observacion = "Normal";
            }
        }
        return observacion;
    }
 
    // Clasificacion final segun el promedio.
    static String clasificacionFinal(float promedio) {
        if (promedio < 8) {
            return "Uso bibliotecario bajo";
        } else if (promedio < 16) {
            return "Uso bibliotecario medio";
        } else if (promedio < 24) {
            return "Uso bibliotecario alto";
        } else {
            return "Uso bibliotecario excelente";
        }
    }
 
    // Evita divisiones entre cero.
    static float calcularPromedio(int total, int cantidad) {
        if (cantidad == 0) {
            return 0;
        }
        return (float) total / cantidad;
    }
 
    static float porcentaje(int parte, int total) {
        if (total == 0) {
            return 0;
        }
        return (float) parte * 100 / total;
    }
 
    // Reinicia los acumuladores antes de una nueva ejecucion.
    static void reiniciarAcumuladores() {
        totalGrupo = new int[grupos];
        mayorGrupo = new int[grupos];
        menorGrupo = new int[grupos];
        promedioGrupo = new float[grupos];
        rechazadosGrupo = new int[grupos];
        especialesGrupo = new int[grupos];
        contadorCategoria = new int[5];
        totalGeneral = 0;
        registrosValidos = 0;
        registrosRechazados = 0;
        registrosEspeciales = 0;
        valoresLimite = 0;
        mayorGeneral = Integer.MIN_VALUE;
        menorGeneral = Integer.MAX_VALUE;
        grupoMayor = 0;
        grupoMenor = 0;
    }
 
    static void procesarGrupos(Scanner sc) {
        // Mientras: valida la cantidad de grupos.
        while (true) {
            System.out.print("Ingrese la cantidad de grupos de lectores: ");
            grupos = leerEntero(sc);
            if (grupos > 0) {
                break;
            }
            System.out.println("La cantidad de grupos debe ser un entero mayor que cero.");
        }
        reiniciarAcumuladores();
        // Ciclos Para anidados: grupos (exterior) y registros (interior).
        for (int i = 0; i < grupos; i++) {
            int totalG = 0;
            int mayorG = Integer.MIN_VALUE;
            int menorG = Integer.MAX_VALUE;
            int rechazadosG = 0;
            int especialesG = 0;
            float promedioAnterior = 0;
            if (i > 0) {
                promedioAnterior = promedioGrupo[i - 1];
            }
            System.out.println("\n--- Grupo " + (i + 1) + " ---");
            for (int j = 1; j <= REGISTROS; j++) {
                int librosPrestados;
                // Mientras: solicita el dato hasta que sea valido sin perder lo ya procesado.
                while (true) {
                    System.out.print("Grupo " + (i + 1) + ", registro " + j + " (0-30): ");
                    librosPrestados = leerEntero(sc);
                    if (esValido(librosPrestados)) {
                        break;
                    }
                    rechazadosG++;
                    System.out.println("Registro rechazado. Debe estar entre 0 y 30.");
                }
                int categoria = clasificar(librosPrestados);
                contadorCategoria[categoria]++;
                String observacion = evaluarCondicion(librosPrestados, i, promedioAnterior);
                // Condiciones simples: registros especiales y valores limite.
                if (librosPrestados >= META) {
                    especialesG++;
                }
                if (librosPrestados == MINIMO || librosPrestados == MAXIMO) {
                    valoresLimite++;
                }
                System.out.println("  Clasificacion: " + nombreCategoria[categoria] + " | " + observacion);
                totalG += librosPrestados;
                if (librosPrestados > mayorG) {
                    mayorG = librosPrestados;
                }
                if (librosPrestados < menorG) {
                    menorG = librosPrestados;
                }
            }
            // Se guardan los resultados parciales del grupo.
            totalGrupo[i] = totalG;
            mayorGrupo[i] = mayorG;
            menorGrupo[i] = menorG;
            promedioGrupo[i] = calcularPromedio(totalG, REGISTROS);
            rechazadosGrupo[i] = rechazadosG;
            especialesGrupo[i] = especialesG;
            // Acumuladores generales independientes.
            totalGeneral += totalG;
            registrosValidos += REGISTROS;
            registrosRechazados += rechazadosG;
            registrosEspeciales += especialesG;
            if (mayorG > mayorGeneral) {
                mayorGeneral = mayorG;
                grupoMayor = i + 1;
            }
            if (menorG < menorGeneral) {
                menorGeneral = menorG;
                grupoMenor = i + 1;
            }
            informeParcial(i);
        }
    }
 
    static void informeParcial(int i) {
        System.out.println("\n>> INFORME PARCIAL DEL GRUPO " + (i + 1));
        System.out.println("Total del grupo: " + totalGrupo[i]);
        System.out.printf("Promedio del grupo: %.2f%n", promedioGrupo[i]);
        System.out.println("Mayor valor: " + mayorGrupo[i]);
        System.out.println("Menor valor: " + menorGrupo[i]);
        System.out.println("Registros validos: " + REGISTROS);
        System.out.println("Registros rechazados: " + rechazadosGrupo[i]);
        System.out.println("Lector frecuente (>= " + META + "): " + especialesGrupo[i]);
        System.out.println("Clasificacion del grupo: " + clasificacionFinal(promedioGrupo[i]));
        // Comparacion con el grupo anterior.
        if (i > 0) {
            float diferencia = promedioGrupo[i] - promedioGrupo[i - 1];
            if (diferencia > 0) {
                System.out.printf("Comparacion: supera al grupo anterior por %.2f%n", diferencia);
            } else if (diferencia < 0) {
                System.out.printf("Comparacion: esta por debajo del grupo anterior por %.2f%n", -diferencia);
            } else {
                System.out.println("Comparacion: igual al grupo anterior");
            }
        }
    }
 
    static void informeGeneral() {
        float promedioGeneral = calcularPromedio(totalGeneral, registrosValidos);
        int mejorGrupo = 0;
        int peorGrupo = 0;
        for (int i = 1; i < grupos; i++) {
            if (promedioGrupo[i] > promedioGrupo[mejorGrupo]) {
                mejorGrupo = i;
            }
            if (promedioGrupo[i] < promedioGrupo[peorGrupo]) {
                peorGrupo = i;
            }
        }
        System.out.println("\n========== INFORME GENERAL ==========");
        System.out.println("Grupos procesados: " + grupos);
        System.out.println("Total general: " + totalGeneral);
        System.out.println("Registros validos: " + registrosValidos);
        System.out.println("Registros rechazados: " + registrosRechazados);
        System.out.printf("Porcentaje de rechazados: %.2f%%%n", porcentaje(registrosRechazados, registrosValidos + registrosRechazados));
        System.out.printf("Promedio general: %.2f%n", promedioGeneral);
        System.out.println("Mayor valor: " + mayorGeneral + " (grupo " + grupoMayor + ")");
        System.out.println("Menor valor: " + menorGeneral + " (grupo " + grupoMenor + ")");
        System.out.println("Valores limite (" + MINIMO + " o " + MAXIMO + "): " + valoresLimite);
        System.out.printf("Lector frecuente: %d (%.2f%%)%n", registrosEspeciales, porcentaje(registrosEspeciales, registrosValidos));
        System.out.println("-- Clasificaciones --");
        for (int k = 0; k < 5; k++) {
            System.out.printf("%s: %d (%.2f%%)%n", nombreCategoria[k], contadorCategoria[k], porcentaje(contadorCategoria[k], registrosValidos));
        }
        System.out.println("-- Comparacion entre grupos --");
        for (int i = 0; i < grupos; i++) {
            System.out.printf("Grupo %d: total %d | promedio %.2f | rechazados %d%n", i + 1, totalGrupo[i], promedioGrupo[i], rechazadosGrupo[i]);
        }
        System.out.printf("Grupo con mayor promedio: %d (%.2f)%n", mejorGrupo + 1, promedioGrupo[mejorGrupo]);
        System.out.printf("Grupo con menor promedio: %d (%.2f)%n", peorGrupo + 1, promedioGrupo[peorGrupo]);
        System.out.printf("Diferencia entre ambos: %.2f%n", promedioGrupo[mejorGrupo] - promedioGrupo[peorGrupo]);
        System.out.println("Clasificacion final: " + clasificacionFinal(promedioGeneral));
    }
}
