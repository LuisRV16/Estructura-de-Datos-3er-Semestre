package Apps_Pila;
//@author Luis Ricardo Reyes Villar
public class Pila_2 {
    private int tope;
    private int max;
    private char elem[];
    private char aux[];
    private boolean band;
    
    public Pila_2(int n) {
        this.max = n;
        this.elem = new char[max];
        this.aux = new char[max];
        this.tope = -1;
    }

    public int top() {
        return tope;
    }

    public boolean pilaLlena() {
        if (tope==max-1) {
            return true;
        }else{
            return false;
        }
    }

    public boolean pilaVacia() {
        if (tope==-1) {
            return true;
        }else{
            return false;
        }
    }

    public void apilar(char dato) {
        if (pilaLlena()==true) {
            System.out.println("La pila está llena.");
        }else{
            tope++;
            elem[tope] = dato;
        }
    }

    public void desapilar() {
        char dato;
        if (pilaVacia()==true) {
            System.out.println("La pila esta vacía.");
        }else{
            dato = elem[tope];
            tope--;
        }
    }

    public void imprimir() {
        if (pilaVacia()==true) {
            System.out.println("La pila no contiene datos.");
        }else{
            for (int i = 0; i <= tope; i++) {
                System.out.println((i + 1) + ". Elemento: " + elem[i]);
            }
        }
    }

    public void vaciar() {
        tope=-1;
        System.out.println("Se ha vaciado la pila.");
    }

    public void info() {
        if (tope>-1) {
            System.out.println("El último elemento apilado es: " + elem[tope]);
        }else{
            System.out.println("No existen elementos en la pila");
        }
    }

    public void invertir() {
        if (pilaVacia()==true) {
            System.out.println("La pila está vacía");
        }else{
            System.out.println("Pila Original");
            imprimir();
            int n=0;
            System.out.println("");

            System.out.println("Pila Invertida");
            for (int i = tope; i > -1; i--) {
                aux[n] = elem[i];
                System.out.println((n + 1) + ". Elemento: " + aux[n]);
                n++;
            }
        }
    }

    public int contar() {
        return tope+1;
    }

    public int buscar(int dato) {
        int pos=-1;

        for (int i = 0; i <= tope; i++) {
            if (dato == elem[i]) {
                pos = i;
                return pos;
            }
        }
        return pos;
    }

    public boolean validarPalindromo() {
        for (int i = 0; i <= tope; i++) {
            if (aux[i]!=elem[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean validarParentesis(String texto) {
        char dato;

        for (int i = 0; i < texto.length(); i++) {
            if ((texto.charAt(i) == '(') || (texto.charAt(i) == '{') || (texto.charAt(i) == '[')) {
                dato = texto.charAt(i);
                apilar(dato);
            } else if ((texto.charAt(i) == ')') && (elem[tope] == '(') || (texto.charAt(i) == '}') && (elem[tope] == '{') || (texto.charAt(i) == ']') && (elem[tope] == '[')) {
                desapilar();
            }
        }
        return pilaVacia();
    }

    public char[] infijaPostfija(String texto) {
        String jerarquia = "^*/+- ";
        int pos_inf = 0;
        int pos_jer = 0;
        
        for (int i = 0; i < elem.length; i++) {
            elem[i] = texto.charAt(i);
        }

        while (pos_jer != jerarquia.length() - 1) {
            if (pos_inf==texto.length()) {
                pos_inf = 0;
                pos_jer++;
            }
            if (texto.charAt(pos_inf) == jerarquia.charAt(pos_jer)) {
                char aux = ' ';
                aux = elem[pos_inf];
                elem[pos_inf] = elem[pos_inf+1];
                elem[pos_inf+1] = aux;
            }
            pos_inf++;
        }
        return elem;
    }  
}
