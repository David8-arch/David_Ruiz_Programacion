import java.util.Scanner;

public class Prueba {

    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        char repetir;
        float consumoTotal = 0.0f;

        do {
            char Electrodomestico = ' ';
            char Foco = 'F';
            char Televisor = 'T';
            char Computadora = 'C';
            char Refrigeradora = 'R';
            char Microondas = 'M';
            char Lavadora = 'L';
            float horas = 0.0f;
            float consumo = 0.0f;
            int potencia = 0;
            System.out.print("Ingrese el electrodomestico que quiere calcular su consumo (F, T, C, R, M, L): ");
            Electrodomestico = sc.next().charAt(0);
            System.out.print("Ingrese la cantidad de horas que permanece en uso: ");
            horas = sc.nextFloat();
            
            if (Electrodomestico == 'F') {
                potencia = 15;
            } else if (Electrodomestico == 'T') {
                potencia = 100;
            } else if (Electrodomestico == 'C') {
                potencia = 300;
            } else if (Electrodomestico == 'R') {
                potencia = 500;
            } else if (Electrodomestico == 'M') {
                potencia = 1200;
            } else if (Electrodomestico == 'L') {
                potencia = 1500;
            } else {
                System.out.println("Electrodomestico no valido.");
            }
            consumo = (potencia * horas) / 1000;
            consumoTotal += consumo;
             System.out.print("Quiere agregar otro electrodomestico? (S/N): ");
            repetir = sc.next().charAt(0);
            
        } while (repetir == 'S');

        System.out.println("El consumo total es: " + consumoTotal + " kWh");

        sc.close();
    }
}