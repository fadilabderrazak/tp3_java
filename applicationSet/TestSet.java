package applicationSet;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import applicationList.Personne;

public class TestSet {

	public static void main(String[] args) {
		Personne p1 = new Personne("Alice", 30);
		Personne p2 = new Personne("Bob", 25);
		Personne p3 = new Personne("Charlie", 35);
		Personne p4 = new Personne("Bob", 20);
		Personne p5 = new Personne("Alice",30);
		Personne p6 = new Personne("Eve", 28);
		Set<Personne> Hashpersonnes= new HashSet<>();
		Set<Personne> Treepersonnes= new TreeSet<>();
		Hashpersonnes.add(p1);
		Hashpersonnes.add(p2);
		Hashpersonnes.add(p3);
		Hashpersonnes.add(p4);
		Hashpersonnes.add(p5);
		Hashpersonnes.add(p6);
		
		Treepersonnes.add(p1);
		Treepersonnes.add(p2);
		Treepersonnes.add(p3);
		Treepersonnes.add(p4);
		Treepersonnes.add(p5);
		Treepersonnes.add(p6);
		for(Personne p:Hashpersonnes) {
		System.out.println(p);
		}
		System.out.println("----------------------------------------");
		for(Personne p:Treepersonnes) {
			System.out.println(p);
			}
		
		Comparator<Personne> comparator=new Comparator<Personne>() {
			public int compare(Personne o1, Personne o2) {
				return o1.getNom().compareTo(o2.getNom());
			}
		};
		Set<Personne> treeSetParNomDecroissant=new TreeSet<>(comparator);
		treeSetParNomDecroissant.add(p1);
		treeSetParNomDecroissant.add(p2);
		treeSetParNomDecroissant.add(p3);
		treeSetParNomDecroissant.add(p4);
		treeSetParNomDecroissant.add(p5);
		treeSetParNomDecroissant.add(p6);
		System.out.println("----------------------------------------");
		System.out.println("--- Contenu du TreeSet trié par nom décroissant ---");
		for(Personne p:treeSetParNomDecroissant) {
			System.out.println(p);
		}
		
	}
}
