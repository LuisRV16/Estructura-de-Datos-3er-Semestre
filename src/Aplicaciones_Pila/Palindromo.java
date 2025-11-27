package Aplicaciones_Pila;
//@author Luis Ricardo Reyes Villar
public class Palindromo extends Pila{
    public Palindromo(){}
    public Palindromo(int n){
        max=n;
        elem=new String[max];
        tope=-1;
    }
    
    @Override
    public void apilar(String x){
        if (pilaLlena()==true) {
            System.out.println("Desbordamiento");
        }else{
            tope++;
            elem[tope]=x;
        }
    }
    
    @Override
    public void invertir_Pila(){
        String[] B = new String[max];
        for (int i = 0; i <= tope; i++) {
            B[i]=elem[tope-i];
            
            System.out.println(elem[i]+"   "+B[i]);
        }
    }
    public boolean palindromo(){
        boolean status=false;
        String dato="";
        String[] A = new String[max];
        for (int i = 0; i <= tope; i++) {
            dato=elem[i].toLowerCase();
            A[i]=dato;
        }
        for (int i = 0; i <= tope; i++) {
            if (A[i].equals(A[tope-i])) {
                status=true;
            }else{
                status=false;
            }
        }
        return status;
    }
}
