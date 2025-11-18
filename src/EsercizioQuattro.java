public class EsercizioQuattro {
    public static void main(String[] args) {
        int annoDiNascita = 1988;
        int annoCorrente = 2025;

        int eta = annoCorrente - annoDiNascita;

        boolean isMaggiorenne = eta >= 18;

        System.out.println("l'età calcolata è: " + eta + " anni");
        System.out.println("Sei maggiorenne? " + isMaggiorenne);

        if (isMaggiorenne){
            System.out.println("Congratuzioni! sei maggiorenne");
        }
        else{
            System.out.println("Non sei maggiorenne");
        }
    }
}
