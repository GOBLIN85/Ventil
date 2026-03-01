
/** 
  * Razred za delo z Ventil.java
  * @author Blaž Miklavčič
  * @version Naloga_27
  *
  */
public class FunkcijaVentila implements NadzorVentila {
	
	//  Deklariramo lastnosti cevi za ventil
    private String material;
    private double fi;
    private double tlak;
    private boolean odprt;

	/**
     * Konstruktor za inicializacijo ventila.
     */
    public FunkcijaVentila(String material, double fi, double tlak) {
        this.material = material;
        this.fi = fi;
        this.tlak = tlak;
        this.odprt = false;
    }

	 /**
     * 	Inicializiramo lastnosti delovanja, ko se odpre ventil
     */    
	@Override
    public void odpriVentil() throws VentilException {
        if (!odprt) {
            odprt = true;
            System.out.println("Ventil je odprt, voda teče.");
        } else {
            throw new VentilException("Ventil je že odprt!");
        }
    }
	
	// Lastnost zaprtega ventila
    @Override
    public void zapriVentil() throws VentilException {
        if (odprt) {
            odprt = false;
            System.out.println("Ventil je zaprt.");
        } else {
            throw new VentilException("Ventil je že zaprt!");
        }
    }
	
	// pokličemo funkcijo industrijski ventil za tlak
	public double getTlak() {
		return tlak;
	}

    // Funkcija za izračun pretoka
    public double pretok() throws PretokException {
        if (!odprt) {
            throw new PretokException("Ventil je zaprt. Pretok ni mogoč.");
        }
        double p = fi * tlak;
        if (material.equalsIgnoreCase("kovinska")) p *= 1.2;
        return p / 2;
    }

    /**
	*	Preverimo ali je dovolj vode za zalivanje
    **/
	public void zalivanje(double povrsina) throws PretokException {
        double p = pretok();
        if (p > povrsina / 10) {
            System.out.println("Njiva bo zalita.");
        } 
		else {
            throw new PretokException("Premalo vode za zalivanje.");
        }
    }
}

