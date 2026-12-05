import java.util.Scanner;

public class BuscarElemento {
    public static void main(String[] args) {
        // Crea una lista con los datos que se pueden buscar.
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarAlFinal(30);
        lista.insertarAlFinal(20);
        lista.insertarAlFinal(10);
        lista.insertarAlFinal(40);

        // Pide el dato que se desea buscar.
        Scanner numBuscar = new Scanner(System.in);
        System.out.println("Ingrese el numero que desea buscar:");
        int numero = numBuscar.nextInt();

        // Muestra true si el dato esta en la lista y false si no esta.
        System.out.println(lista.buscar(numero));
    }
}
