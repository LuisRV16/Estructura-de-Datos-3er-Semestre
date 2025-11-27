package Apps_Pila;
//@author Luis Ricardo Reyes Villar
import java.util.Scanner;
public class Main_Apps_Pila {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        int opc, resp, tamaño;
        String texto, textM;
        char car;
        System.out.print("Escribe la palabra (sin espacios): ");
        texto = Leer.nextLine();
        textM = texto.replaceAll(" ", "");
        tamaño = textM.length();
        Pila_2 A = new Pila_2(tamaño);
        System.out.println("Especifique la Aplicacion que desea manejar sobre '"+texto+"'\n1. Palíndromos\n2. Validar Paréntesis\n"
                + "3. Conversión de notación infija a posfija");
        opc = Leer.nextInt();
        System.out.println("");
        switch (opc) {
            case 1:
                for (int i = 0; i < textM.length(); i++) {
                    car = (textM.toLowerCase()).charAt(i);
                    A.apilar(car);
                }
                A.invertir();
                if (A.validarPalindromo()) {
                    System.out.println("Sí es palíndromp.");
                } else {
                    System.out.println("No es palíndromo.");
                }
                break;
            case 2:
                if (A.validarParentesis(textM)) {
                    System.out.println(textM + " está balanceado.");
                } else {
                    System.out.println(textM + " no está balanceado.");
                }
                break;   
            case 3:
                System.out.println("Notación Infija: " + textM);
                System.out.print("Notación Postfija: ");
                System.out.println(A.infijaPostfija(textM));
                break;
            default:
                System.out.println("No existe la opción seleccionada.");
        }
        System.out.println("");
    }
}
