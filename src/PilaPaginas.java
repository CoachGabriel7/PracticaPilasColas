public class PilaPaginas {
    // Aqui se guardan hasta cinco nombres de paginas.
    String[] datos = new String[5];
    // Indica donde esta la ultima pagina que se guardo.
    int tope;

    // Prepara una pila nueva y la deja vacia.
    public PilaPaginas() {
        // -1 indica que todavia no hay paginas.
        tope = -1;
    }

    // Agrega una pagina encima de las anteriores.
    public void push(String dato) {
        // Si ya hay cinco paginas, muestra un aviso y no agrega otra.
        if (tope == 4) {
            System.out.println("ya esta lleno");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    // Devuelve la pagina de arriba sin quitarla.
    public String peek() {
        return datos[tope];
    }

    // Quita la pagina de arriba y la devuelve.
    public String pop() {
        String valor = datos[tope];
        tope -= 1;
        return valor;
    }

    // Indica si no hay paginas guardadas.
    public boolean isEmpty() {
        return tope == -1;
    }

    // Indica si ya se guardaron cinco paginas.
    public boolean isFull() {
        return tope == 4;
    }
}
