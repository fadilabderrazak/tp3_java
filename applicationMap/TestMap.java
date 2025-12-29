package applicationMap;

public class TestMap {

	public static void main(String[] args) {
		Annuaire monAnnuaire = new Annuaire();
		
		monAnnuaire.ajouterContact(new Contact("Alice", "0612345678"));
		monAnnuaire.ajouterContact(new Contact("Bob", "0798765432"));
	    monAnnuaire.ajouterContact(new Contact("Charlie", "0655443322"));
		monAnnuaire.ajouterContact(new Contact("David", "0711223344"));
		monAnnuaire.ajouterContact(new Contact("Eve", "0699887766"));
		monAnnuaire.ajouterContact(new Contact("Alice", "0600000000"));
		monAnnuaire.afficherContact();
		Contact trouve = monAnnuaire.rechercherContact("Bob");
		 if (trouve != null) {
		 System.out.println("Contact trouvé : " + trouve);
		 } else {
		 System.out.println("Contact non trouvé.");
		 }
		 Contact nonTrouve = monAnnuaire.rechercherContact("Frank");
		 if (nonTrouve != null) {
		 System.out.println("Contact trouvé : " + nonTrouve);
		 } else {
		 System.out.println("Contact non trouvé.");
		 }
		 monAnnuaire.supprimerContact("Charlie");
		 monAnnuaire.supprimerContact("Zoe");
		 monAnnuaire.afficherContact();
		 
	}

}
