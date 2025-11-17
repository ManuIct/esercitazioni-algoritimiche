public class EsercizioDue {
    public static void main(String[] args){
        long timeStampCorrente = 1731835658L;

        byte eta = 37;

        double redditoMedio = 20500.70;

        String nomeCompleto = "Emanuele Palmitessa";

        boolean isMaggiorenne = (eta >= 18);

        char inizialeCognome = 'P';

        System.out.println("---- Dati Personali -----");
        System.out.println("Timestamp: " + timeStampCorrente);
        System.out.println("Età " + eta + " anni");
        System.out.println("Reddito Medio: €" + redditoMedio);
        System.out.println("Nome Completo:" + nomeCompleto);
        System.out.println("E' Maggiorenne? " + isMaggiorenne);
        System.out.println("Iniziale del Cognome: " + inizialeCognome);
    }
}
