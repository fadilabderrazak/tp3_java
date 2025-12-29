package applicationComplete;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;


public class TestCollections {
private static TreeMap<String, Groupe> groupes = new TreeMap<>();
	public static void main(String[] args) {
		
		 Groupe groupeA = new Groupe("Groupe A");
	        Etudiant alice = new Etudiant(101, "Alice");
	        alice.addNote(15.5);
	        alice.addNote(16.0);
	        alice.addNote(14.5);
	        groupeA.ajouterEtudiant(alice);
	        Etudiant bob = new Etudiant(102, "Bob");
	        bob.addNote(12.0);
	        bob.addNote(13.5);
	        bob.addNote(11.5);
	        groupeA.ajouterEtudiant(bob);        
	        Etudiant charlie = new Etudiant(103, "Charlie");
	        charlie.addNote(17.0);
	        charlie.addNote(18.5);
	        charlie.addNote(16.5);
	        groupeA.ajouterEtudiant(charlie);
	        Etudiant emilie = new Etudiant(105, "Emilie");
	        emilie.addNote(14.0);
	        emilie.addNote(15.0);
	        groupeA.ajouterEtudiant(emilie);
	        Etudiant frank = new Etudiant(106, "Frank");
	        frank.addNote(10.0);
	        frank.addNote(11.5);
	        frank.addNote(12.0);
	        groupeA.ajouterEtudiant(frank);
	        groupes.put(groupeA.getNomGroupe(), groupeA);
	        System.out.println("\n=== Création du Groupe B ===");
	        Groupe groupeB = new Groupe("Groupe B");
	        Etudiant david = new Etudiant(201, "David");
	        david.addNote(16.0);
	        david.addNote(17.5);
	        david.addNote(18.0);
	        groupeB.ajouterEtudiant(david);
	        Etudiant emma = new Etudiant(202, "Emma");
	        emma.addNote(19.0);
	        emma.addNote(18.5);
	        emma.addNote(19.5);
	        groupeB.ajouterEtudiant(emma);
	        Etudiant george = new Etudiant(203, "George");
	        george.addNote(11.0);
	        george.addNote(10.5);
	        george.addNote(12.0);
	        groupeB.ajouterEtudiant(george);
	        
	        groupes.put(groupeB.getNomGroupe(), groupeB);
	        System.out.println("\n=== Création du Groupe C ===");
	        Groupe groupeC = new Groupe("Groupe C");
	        
	        Etudiant hannah = new Etudiant(301, "Hannah");
	        hannah.addNote(15.0);
	        hannah.addNote(14.5);
	        groupeC.ajouterEtudiant(hannah);
	        
	        Etudiant ian = new Etudiant(302, "Ian");
	        ian.addNote(13.0);
	        ian.addNote(14.0);
	        ian.addNote(15.5);
	        groupeC.ajouterEtudiant(ian);
	        
	        Etudiant julia = new Etudiant(303, "Julia");
	        julia.addNote(17.5);
	        julia.addNote(16.0);
	        julia.addNote(18.0);
	        groupeC.ajouterEtudiant(julia);
	        
	        Etudiant kevin = new Etudiant(304, "Kevin");
	        kevin.addNote(12.5);
	        kevin.addNote(13.0);
	        groupeC.ajouterEtudiant(kevin);
	        
	        groupes.put(groupeC.getNomGroupe(), groupeC);

	        groupeA.afficherEtudiant();

	        System.out.println("\n=== Test de recherche dans le Groupe A ===");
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
	        System.out.println("\n=== Test de suppression ===");
	        groupeA.supprimerEtudiant(105);
	        groupeA.supprimerEtudiant(999);
	        groupeA.afficherEtudiant();
	        System.out.println("\n--- Affichage des étudiants du groupe A triés par matricule (avec TreeMap) ---");
	        TreeMap<Integer, Etudiant> etudiantsTries = new TreeMap<>();
	        for (Etudiant e : groupeA.getEtudiants()) {
	            etudiantsTries.put(e.getMatricule(), e);
	        }
	        
	        if (etudiantsTries.isEmpty()) {
	            System.out.println("Le groupe est vide.");
	        } else {
	            for (Map.Entry<Integer, Etudiant> entry : etudiantsTries.entrySet()) {
	                System.out.println("Matricule: " + entry.getKey() + ", " + entry.getValue());
	            }
	        }
	        System.out.println("--------------------------------------------------------------");

	        afficherTousLesGroupes();
	        trierGroupesParNombreEtudiants();
	        afficherMoyennesParGroupe();
	        rechercherEtudiantDansTousLesGroupes(102);
	        rechercherEtudiantDansTousLesGroupes(202);
	        rechercherEtudiantDansTousLesGroupes(303);
	        rechercherEtudiantDansTousLesGroupes(999);

	        rechercherEtudiantParNom("Emma");
	        rechercherEtudiantParNom("ali");
	        rechercherEtudiantParNom("XYZ");

	        System.out.println("\n========== FIN DU PROGRAMME ==========");
	    }
	    private static void afficherTousLesGroupes() {
	        System.out.println("\n========== LISTE DE TOUS LES GROUPES ==========");
	        if (groupes.isEmpty()) {
	            System.out.println("Aucun groupe enregistré.");
	            return;
	        }
	        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
	            System.out.println(entry.getValue());
	        }
	        System.out.println("==============================================");
	    }

	    private static void trierGroupesParNombreEtudiants() {
	        System.out.println("\n========== GROUPES TRIÉS PAR NOMBRE D'ÉTUDIANTS (décroissant) ==========");
	        
	        List<Map.Entry<String, Groupe>> listeGroupes = new ArrayList<>(groupes.entrySet());
	        listeGroupes.sort((g1, g2) -> 
	            Integer.compare(g2.getValue().getNombreEtudiants(), 
	                          g1.getValue().getNombreEtudiants())
	        );
	        
	        if (listeGroupes.isEmpty()) {
	            System.out.println("Aucun groupe à afficher.");
	            return;
	        }
	        
	        for (Map.Entry<String, Groupe> entry : listeGroupes) {
	            Groupe groupe = entry.getValue();
	            System.out.println("Groupe: " + groupe.getNomGroupe() + 
	                             " | Nombre d'étudiants: " + groupe.getNombreEtudiants() +
	                             " | Moyenne générale: " + String.format("%.2f", groupe.calculerMoyenneGeneraleGroupe()));
	        }
	        System.out.println("========================================================================");
	    }

	    private static void afficherMoyennesParGroupe() {
	        System.out.println("\n========== MOYENNES GÉNÉRALES PAR GROUPE ==========");
	        if (groupes.isEmpty()) {
	            System.out.println("Aucun groupe enregistré.");
	            return;
	        }
	        
	        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
	            double moyenne = entry.getValue().calculerMoyenneGeneraleGroupe();
	            System.out.println("Groupe " + entry.getKey() + ": " + 
	                             String.format("%.2f", moyenne) + "/20");
	        }
	        System.out.println("==================================================");
	    }
	    private static void rechercherEtudiantDansTousLesGroupes(int matricule) {
	        System.out.println("\n=== Recherche globale de l'étudiant avec matricule " + matricule + " ===");
	        boolean trouve = false;
	        
	        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
	            Etudiant etudiant = entry.getValue().rechercherEtudiant(matricule);
	            if (etudiant != null) {
	                System.out.println("✓ Trouvé dans le groupe '" + entry.getKey() + "': " + etudiant);
	                trouve = true;
	            }
	        }
	        
	        if (!trouve) {
	            System.out.println("✗ Aucun étudiant avec le matricule " + matricule + " n'a été trouvé dans aucun groupe.");
	        }
	        System.out.println("----------------------------------------------------------");
	    }

	    private static void rechercherEtudiantParNom(String nom) {
	        System.out.println("\n=== Recherche des étudiants contenant '" + nom + "' ===");
	        boolean trouve = false;
	        
	        for (Map.Entry<String, Groupe> entry : groupes.entrySet()) {
	            for (Etudiant etudiant : entry.getValue().getEtudiants()) {
	                if (etudiant.getNom().toLowerCase().contains(nom.toLowerCase())) {
	                    System.out.println("✓ Trouvé dans le groupe '" + entry.getKey() + "': " + etudiant);
	                    trouve = true;
	                }
	            }
	        }
	        
	        if (!trouve) {
	            System.out.println("✗ Aucun étudiant trouvé avec le nom contenant '" + nom + "'.");
	        }
	        System.out.println("----------------------------------------------------------");
	    }
	}
