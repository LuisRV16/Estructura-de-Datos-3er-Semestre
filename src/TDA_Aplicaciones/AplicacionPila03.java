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
public class AplicacionPila03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CPila A=new CPila();
        CPila B=new CPila();
        CPila C=new CPila();
        // C=A+B
        for(int i=1;i<=5;i++)
        {
            A.insertar((int)(Math.random()*200+1));
            B.insertar((int)(Math.random()*200+1));
        }
        System.out.println("Lista A: "+A);
        System.out.println("Lista B: "+B);
        C.union(A,B);
        System.out.println("Lista A: "+A);
        System.out.println("Lista B: "+B);
        System.out.println("Lista C: "+C);
    }
}
