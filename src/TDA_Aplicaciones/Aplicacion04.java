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
public class Aplicacion04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CPila Sueldos=new CPila();
        for(int i=1;i<=10;i++)
            Sueldos.insertar((int)(Math.random()*5000+4000));
        System.out.println(Sueldos);
        Sueldos.bono(10000);
        System.out.println(Sueldos);
    }
    
}
