import java.sql.SQLOutput;

public class EsercizioTre {
    public static void main(String[] args) {
        final String nome = "Emanuele ";
        final String cognome = "Palmitessa";
        int lunghezzaNome = nome.length();
        int lunghezzaCognome = cognome.length();
        int sommaLunghezze = lunghezzaNome + lunghezzaCognome;

        System.out.println("Nome: " + nome + " (Lunghezza: " + lunghezzaNome + ")");
        System.out.println("Cognome: " + cognome + " (Lunghezza " + lunghezzaCognome + ")");
        System.out.println("-----");
        System.out.println("Somma totale dei caratteri: " + sommaLunghezze);
    }
}
