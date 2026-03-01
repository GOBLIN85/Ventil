/**
 * Podrazred IndustrijskiVentil
 * Namenjen uporabi v industriji z varnostnim nadzorom tlaka.
 */
public class IndustrijskiVentil extends FunkcijaVentila {

	// Lastnost tlaka
    private double maksimalniTlak;
	
	 /**
     * 	Konstruktor za industrijski ventil.
     */
    public IndustrijskiVentil(String material, double fi, double tlak, double maksimalniTlak) {
        super(material, fi, tlak);
        this.maksimalniTlak = maksimalniTlak;
    }

     /**
     * 	Preveri ali tlak presega dovoljeno mejo.
     */
    public void preveriVarnost() throws TlakException {
        if (getTlak() > maksimalniTlak) {
            throw new TlakException("POZOR! Tlak presega dovoljeno mejo!");
        } 
		else {
            System.out.println("Tlak je v varnih mejah.");
        }
    }
}