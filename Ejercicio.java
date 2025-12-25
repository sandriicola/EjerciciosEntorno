/*Crea un programa que permita introducir notas por teclado (hasta que se introduzca una nota
negativa). Con esas notas, el programa deberá calcular y mostrar: Promedio, Nota máxima y
Nota mínima. */

import java.util.Scanner;

public class Ejercicio{
    public static void main(String[] args) {
        //pedimos el num de notas para saber el tamaño de array
        Scanner t = new Scanner(System.in);
        double nota =0;
        int num, posicion=0;
        
        System.out.println("Cuantas notas vas a meter?");
        num = t.nextInt();
        double[] notas = new double[num];

        System.out.println("DAme las notas, -1 para acabar");

        while(nota >= 0 && posicion < num){
            nota= t.nextDouble();
            notas[posicion] =nota;
            posicion++;
        }
        System.out.println("Promedio: " + promedio(notas));
        System.out.println("Nota minima: "+notaMinima(notas));
        System.out.println("Nota maxima: "+notaMaxima(notas));
    }
    public static double promedio(double [] n) {
        int contador =1,suma=0, calculo;
        for(int i=1; i <n.length -1 ; i++){
            contador++;
            suma += n[i];
        }
        calculo =suma / contador;
        return calculo;
        
    }
    public static double notaMaxima(double [] n) {
        double max=n[0];
        for(int i = 0; i < n.length; i++){
            if (n[i] > max) {
                max = n[i];  
            } 
        }
        return max;
        
    }
    public static double notaMinima(double[] n) {
        double min=n[0];
        for(int i = 0; i < n.length;i++){
            if (n[i] < min) {
                min = n[i];  
            } 
        }
        return min;
        
    }
}