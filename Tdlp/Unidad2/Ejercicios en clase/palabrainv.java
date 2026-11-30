import java.util.Scanner;

public class palabrainv {
    public static void main(String[] args) {
        java.util.Scanner sc = new Scanner(System.in);
        String palabra = "Ana";
        String res = "";
        System.out.println("Ingrese la palabra");
        //palabra = sc.next();
        System.out.println(palabra.toUpperCase());
        palabra = sc.next();
        for(int i = palabra.length()-1; i >= 0; i--){
            res = res + palabra.charAt(i);
        }
        System.out.println("La palabra invertida es:"+res);
        sc.close();
    }
}