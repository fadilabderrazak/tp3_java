package gestionMap;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TestCollections {

	public static void main(String[] args) {
		LinkedList<Etudiant> listeEtudiants=new LinkedList<>();
		Etudiant e1 = new Etudiant(101, "Alice");
		 e1.addNote(15.5);
		 e1.addNote(18.0);
		 listeEtudiants.add(e1);
		 Etudiant e2 = new Etudiant(102, "Bob");
		 e2.addNote(12.0);
		 e2.addNote(14.5);
		 listeEtudiants.add(e2);
		 Etudiant e3 = new Etudiant(103, "Charlie");
		 e3.addNote(10.0);
		 e3.addNote(8.0);
		 listeEtudiants.add(e3);
		 Etudiant e4 = new Etudiant(101, "Alice Bis");
		 e4.addNote(16.0);
		 e4.addNote(17.0);
		 listeEtudiants.add(e4);
		 Etudiant e5 = new Etudiant(104, "David");
		 e5.addNote(19.0);
		 e5.addNote(20.0);
		 listeEtudiants.add(e5);
		 System.out.println("--- Contenu de la LinkedList ---");
		 for (Etudiant e : listeEtudiants) {
		 System.out.println(e);
		 }
		 System.out.println("Taille de la LinkedList : " + listeEtudiants.size());
		 Set<Etudiant> setEtudiants=new HashSet<>(listeEtudiants);
		 System.out.println("\n--- Contenu du HashSet ---");
		 	for (Etudiant e : setEtudiants) {
		 		System.out.println(e);
		 	}
		 System.out.println("Taille du HashSet : " + setEtudiants.size());
		 System.out.println("\n--- Différences observées ---");
		 System.out.println("La LinkedList contient 5 étudiants, y compris 'Alice Bis'(matricule 101).");
		 System.out.println("Le HashSet contient 4 étudiants. L'étudiant 'Alice Bis' n'y est pas, car il a le même matricule (101) que 'Alice'.");
		 System.out.println("Puisque la méthode equals() de la classe Etudiant compare uniquement les matricules, le HashSet considère que ces deux objets sont identiques et n'en conserve qu'un seul.");
		 System.out.println("L'ordre d'affichage n'est pas garanti dans le HashSet, contrairement à la LinkedList qui conserve l'ordre d'insertion.");
		 System.out.println("\n--- Fin de l'exercice 4 ---\n");
		 //---debut de exercice 5---
		 System.out.println("--- Début de l'exercice 5 ---\n");
		 Groupe groupeA = new Groupe("Groupe A");
		 groupeA.ajouterEtudiant(new Etudiant(101, "Alice"));
		 groupeA.ajouterEtudiant(new Etudiant(105, "Emilie"));
		 groupeA.ajouterEtudiant(new Etudiant(102, "Bob"));
		 groupeA.ajouterEtudiant(new Etudiant(106, "Frank"));
		 groupeA.ajouterEtudiant(new Etudiant(103, "Charlie"));
		 groupeA.ajouterEtudiant(new Etudiant(101, "Alice Corrigée"));
		 groupeA.afficherEtudiant();
		 Etudiant etudiantTrouve = groupeA.rechercherEtudiant(102);
		 if (etudiantTrouve != null) {
		 System.out.println("Etudiant trouvé: " + etudiantTrouve);
		 } else {
		 System.out.println("Etudiant non trouvé.");
		 }
		 Etudiant etudiantNonTrouve = groupeA.rechercherEtudiant(999);
		 if (etudiantNonTrouve != null) {
		 System.out.println("Etudiant trouvé: " + etudiantNonTrouve);
		 } else {
		 System.out.println("Etudiant non trouvé.");
		 }
		 groupeA.supprimerEtudiant(105);
		 groupeA.supprimerEtudiant(999);
		 groupeA.afficherEtudiant();
		 System.out.println("\n--- Affichage des étudiants du groupe A triés par matricule (avec TreeMap) ---");
		 TreeMap<Integer, Etudiant> etudiantsTries=new TreeMap<>(groupeA.getEtudiantsTries());
		 if (etudiantsTries.isEmpty()) {
			 System.out.println("Le groupe est vide.");
			 } else {
			 for (Map.Entry<Integer, Etudiant> entry : etudiantsTries.entrySet()) {
			 System.out.println("Matricule: " + entry.getKey() + ", " + entry.getValue());
			 	}
			 }
		System.out.println("--------------------------------------------------------------");
		// --- Comment utiliser keySet() et values() --- 
		System.out.println("\n--- Utilisation de keySet() ---");
			for (Integer matricule : etudiantsTries.keySet()) {
				System.out.println("Matricule seul: " + matricule);
			}
			System.out.println("\n--- Utilisation de values() ---");
			for (Etudiant etudiant : etudiantsTries.values()) {
				System.out.println("Etudiant seul: " + etudiant);
			}
	}
	
	
}
