import java.util.Scanner;
 
public class e823 {
 
    // Constantes del enunciado.
    static final int REGISTROS = 10;
    static final float MINIMO = 1;
    static final float MAXIMO = 10000;
    static final float META = 7500;
    static final float IVA = 0.15f;
 
    // Variables globales: guardan los resultados para poder consultarlos nuevamente.
    static int grupos = 0;
    static float[] totalGrupo;
    static float[] mayorGrupo;
    static float[] menorGrupo;
    static float[] promedioGrupo;
    static int[] rechazadosGrupo;
    static int[] especialesGrupo;
    static int[] contadorCategoria = new int[5];
    static String[] nombreCategoria = {"Importe minimo", "Importe bajo", "Importe medio", "Importe alto", "Importe muy alto"};
    static float totalGeneral;
    static int registrosValidos;
    static int registrosRechazados;
    static int registrosEspeciales;
    static int valoresLimite;
    static float mayorGeneral;
    static float menorGeneral;
    static int grupoMayor;
    static int grupoMenor;
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean hayResultados = false;
        int opcion;
        // Hacer-Mientras: el menu se muestra al menos una vez.
        do {
            System.out.println("\n===== MENU - IMPORTES E IMPUESTOS =====");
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
 
    // Lee un decimal; si el dato no es numerico devuelve -1 (dato invalido).
    static float leerDecimal(Scanner sc) {
        if (!sc.hasNextFloat()) {
            sc.next();
            return -1;
        }
        return sc.nextFloat();
    }
 
    // Validacion del rango permitido.
    static boolean esValido(float valor) {
        return valor >= MINIMO && valor <= MAXIMO;
    }
 
    // Clasificacion por condiciones anidadas y multiples (devuelve la posicion de la categoria).
    static int clasificar(float valor) {
        int categoria;
        if (valor < 2500) {
            if (valor < 500) {
                categoria = 0;
            } else {
                categoria = 1;
            }
        } else if (valor < 5000) {
            categoria = 2;
        } else if (valor < 7500) {
            categoria = 3;
        } else {
            categoria = 4;
        }
        return categoria;
    }
 
    // Condiciones anidadas segun el valor, el grupo y el promedio del grupo anterior.
    static String evaluarCondicion(float valor, int indiceGrupo, float promedioAnterior) {
        String observacion;
        if (valor == MINIMO || valor == MAXIMO) {
            observacion = "Valor limite";
        } else if (valor >= META) {
            if (indiceGrupo > 0 && valor > promedioAnterior) {
                observacion = "Factura de alto valor, supera promedio del grupo anterior";
            } else {
                observacion = "Factura de alto valor";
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
        if (promedio < 2500) {
            return "Facturacion baja";
        } else if (promedio < 5000) {
            return "Facturacion media";
        } else if (promedio < 7500) {
            return "Facturacion alta";
        } else {
            return "Facturacion excelente";
        }
    }
 
    // Evita divisiones entre cero.
    static float calcularPromedio(float total, int cantidad) {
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
        totalGrupo = new float[grupos];
        mayorGrupo = new float[grupos];
        menorGrupo = new float[grupos];
        promedioGrupo = new float[grupos];
        rechazadosGrupo = new int[grupos];
        especialesGrupo = new int[grupos];
        contadorCategoria = new int[5];
        totalGeneral = 0;
        registrosValidos = 0;
        registrosRechazados = 0;
        registrosEspeciales = 0;
        valoresLimite = 0;
        mayorGeneral = -Float.MAX_VALUE;
        menorGeneral = Float.MAX_VALUE;
        grupoMayor = 0;
        grupoMenor = 0;
    }
 
    static void procesarGrupos(Scanner sc) {
        // Mientras: valida la cantidad de grupos.
        while (true) {
            System.out.print("Ingrese la cantidad de grupos de facturas: ");
            grupos = leerEntero(sc);
            if (grupos > 0) {
                break;
            }
            System.out.println("La cantidad de grupos debe ser un entero mayor que cero.");
        }
        reiniciarAcumuladores();
        // Ciclos Para anidados: grupos (exterior) y registros (interior).
        for (int i = 0; i < grupos; i++) {
            float totalG = 0;
            float mayorG = -Float.MAX_VALUE;
            float menorG = Float.MAX_VALUE;
            int rechazadosG = 0;
            int especialesG = 0;
            float promedioAnterior = 0;
            if (i > 0) {
                promedioAnterior = promedioGrupo[i - 1];
            }
            System.out.println("\n--- Grupo " + (i + 1) + " ---");
            for (int j = 1; j <= REGISTROS; j++) {
                float importe;
                // Mientras: solicita el dato hasta que sea valido sin perder lo ya procesado.
                while (true) {
                    System.out.print("Grupo " + (i + 1) + ", registro " + j + " (1-10000): ");
                    importe = leerDecimal(sc);
                    if (esValido(importe)) {
                        break;
                    }
                    rechazadosG++;
                    System.out.println("Registro rechazado. Debe estar entre 1 y 10000.");
                }
                int categoria = clasificar(importe);
                contadorCategoria[categoria]++;
                String observacion = evaluarCondicion(importe, i, promedioAnterior);
                // Condiciones simples: registros especiales y valores limite.
                if (importe >= META) {
                    especialesG++;
                }
                if (importe == MINIMO || importe == MAXIMO) {
                    valoresLimite++;
                }
                System.out.println("  Clasificacion: " + nombreCategoria[categoria] + " | " + observacion);
                totalG += importe;
                if (importe > mayorG) {
                    mayorG = importe;
                }
                if (importe < menorG) {
                    menorG = importe;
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
        System.out.printf("Total del grupo: %.2f%n", totalGrupo[i]);
        System.out.printf("IVA del grupo (15%%): %.2f%n", totalGrupo[i] * IVA);
        System.out.printf("Promedio del grupo: %.2f%n", promedioGrupo[i]);
        System.out.printf("Mayor valor: %.2f%n", mayorGrupo[i]);
        System.out.printf("Menor valor: %.2f%n", menorGrupo[i]);
        System.out.println("Registros validos: " + REGISTROS);
        System.out.println("Registros rechazados: " + rechazadosGrupo[i]);
        System.out.println("Factura de alto valor (>= " + META + "): " + especialesGrupo[i]);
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
        System.out.printf("Total general: %.2f%n", totalGeneral);
        System.out.printf("IVA total (15%%): %.2f%n", totalGeneral * IVA);
        System.out.printf("Total con IVA: %.2f%n", totalGeneral + totalGeneral * IVA);
        System.out.println("Registros validos: " + registrosValidos);
        System.out.println("Registros rechazados: " + registrosRechazados);
        System.out.printf("Porcentaje de rechazados: %.2f%%%n", porcentaje(registrosRechazados, registrosValidos + registrosRechazados));
        System.out.printf("Promedio general: %.2f%n", promedioGeneral);
        System.out.printf("Mayor valor: %.2f (grupo %d)%n", mayorGeneral, grupoMayor);
        System.out.printf("Menor valor: %.2f (grupo %d)%n", menorGeneral, grupoMenor);
        System.out.println("Valores limite (" + MINIMO + " o " + MAXIMO + "): " + valoresLimite);
        System.out.printf("Factura de alto valor: %d (%.2f%%)%n", registrosEspeciales, porcentaje(registrosEspeciales, registrosValidos));
        System.out.println("-- Clasificaciones --");
        for (int k = 0; k < 5; k++) {
            System.out.printf("%s: %d (%.2f%%)%n", nombreCategoria[k], contadorCategoria[k], porcentaje(contadorCategoria[k], registrosValidos));
        }
        System.out.println("-- Comparacion entre grupos --");
        for (int i = 0; i < grupos; i++) {
            System.out.printf("Grupo %d: total %.2f | promedio %.2f | rechazados %d%n", i + 1, totalGrupo[i], promedioGrupo[i], rechazadosGrupo[i]);
        }
        System.out.printf("Grupo con mayor promedio: %d (%.2f)%n", mejorGrupo + 1, promedioGrupo[mejorGrupo]);
        System.out.printf("Grupo con menor promedio: %d (%.2f)%n", peorGrupo + 1, promedioGrupo[peorGrupo]);
        System.out.printf("Diferencia entre ambos: %.2f%n", promedioGrupo[mejorGrupo] - promedioGrupo[peorGrupo]);
        System.out.println("Clasificacion final: " + clasificacionFinal(promedioGeneral));
    }
}
