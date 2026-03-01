/**
 * Vmesnik za osnovni nadzor ventila
 */
public interface NadzorVentila {

    // metoda za odpiranje ventila
    void odpriVentil() throws VentilException;

    // metoda za zapiranje ventila
    void zapriVentil() throws VentilException;
}