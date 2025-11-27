/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TDA_Aplicaciones;

import TDA.CPila;

/**
 *
 * @author manue
 */
public class AplicacionPila02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CPila A=new CPila();
        CPila B=new CPila();
        for(int i=1;i<=20;i++)
            A.insertar((int)(Math.random()*100+1));
        System.out.println("Mostrando elementos de la Pila A");
        System.out.println(A);
        while(!A.vacia())
            B.insertar(A.eliminar());
        System.out.println("Mostrando elementos de la Pila A");
        System.out.println(A);
        System.out.println("\nMostrando elementos de la Pilka B");
        System.out.println(B);
        
    }
    
}
