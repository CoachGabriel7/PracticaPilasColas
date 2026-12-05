public class Pila {
    // Aqui se guardan hasta cinco numeros.
    int[] datos = new int[5];
    // Indica donde esta el ultimo numero agregado; -1 significa que no hay ninguno.
    int tope;

    // Prepara una pila nueva y la deja vacia.
    public Pila() {
        // Como todavia no hay numeros, el tope empieza en -1.
        tope = -1;
    }

    // Agrega un numero encima de los anteriores. Si ya hay cinco, muestra un aviso y no lo agrega.
    public void push(int dato) {
        if (tope == 4) {
            System.out.println("ya esta lleno");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    // Devuelve el numero que esta arriba, pero lo deja en la pila.
    public int peek() {
        return datos[tope];
    }

    // Quita el numero que esta arriba y lo devuelve.
    public int pop() {
        int valor = datos[tope];
        tope -= 1;
        return valor;
    }

    // Indica si la pila esta vacia: devuelve true cuando no hay numeros.
    public boolean isEmpty() {
        return tope == -1;
    }

    // Indica si la pila esta llena: devuelve true cuando ya se guardaron cinco numeros.
    public boolean isFull() {
        return tope == 4;
    }
}
