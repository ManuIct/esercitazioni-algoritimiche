public class EsercizioOtto {

    public static void main(String[] args) {


        String testo = "Ciao Mondo";
        int indiceO = testo.indexOf('o');

        boolean isPari = (indiceO % 2 == 0);

        System.out.println("L'indice della prima 'o' è: " + indiceO);
        System.out.println("L'indice (" + indiceO + ") è un numero pari? " + isPari);
    }
}
