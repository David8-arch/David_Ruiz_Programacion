import java.util.Scanner;

public class clave {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        String claveCorrecta = "1234";
        String claveIngresada;
        int estado = 0; 
        
        for (int intento = 1; intento <= 3; intento++) {
            System.out.println("Intento " + intento + " de 3. Ingrese su contraseña:");
            claveIngresada = leer.nextLine();
            
            if (claveIngresada.equals(claveCorrecta)) {
                estado = 1;
                break; 
            } else {
                System.out.println("Contraseña incorrecta.");
            }
        }
        
        switch (estado) {
            case 1:
                System.out.println("¡Bienvenido al sistema!");
                break;
            default:
                System.out.println("Cuenta bloqueada. Superaste los 3 intentos.");
                break;
        }
        
        leer.close();
    }
}