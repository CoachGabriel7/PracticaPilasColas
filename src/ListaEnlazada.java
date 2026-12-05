public class ListaEnlazada {
    public Node head;

    public ListaEnlazada() {
        head = null;
    }

    // Agrega un dato al final de la lista.
    public void insertarAlFinal(int dato) {
        Node nuevo = new Node(dato);

        if (head == null) {
            head = nuevo;
            return;
        }

        Node aux = head;
        while (aux.next != null) {
            aux = aux.next;
        }
        aux.next = nuevo;
    }

    // Muestra los datos de la lista desde el primero hasta el ultimo.
    public void mostrar() {
        Node aux = head;
        while (aux != null) {
            System.out.print(aux.data + " ");
            aux = aux.next;
        }
        System.out.println();
    }

    // Cuenta los nodos de la lista.
    public int contar() {
        int total = 0;
        Node aux = head;

        while (aux != null) {
            total++;
            aux = aux.next;
        }
        return total;
    }

    // Indica si el dato se encuentra en la lista.
    public boolean buscar(int dato) {
        Node aux = head;

        while (aux != null) {
            if (aux.data == dato) {
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    // Regresa el dato mas grande de la lista.
    public int mayor() {
        if (head == null) {
            throw new IllegalStateException("La lista esta vacia");
        }

        int mayor = head.data;
        Node aux = head.next;

        while (aux != null) {
            if (aux.data > mayor) {
                mayor = aux.data;
            }
            aux = aux.next;
        }
        return mayor;
    }
}
