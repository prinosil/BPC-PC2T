package code;

public class Hranol extends Cetverec{

	// konstruktor se zadanim delky hrany, vysky a materialu
	public Hranol(float podstava,float vyska, boolean drevena){
									
		hrana=vyska;
		zeDreva=drevena;
		pocetHranolu++;
	}
	
	// vypocet objemu hranolu
	public float vypoctiObjem() {
		return this.hrana*hrana*hrana;		
	}
	
	// nastaveni materialu
	public void setDreveny(boolean dreveny){
		zeDreva=dreveny;
	}
	
	// zjisteni materialu
	public boolean jeDreveny(){
		return zeDreva;
	}
	
	// zjisteni celkoveho poctu existujicich kostek
	public static int getPocetHranolu(){
		return pocetHranolu;
	}
	
	// zjisteni vysky hranolu
	public float getHrana(){					
		return hrana;
	}
	// nastaveni vysky hranolu
	public void setHrana(float delka){			
		hrana=delka;
	}
		
	private float hrana;
	boolean zeDreva;
	final int pocetHranolu=0;			
	
	
}
