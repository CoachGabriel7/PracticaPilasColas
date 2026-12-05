public class ContadorNodo {
    public static void main(String[] args) {
        // Cuenta los nodos de la primera lista.
        ListaEnlazada listaContar = new ListaEnlazada();
        listaContar.insertarAlFinal(7);
        listaContar.insertarAlFinal(14);
        listaContar.insertarAlFinal(21);
        listaContar.insertarAlFinal(28);
        listaContar.insertarAlFinal(35);
        listaContar.mostrar();
        System.out.println("Total: " + listaContar.contar());
    }
}
