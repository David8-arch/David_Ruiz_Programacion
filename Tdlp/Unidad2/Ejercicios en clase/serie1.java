import java.util.Scanner;

public class serie1 {
    //factorial
    //datos de entrada numero ejemplo 5!
    //datos de salida factorial
     /**
     * Metodo que permite calcular factorial
     * @param numero Numero que se desea sacar del fatorial
     * @return El factorial en Integer
     */

    public Integer calcularfactorial (Integer numero){ 
        Integer factorial = 1;
        for(int j = 1; j<= numero; j++){
            factorial = factorial * j;
        }
        return factorial;
    }
   
    //fibonacci
    //Datos de entrada --- el elemento a generar en la serie
    //Dato de salida --- Numero fibonacci perteneciente al elemento
    /**
     * Metodo para calcular el fibonacci
     * @param elemento Elemento de la serie a calcular
     * @return
     */
    public Integer calcularFibonacci(Integer elemento){
        Integer fibonacci = 1;
        Integer a = 0;
        Integer b = 1;
        for (int k = 0; k < elemento; k++){
            fibonacci = a + b;
            a = b;
            b = fibonacci;
        }
        return fibonacci;
    }
    public static void main(String[] args) {
    
        serie1 serieO = new serie1();
        Integer n = 10;

        Integer impar = 1;
        Integer factorial = 1;
        Integer fibonacci = 1;

        String serie = " ";
        String seie_i = " ";
        int signo = 1;
        char signo1 = '+';

        for (int i = 0; i < n; i++)
            //para factorial
        factorial = serieO.calcularfactorial(impar);
        //para fibonacci
        fibonacci = serieO.calcularFibonacci(i);

        serie = serie + signo1 + impar + "!" + "/" + fibonacci + " ";
        serie_i = serie serie_i + signo1 + factorial + " ";
        impar = impar + 2;
        signo = signo * -1;
        signo = (signo < 0) ? '-' : '+';
    }

    System.out.println(serie.substring(1));
    System.out.println(serie_1.substring(1));

}