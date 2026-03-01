/**
 * Podrazred PametniVentil
 * Razširja osnovni ventil z merjenjem vlage.
 */
public class PametniVentil extends FunkcijaVentila {

    private double senzorVlaga;   // vlaga v %
	
	/**
     * 	Konstruktor za pametni ventil.
     */
    public PametniVentil(String material, double fi, double tlak, double senzorVlaga) {
        super(material, fi, tlak);
        this.senzorVlaga = senzorVlaga;
    }
	
	/**
     * Dodatna metoda za samodejno odpiranje glede na vlago.
     */
    public void avtomatskoZalivanje() throws PretokException, VentilException {
        if (senzorVlaga < 40) {
            System.out.println("Zemlja je suha. Samodejno odpiranje ventila.");
            odpriVentil();
        } 
		else {
            throw new PretokException("Vlaga je dovolj visoka. Zalivanje ni potrebno.");
        }
    }
}