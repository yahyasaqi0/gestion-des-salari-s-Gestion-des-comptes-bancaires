package ex1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Departement {
    private int id;
    private String nom;
    private ArrayList<Salarie> salaries;

    public Departement(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.salaries = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNom() { return nom; }

    public void ajouterSalarie(Salarie s) {
        s.setDepartement(this);   // affectation ManyToOne
        salaries.add(s);
    }

    public double totalSalaires() {
        double total = 0;
        for (Salarie s : salaries) total += s.getSalaire();
        return total;
    }

    public void afficherDetails() {
        System.out.println("\n=== Département : " + nom + " ===");

        // Trier par salaire croissant
        Collections.sort(salaries, Comparator.comparingDouble(Salarie::getSalaire));

        System.out.println("Liste des salariés (triés) :");
        for (Salarie s : salaries) {
            System.out.println(" - " + s);
        }

        System.out.println("Total des salaires : " + totalSalaires() + " DH");
    }
}

