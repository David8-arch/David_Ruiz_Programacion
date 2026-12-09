import java.util.Scanner;

public class numerop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();
        int suma = 0;
        
        for(int i = 1; i < numero; i++){
            System.out.println("Ingrese un numero:");
            numero = sc.nextInt();
            if (numero % i == 0){
                suma += i;
            }
        }
        if (suma == numero){
            System.out.println("El numero " + numero + " es perfecto");
        } else{
            System.out.println("El numero " + numero + " no es perfecto");
        }
        sc.close();
    }
}
