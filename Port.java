package GestionPort;

public class Port {
	private String nomP;
	private  int capacity;
	private Barque[] barques;
	private int nbBarque;
	private double taxJour;
	
	
	
	public Port(String nomP, int capacity, double taxJour) {
		this.nomP=nomP;
		this.capacity=capacity;
		this.barques = new Barque[capacity];	
		this.nbBarque=0;
		this.taxJour=taxJour;
	}
	
	public boolean ajouterBarque(Barque b) {
		if(nbBarque<capacity) {
			barques[nbBarque++]=b ;
			return true;
		}
		return false;	
	}
	public double calculTax() {
		double total=0;
		for (int i=0 ; i<nbBarque; i++) {
			Barque b= barques[i];
			double tax =taxJour;
			if (b instanceof BarqueMoteur) {
				int p=((BarqueMoteur) b).getPuissance();
				if (p<5) {
					tax *=1.10;
				}
				else {
					tax *= 1.20;
				}
			}
			total+=tax;
		}
		return total;
	}

}
