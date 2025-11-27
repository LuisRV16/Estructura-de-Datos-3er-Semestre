
import TDA.CPila;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author manue
 */
public class AplicacionPila01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CPila A=new CPila();
        int n;
        for(int i=1;i<=10;i++)
        {
            n=(int)(Math.random()*50+1);
            A.insertar(n);
            System.out.println(A);
        }
        System.out.println(A);
        int elemento;
        while(!A.vacia())
        {
            elemento=A.eliminar();
            System.out.println("Elemento eliminado: "+elemento);
            System.out.println(A);
        }
    }
    
}
