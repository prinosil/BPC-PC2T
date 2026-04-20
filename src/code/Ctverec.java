package code;
public class Ctverec {

	private float hrana;
	
	// konstruktor se zadanim delky hrany ctverce
	public Ctverec(float hrana){				
		hrana=hrana;			
	}
	
	// vypocet obsahu ctverce
	public int vypoctiObsah(){					
		return (int)(hrana*hrana);		
	}
	// zjisteni delky hrany ctverce
	public float getHrana(){					
		return hrana;
	}
	// nastaveni delky hrany ctverce
	public void setHrana(float delka){			
		hrana=delka;
	}
	
}
