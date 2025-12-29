package applicationComplete;

import java.util.Collection;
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
	public double calculerMoyenneGeneraleGroupe() {
		 if (etudiants.isEmpty()) {
		 return 0.0;
		 }
		 double sommeMoyennes = 0;
		 int nombreEtudiantsAvecNotes = 0; 
		 for (Etudiant etudiant : etudiants.values()) {
		 if (!etudiant.getNotes().isEmpty()) {
		 sommeMoyennes += etudiant.calculerMoyenne();
		 nombreEtudiantsAvecNotes++;
		 }
		 }
		 if (nombreEtudiantsAvecNotes == 0) {
		 return 0.0;
		 }
		 return sommeMoyennes/nombreEtudiantsAvecNotes;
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
	public Collection<Etudiant> getEtudiants() {
		 return etudiants.values();
		}
	public int getNombreEtudiants() {
		 return etudiants.size();
		}
	@Override
	public String toString() {
	 return "Groupe{" +"nomDuGroupe='" + nomGroupe + '\'' +", nombreEtudiants=" + getNombreEtudiants() +", moyenneGenerale=" + String.format("%.2f", calculerMoyenneGeneraleGroupe()) +'}';
	}

}
