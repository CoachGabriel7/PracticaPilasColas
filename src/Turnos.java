public class Turnos {
    public static void main(String[] args) {
        // Crea una cola para las personas que esperan su turno.
        Cola turnos = new Cola();

        // Forma los primeros tres turnos en orden.
        turnos.enqueue(101);
        turnos.enqueue(102);
        turnos.enqueue(103);

        // Atiende al primer turno y lo muestra.
        System.out.println("Se atendio: " + turnos.dequeue());
        // Agrega a la persona que acaba de llegar.
        turnos.enqueue(104);

        // Muestra quien sigue y el numero del ultimo turno agregado.
        System.out.println("Sigue: " + turnos.peek());
        System.out.println("Ultimo formado: 104");
    }
}
