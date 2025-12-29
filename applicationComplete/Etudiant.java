package applicationComplete;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Etudiant {
	private int matricule;
	private String nom ;
	private List<Double> notes;
	public Etudiant(int matricule, String nom) {
		this.matricule = matricule;
		this.nom = nom;
		this.notes=new ArrayList<>();	
	}
	public int getMatricule() {
		return matricule;
	}
	public String getNom() {
		return nom;
	}
	public void setMatricule(int matricule) {
		this.matricule = matricule;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public List<Double> getNotes() {
		return notes;
	}
	
	@Override
	public String toString() {
		return "Etudiant [matricule=" + matricule + ", nom=" + nom + ", moyenne=" + String.format("%.2f", calculerMoyenne())+ "]";
	}
	public void addNote(double note) {
		if(note<0 || note>20) {
			System.out.println("Note invalide (doit être entre 0 et 20) : " + note);
		}else {
			notes.add(note);
		}
	}
	public Double calculerMoyenne() {
		if (notes.isEmpty()) {
            return 0.0;
        }
		double moyenne=0;
		for(Double e:notes) {
			moyenne+=e;
		}
		return moyenne/notes.size();
	}
	@Override
	public int hashCode() {
		return Objects.hash(matricule);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Etudiant other = (Etudiant) obj;
		return matricule == other.matricule;
	}

}
