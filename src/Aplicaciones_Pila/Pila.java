package Aplicaciones_Pila;
//@author Luis Ricardo Reyes Villar
public abstract class Pila {
    protected int max, tope;
    protected String[] elem;
    public Pila(){}
    public Pila(int n){
        max=n;
        elem=new String[max];
        tope=-1;
    }
    
    public boolean buscar(String x){
        boolean status = false;
        if (pilaVacia()==true) {
            System.out.println("Error Pila Vacia");
        }else{
            for (int i = 0; i <= tope; i++) {
                if (this.elem[i].equals(x)) {
                    status = true;
                }
            }
        }
        return status;
    }
    
    public boolean pilaVacia(){
        if (tope==-1) {
            return true;
        }else{
            return false;
        }
    }
    
    public boolean pilaLlena(){
        boolean check;
        if (tope==max-1) {
            check=true;
        }else{
            check=false;
        }
        return check;
    }
    
    public void desapilar(){
        String dato = null;
        if (pilaVacia()==true) {
            System.out.println("NO HAY NADA QUE DESAPILAR");
        }else{
            dato = elem[tope];
            tope = tope-1;
            System.out.println("Dato '"+dato+"' desapilado");
        }
    }
    
    public void imprimir(){
        if (tope==-1) {
            System.out.println("ERROR NO HAY DATOS");
        }else{
            for (int i = 0; i <= tope; i++) {
                System.out.println(elem[i]);
            }
        }
    }
    
    public void vaciar(){
        String dato=null;
        for (int i = tope; i >= 0; i--) {
            dato=elem[i];
            tope=tope-1;
        }
    }
    
    public int top(){
        return tope;
    }
    
    public void invertir_Pila(){
        String[] B = new String[max];
        for (int i = 0; i <= tope; i++) {
            B[i]=elem[tope-i];
            System.out.println(B[i]);
        }
    }
    
    public void apilar(String x){
        if (pilaLlena()==true) {
            System.out.println("Desbordamiento");
        }else{
            tope++;
            elem[tope]=x;
            System.out.println("Dato Apilado");
        }
    }
    
    public void info(){
        String dato = null;
        if (pilaVacia()==true) {
            System.out.println("ERROR NO HAY DATOS");
        }else{
            dato = elem[tope];
            System.out.println(dato);
        }
    }
    
    public int total(){
        return tope+1;
    }
}
