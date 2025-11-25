package ex2;
import java.util.Date;
public class Main {

	public static void main(String[] args) {
		// 1. Créer un client
        Client c = new Client("EE123456", "Saqi", "Yahya", "0600000000");

        // 2. Créer un compte bancaire associé au client
        Compte compte = new Compte("C001", new Date(), c);

        // 3. Ajouter des opérations
        compte.ajouterOperation(new Operation(new Date(2025-1900, 0, 5), 2000, "VERS"));
        compte.ajouterOperation(new Operation(new Date(2025-1900, 0, 7), 500, "RETR"));
        compte.ajouterOperation(new Operation(new Date(2025-1900, 0, 3), 1500, "VERS"));

        // 4. Afficher les détails du compte
        compte.afficherDetails();
    }

	}

