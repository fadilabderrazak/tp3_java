package manipListsEtSets;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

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
	}

}
