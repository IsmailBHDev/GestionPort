package GestionPort;

public class Barque {
	private String nom;
	private int numero;
	
	public Barque(String nom, int numero) {
		this.nom=nom;
		this.numero=numero;
	}

	@Override
	public String toString() {
		return "Barque [nom=" + nom + ", numero=" + numero + "]";
	}

}
