package poo;

public class Personne {

		String nom;
		String prenom;
		String adresse;
		int age;
		

	 public Personne() {
		
	}
	public Personne(String nom, String prenom, String adresse, int age) {
		this.nom = nom;
		this.prenom = prenom;
		this.adresse = adresse;
		this.age = age;
	}
	public String getNom() {
		return nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		
	}
}
