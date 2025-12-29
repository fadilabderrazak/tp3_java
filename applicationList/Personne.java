package applicationList;
import java.util.Objects;

public class Personne implements Comparable<Personne> {

private String nom;
private int age;
public Personne(String nom, int age) {
	this.nom = nom;
	this.age = age;
}
public String toString() {
    return "Personne{nom='" + nom + "', age=" + age + "}";
}

public String getNom() {
	return nom;
}
public int getAge() {
	return age;
}
public void setNom(String nom) {
	this.nom = nom;
}
public void setAge(int age) {
	this.age = age;
}
public int compareTo(Personne o) {
	
	 return Integer.compare(this.age, o.age);
}
public boolean equals(Object o) {
	if(this==o) return true;
	if (o == null ||this.getClass() != o.getClass()) return false;
    Personne personne = (Personne) o;
    return age == personne.age && Objects.equals(nom, personne.nom);
}
public int hashCode() {
    return Objects.hash(nom, age);
}
}
