public class InvertirNumeros {
    public static void main(String[] args) {
        // Crea una pila para guardar los numeros.
        Pila numeros = new Pila();

        // Agrega los numeros del 1 al 4, en ese orden.
        for (int i = 1; i <= 4; i++) {
            numeros.push(i);
        }

        // Saca e imprime cada numero; la pila los devuelve al reves.
        for (int i = 1; i <= 4; i++) {
            System.out.println(numeros.pop());
        }
    }
}
