public class EsercizioSei {
    public static void main(String[] args) {
        int annoDiNascita = 1988;
        int annoCorrente = 2025;

        int eta = annoCorrente - annoDiNascita;

        System.out.println("Il numero dei tuoi anni + 1 è un numero pari?" + ((eta + 1) % 2 == 0));
    }
}
