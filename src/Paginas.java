public class Paginas {
    public static void main(String[] args) {
        // La pila guarda las paginas visitadas.
        PilaPaginas paginas = new PilaPaginas();

        // Registra las paginas en el orden en que se visitan.
        paginas.push("Inicio");
        paginas.push("Google");
        paginas.push("YouTube");

        // El primer atras saca YouTube y muestra la pagina anterior.
        System.out.println("Salio: " + paginas.pop());
        System.out.println("Quedo: " + paginas.peek());

        // El segundo atras saca Google y muestra Inicio.
        System.out.println("Salio: " + paginas.pop());
        System.out.println("Quedo: " + paginas.peek());
    }
}
