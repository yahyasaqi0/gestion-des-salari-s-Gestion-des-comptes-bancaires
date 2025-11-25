package ex1;

public class Main {

	public static void main(String[] args) {
		
		 // Créer départements
        Departement d1 = new Departement(1, "Informatique");
        Departement d2 = new Departement(2, "Comptabilité");

        // Créer salariés
        Salarie s1 = new Salarie("M01", "Ali", "Hassan", 7000);
        Salarie s2 = new Salarie("M02", "Samira", "Nadia", 5500);
        Salarie s3 = new Salarie("M03", "Karim", "Said", 8000);
        Salarie s4 = new Salarie("M04", "Yahya", "Saqi", 6000);

        // Affecter salariés aux départements
        d1.ajouterSalarie(s1);
        d1.ajouterSalarie(s3);

        d2.ajouterSalarie(s2);
        d2.ajouterSalarie(s4);

        // Afficher les détails
        d1.afficherDetails();
        d2.afficherDetails();
    }

	}

