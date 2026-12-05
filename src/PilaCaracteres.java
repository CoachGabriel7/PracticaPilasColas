public class PilaCaracteres {
    // Aqui se guardan hasta cinco caracteres.
    char[] datos = new char[5];
    // Indica donde esta el ultimo caracter agregado.
    int tope;

    // Prepara una pila nueva y la deja vacia.
    public PilaCaracteres() {
        // -1 indica que todavia no hay caracteres.
        tope = -1;
    }

    // Agrega un caracter encima de los anteriores.
    public void push(char dato) {
        // Si ya hay cinco caracteres, muestra un aviso y no agrega otro.
        if (tope == 4) {
            System.out.println("ya esta lleno");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    // Devuelve el caracter de arriba sin quitarlo.
    public char peek() {
        return datos[tope];
    }

    // Quita el caracter de arriba y lo devuelve.
    public char pop() {
        char valor = datos[tope];
        tope -= 1;
        return valor;
    }

    // Indica si no hay caracteres en la pila.
    public boolean isEmpty() {
        return tope == -1;
    }

    // Indica si ya se guardaron cinco caracteres.
    public boolean isFull() {
        return tope == 4;
    }
}
