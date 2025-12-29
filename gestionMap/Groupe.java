package gestionMap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Groupe {
private String nomGroupe;
private HashMap<Integer, Etudiant> etudiants;
public Groupe(String nomGroupe) {
	this.nomGroupe = nomGroupe;
	this.etudiants = new HashMap<>();
}
public String getNomGroupe() {
	return nomGroupe;
}

public void ajouterEtudiant(Etudiant etudiant) {
	etudiants.put(etudiant.getMatricule(), etudiant);
	System.out.println("Etudiant " + etudiant.getNom() + " (Mat: " + etudiant.getMatricule() + ") ajouté au groupe " + nomGroupe + ".");
}
public void afficherEtudiant() {
	System.out.println("\n--- Etudiants du groupe " + nomGroupe + " (ordre non garanti) ---");
	if(etudiants.isEmpty()) {
		System.out.println("Le groupe est vide.");
	}else {
		for(Map.Entry<Integer,Etudiant> entry: etudiants.entrySet()){
			System.out.println("Matricule: " + entry.getKey() + ", " + entry.getValue());	
		}
	}
	System.out.println("----------------------------------------");
}
public Etudiant rechercherEtudiant(int matricule) {
	System.out.println("Recherche de l'étudiant avec matricule " + matricule + " dans le groupe " + nomGroupe + ".");
	return etudiants.get(matricule);
}
public void supprimerEtudiant(int matricule) {
	if(etudiants.get(matricule)==null) {
		System.out.println("Aucun étudiant trouvé avec le matricule " + matricule + ".");
	}else {
		System.out.println("Etudiant " + etudiants.remove(matricule).getNom() + " supprimé.");
		etudiants.remove(matricule);
	}
}
public TreeMap<Integer, Etudiant> getEtudiantsTries() {
    return new TreeMap<>(etudiants);
}
}
