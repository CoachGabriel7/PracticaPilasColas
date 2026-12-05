public class DatoMayor {
    public static void main(String[] args) {
        // Crea una lista con varios datos.
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarAlFinal(25);
        lista.insertarAlFinal(60);
        lista.insertarAlFinal(15);
        lista.insertarAlFinal(40);

        // Muestra la lista y encuentra el dato mayor.
        System.out.println("Lista:");
        lista.mostrar();
        System.out.println("El dato mayor es: " + lista.mayor());
    }
}
