package applicationMap;

import java.util.Objects;

public class Contact {
	private String nom;
	private String telephone;
	public Contact(String nom, String telephone) {
		this.nom = nom;
		this.telephone = telephone;
	}
	public String getNom() {
		return nom;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	@Override
	public int hashCode() {
		return Objects.hash(nom);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Contact other = (Contact) obj;
		return Objects.equals(nom, other.nom);
	}
	@Override
	public String toString() {
		return "Contact [nom=" + nom + ", telephone=" + telephone + "]";
	}
	
}
