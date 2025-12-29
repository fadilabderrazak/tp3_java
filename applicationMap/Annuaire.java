package applicationMap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Annuaire {
	private HashMap<String, Contact> contacts;

	public Annuaire() {
		this.contacts = new HashMap<>();
	}
	public void ajouterContact(Contact contact) {
		contacts.put(contact.getNom(), contact);
		System.out.println("Contact ajouté : " + contact.getNom());
	}
	public Contact rechercherContact(String nom) {
		System.out.println("Recherche du contact : " + nom);
		return contacts.get(nom);
		}

	public void afficherContact() {
		System.out.println("\n--- Annuaire (trié par nom) ---");
		TreeMap<String, Contact> annuaireTrie = new TreeMap<>(contacts);
		if(annuaireTrie.isEmpty()) {
			System.out.println("L'annuaire est vide.");
		}else {
			for(Map.Entry<String, Contact> entry:annuaireTrie.entrySet()) {
				System.out.println(entry.getValue());
			}
		}
	}
	public void supprimerContact(String nom) {
		if(contacts.get(nom) == null) {
			System.out.println("Le contact " + nom + " n'a pas été trouvé.");
		}else {
			contacts.remove(nom);
			System.out.println("Contact supprimé : " + nom);
		}
	}
}
