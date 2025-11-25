package ex2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;

public class Compte {
	 private String numero;
	    private Date dateCreation;
	    private double solde;  // NON utilisé directement → recalculé à partir des opérations
	    private Client client;
	    private ArrayList<Operation> operations;

	    public Compte(String numero, Date dateCreation, Client client) {
	        this.numero = numero;
	        this.dateCreation = dateCreation;
	        this.client = client;
	        this.operations = new ArrayList<>();
	    }

	    public void ajouterOperation(Operation op) {
	        operations.add(op);
	    }

	    // Solde réel du compte
	    public double getSolde() {
	        double s = 0;
	        for (Operation op : operations) {
	            if (op.getType().equals("VERS")) s += op.getMontant();
	            else if (op.getType().equals("RETR")) s -= op.getMontant();
	        }
	        return s;
	    }

	    public void afficherDetails() {
	        System.out.println("\n===== DÉTAIL DU COMPTE =====");
	        System.out.println("Numéro du compte : " + numero);
	        System.out.println("Date de création : " + dateCreation);
	        System.out.println(client);

	        // Tri des opérations par date
	        Collections.sort(operations, Comparator.comparing(Operation::getDate));

	        System.out.println("\n--- Liste des opérations (triées) ---");
	        for (Operation op : operations) {
	            System.out.println(op);
	        }

	        System.out.println("\nSolde actuel : " + getSolde() + " DH");
	    }
}
