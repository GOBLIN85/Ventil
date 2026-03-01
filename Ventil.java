// Uvozimo razrede vseh razredov za delo z vhodnimi-izhodnimi napravami
import java.util.Scanner;
import java.util.ArrayList;

/** 
  * Razred za prikaz delovanja objektno orientiranega programiranja - Ventil.java
  * @author Blaž Miklavčič
  * @version Naloga_34
  *
  */
public class Ventil {

    public static void main(String[] args) {
		
		// Uporabnik preko konzole vnese podatke
        Scanner sc = new Scanner(System.in);
		ArrayList<FunkcijaVentila> seznamVentilov = new ArrayList<>();
    		
		/**
		*	Metoda za izpis na konzoli
		*	Zanka za dinamični vnos podatkov
		*/
		while (true) {
            //System.out.println("\n Izberi tip ventila (1 - osnovni, 2 - pametni, 3 - industrijski):");
			System.out.println("\nIzberi tip ventila:");
			System.out.println("1 - osnovni");
			System.out.println("2 - pametni");
            System.out.println("3 - industrijski");
			String vnos = sc.nextLine().trim();
            if (vnos.isEmpty()) {
                break;  // pritisnjen Enter brez podatkov, se prekine program 
            }

            int izbira;
            try {
                izbira = Integer.parseInt(vnos);
            } 
			catch (NumberFormatException e) {
                System.out.println("Neveljavna izbira. Poskusi ponovno.");
                continue;
            }

            System.out.println("Ali je cev plastična ali kovinska?");
            String material = sc.nextLine().trim();
            if (material.isEmpty()) {
                System.out.println("Neveljaven vnos materiala. Poskusi ponovno.");
                continue;
            }

            System.out.println("Vnesi premer cevi (fi):");
            double fi;
            try {
                fi = Double.parseDouble(sc.nextLine().trim());
            } 
			catch (NumberFormatException e) {
                System.out.println("Neveljaven premer. Poskusi ponovno.");
                continue;
            }

            System.out.println("Vnesi tlak v cevi:");
            double tlak;
            try {
                tlak = Double.parseDouble(sc.nextLine().trim());
            } 
			catch (NumberFormatException e) {
                System.out.println("Neveljaven tlak. Poskusi ponovno.");
                continue;
            }

            // Ustvarjanje objektov glede na tip ventila
            try {
                switch (izbira) {
					// osnovni ventil
                    case 1: 
                        System.out.println("Vnesi površino za zalivanje:");
                        double povrsina = Double.parseDouble(sc.nextLine().trim());
                        FunkcijaVentila ventil = new FunkcijaVentila(material, fi, tlak);
                        ventil.odpriVentil();
                        System.out.println("Pretok: " + ventil.pretok() + " litrov/h.");
                        ventil.zalivanje(povrsina);
                        seznamVentilov.add(ventil);
                        break;
					
					// pametni ventil
                    case 2: 
                        System.out.println("Vnesi trenutno vlago tal (%):");
                        double vlaga = Double.parseDouble(sc.nextLine().trim());
                        PametniVentil pametni = new PametniVentil(material, fi, tlak, vlaga);
                        pametni.avtomatskoZalivanje();
                        System.out.println("Pretok pametnega ventila: " + pametni.pretok() + " litrov/h.");
                        seznamVentilov.add(pametni);
                        break;
					
					// industrijski ventil
                    case 3: 
                        System.out.println("Vnesi maksimalni dovoljeni tlak:");
                        double maxTlak = Double.parseDouble(sc.nextLine().trim());
                        IndustrijskiVentil industrijski = new IndustrijskiVentil(material, fi, tlak, maxTlak);
                        industrijski.preveriVarnost();
                        industrijski.odpriVentil();
                        System.out.println("Pretok industrijskega ventila: " + industrijski.pretok() + " litrov/h.");
                        seznamVentilov.add(industrijski);
                        break;

                    default:
                        System.out.println("Neveljavna izbira.");
                        break;
					}
				} 
				catch (Exception e) {
                System.out.println("Napaka pri ustvarjanju ventila: " + e.getMessage());
				}
			}
		
		
		// Dodatni primeri z vnaprej določenimi ventili
        try {
            PametniVentil pametni = new PametniVentil("plastična", 22, 3, 30);
            pametni.avtomatskoZalivanje();
            seznamVentilov.add(pametni);

            IndustrijskiVentil industrijski = new IndustrijskiVentil("kovinska", 40, 6, 8);
            industrijski.preveriVarnost();
            industrijski.odpriVentil();
            seznamVentilov.add(industrijski);
			} 
		catch (Exception e) {
            System.out.println("Napaka pri vnaprej določenih ventilih: " + e.getMessage());
        }

        // Izpis vseh ventilov v seznamu
        System.out.println("\n { Vsi ventili v seznamu }");
        for (FunkcijaVentila v : seznamVentilov) {
            String tip = v.getClass().getSimpleName();
            String mat = tip.equals("FunkcijaVentila") ? "osnovni" :
                         tip.equals("PametniVentil") ? "plastična/kovinska" : "kovinska";

            System.out.print(tip + " | Material: " + mat + " | Pretok: ");
            try {
                System.out.println(v.pretok() + " litrov/h");
				}
			catch (Exception e) {
                System.out.println("ni mogoč: " + e.getMessage());
            }
        }
		
        sc.close();
    }	
}