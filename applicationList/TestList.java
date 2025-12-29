package applicationList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestList {

	public static void main(String[] args) {
		List<Personne> personnes = new ArrayList<>(); 
		personnes.add(new Personne("Alice", 30));
		personnes.add(new Personne("Bob", 25)); 
		personnes.add(new Personne("Charlie", 35));
		personnes.add(new Personne("David", 20));
		personnes.add(new Personne("Eve", 30));
		System.out.println("Liste non triée :");
		 System.out.println(personnes);
		System.out.println("--------------------");
		Collections.sort(personnes);
		 System.out.println("Liste triée par âge :");
		 System.out.println(personnes);
		 System.out.println("--------------------");
		 Personne personneRecherchee = new Personne("Alice", 30);
		 boolean existe = personnes.contains(personneRecherchee);
		 System.out.println("La personne " + personneRecherchee.getNom() + " (" + personneRecherchee.getAge() + " ans) existe dans la liste : " + existe);
		 Personne personneNonExistante = new Personne("Frank", 40);
		 boolean existePas = personnes.contains(personneNonExistante);
		 System.out.println("La personne " + personneNonExistante.getNom() + " (" + personneNonExistante.getAge() + " ans) existe dans la liste : "+ existePas);
		 System.out.println("--------------------");
		 Personne personneASupprimer = new Personne("Bob", 25);
		 boolean supprimee = personnes.remove(personneASupprimer);
		 if (supprimee) {
		 System.out.println("La personne " + personneASupprimer.getNom() + " a été supprimée");
		 } else {
		 System.out.println("La personne " + personneASupprimer.getNom() + " n'a pas été trouvée pour suppression.");
		 }
		 System.out.println("Liste après suppression :");
		 System.out.println(personnes);
		 System.out.println("--------------------");
	}
}
