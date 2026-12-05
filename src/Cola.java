public class Cola {
    // Aqui se guardan hasta cinco datos, en el orden en que van llegando.
    int[] datos = new int[5];
    // Posicion del primer dato que falta atender.
    int inicio;
    // Posicion del ultimo dato que se agrego.
    int fin;

    // Prepara una cola nueva y la deja vacia.
    public Cola() {
        inicio = 0;
        // -1 indica que aun no se ha agregado ningun dato.
        fin = -1;
    }

    // Agrega un dato al final de la cola.
    public void enqueue(int dato) {
        // La cola tiene espacio para cinco datos.
        if (fin == 4) {
            System.out.println("no se puede meter mas a la cola");
            return;
        }
        fin += 1;
        datos[fin] = dato;
    }

    // Muestra el primer dato de la cola sin quitarlo.
    public int peek() {
        return datos[inicio];
    }

    // Tambien devuelve el primer dato sin quitarlo.
    public int getFirst() {
        return datos[inicio];
    }

    // Devuelve el primer dato y avanza la posicion para atender al siguiente.
    public int dequeue() {
        int valor = datos[inicio];
        inicio += 1;
        return valor;
    }

    // La cola esta vacia cuando ya no quedan datos por atender.
    public boolean isEmpty() {
        return fin < inicio;
    }

    // La cola esta llena cuando se uso la ultima posicion disponible.
    public boolean isFull() {
        return fin == 4;
    }
}
