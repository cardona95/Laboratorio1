import java.util.Stack;

public class HolaMundo{
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Pila: " + pila);
        System.out.println("Elemento en el tope: " + pila.peek());
        System.out.println("Elemento desapilado: " + pila.pop());
        System.out.println("Pila después de desapilar: " + pila);
    }
}