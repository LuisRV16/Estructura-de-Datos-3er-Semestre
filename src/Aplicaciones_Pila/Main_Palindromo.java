package Aplicaciones_Pila;
import java.util.*;
public class Main_Palindromo {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        int cont=0,n;
        String palabra="";
        String caracter="";
        System.out.println("Ingrese su texto:");
        palabra = Leer.nextLine();
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i)==' ') {
                cont++;
            }
        }
        Palindromo A = new Palindromo(palabra.length()-cont);
        for (int i = 0; i < palabra.length(); i++) {
            if ((palabra.charAt(i)>='a'&&palabra.charAt(i)<='z')||(palabra.charAt(i)>='A'&&palabra.charAt(i)<='Z')) {
                caracter=String.valueOf(palabra.charAt(i));
                A.apilar(caracter);
            }
        }
        A.invertir_Pila();
        System.out.println("''"+palabra+"'' es un palindromo? "+A.palindromo());
    }
    
}
