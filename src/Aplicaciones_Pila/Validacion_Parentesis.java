package Aplicaciones_Pila;
//@author Luis Ricardo Reyes Villar
public class Validacion_Parentesis extends Pila {
    public Validacion_Parentesis(){}
    public Validacion_Parentesis(int n){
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
    public void validar_Parentesis(){
        
    }
}
