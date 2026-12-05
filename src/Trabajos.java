public class Trabajos {
    public static void main(String[] args) {
        // Crea una cola para los trabajos que esperan imprimirse.
        Cola trabajos = new Cola();

        // Agrega los trabajos en el orden en que llegan.
        trabajos.enqueue(11);
        trabajos.enqueue(12);
        trabajos.enqueue(13);

        // Imprime los dos primeros trabajos y muestra cual sigue.
        System.out.println(trabajos.dequeue());
        System.out.println(trabajos.dequeue());
        System.out.println(trabajos.peek());
    }
}
