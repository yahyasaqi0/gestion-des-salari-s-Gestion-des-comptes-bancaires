package ex1;

public class Salarie {
	private String matricule;
	private String nom;
	private String prenom;
	private double salaire;
	private Departement departement;
	
	public Salarie(String matricule,String nom,String prenom,double salaire) {
		this.matricule=matricule;
		this.nom=nom;
		this.prenom=prenom;
		this.salaire=salaire;
	}
	
	   public String getMatricule() { return matricule; }
	    public String getNom() { return nom; }
	    public String getPrenom() { return prenom; }
	    public double getSalaire() { return salaire; }

	    public Departement getDepartement() {
	    	return getDepartement();
	    	}
	    
	    public void setDepartement(Departement departement) {
	        this.departement = departement;
	    }

	    @Override
	    public String toString() {
	        return matricule + " - " + nom + " " + prenom + " (" + salaire + " DH)";
	    }
}
