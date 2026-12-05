public class InvertirPalabra {
    public static void main(String[] args) {
        // Crea una pila que guarda letras.
        PilaCaracteres letras = new PilaCaracteres();

        // Agrega las letras de JAVA una por una.
        letras.push('J');
        letras.push('A');
        letras.push('V');
        letras.push('A');

        // Saca e imprime las letras al reves para formar AVAJ.
        for (int i = 1; i <= 4; i++) {
            System.out.print(letras.pop());
        }
    }
}
