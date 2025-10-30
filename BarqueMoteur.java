package GestionPort;

public class BarqueMoteur extends Barque{

	private int puissance;
	
	public BarqueMoteur (String nom, int numero, int puissance) {
		super(nom, numero);
		this.puissance=puissance;
	}

	public int getPuissance() {
		return puissance;
	}
	@Override
	public String toString() {
		return super.toString() + "Avec moteur [puissance:" + puissance +"CV:";
	}
	
	
}
