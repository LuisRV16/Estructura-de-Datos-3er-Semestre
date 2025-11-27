package Aplicaciones_Pila;
//@author Luis Ricardo Reyes Villar
import java.util.Scanner;
public class Main_Val_Parentesis {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        int n=0;
        String x="",y="";
        System.out.print("Introduzca el problema matematico: ");
        x=Leer.nextLine();
        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i)=='(') {
               n++;
            }
            if (x.charAt(i)=='[') {
                n++;
            }
            if (x.charAt(i)=='{') {
               n++;
            }
        }
        Validacion_Parentesis A = new Validacion_Parentesis(n);
        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i)=='(' || x.charAt(i)=='[' || x.charAt(i)=='{') {
                y = String.valueOf(x.charAt(i));
                A.apilar(y);
            }
        }
    }
    
}
