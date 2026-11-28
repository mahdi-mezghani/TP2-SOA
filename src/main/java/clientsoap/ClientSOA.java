package clientsoap;

import clientsoap.generated.CalculatriceWS;
import clientsoap.generated.ICalculatrice;
import clientsoap.generated.Resultat;

/** SOAP client for the JAXB-backed calculator service. */
public class ClientSOA {
    public static void main(String[] args) {
        CalculatriceWS service = new CalculatriceWS();
        ICalculatrice port = service.getCalculatriceWSPort();
        double a = 34;
        double b = 39;

        afficher("Addition", port.somme(a, b));
        afficher("Multiplication", port.multiplication(a, b));
        afficher("Soustraction", port.soustraction(a, b));
        afficher("Division", port.division(a, b));
    }

    private static void afficher(String operation, Resultat resultat) {
        System.out.printf("%s : %.2f %s %.2f = %.2f%n",
                operation,
                resultat.getOperande1(),
                resultat.getOperation(),
                resultat.getOperande2(),
                resultat.getValeur());
    }
}
