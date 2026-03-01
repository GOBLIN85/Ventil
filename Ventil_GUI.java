// Uvozimo razrede vseh razredov za delo z vhodnimi-izhodnimi napravami
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/** 
  * Razred za upravljanje ventilov preko GUI
  * @author Blaž Miklavčič
  * @version GUI V_1
  */
public class Ventil_GUI extends JFrame implements ActionListener {

    private JComboBox<String> tipVentilaBox, materialBox, fiBox;
    private JTextField tlakField, dodatnoField;
    private JButton dodajButton;
    private JTable tabela;
    private DefaultTableModel model;
    private ArrayList<FunkcijaVentila> seznamVentilov;

	/**
	*	To je pojavno okno in njegova vsebina
	*/
    public Ventil_GUI() {
        super("Upravljanje ventilov");

        seznamVentilov = new ArrayList<>();

        // Vmesnik za vnos novih ventilov
        JPanel vnosPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        vnosPanel.setBorder(BorderFactory.createTitledBorder("Dodaj nov ventil"));

        // Izbira tipa ventila
        vnosPanel.add(new JLabel("Tip ventila:"));
        tipVentilaBox = new JComboBox<>(new String[]{"Osnovni", "Pametni", "Industrijski"});
        vnosPanel.add(tipVentilaBox);

        // Izbira materiala cevi
        vnosPanel.add(new JLabel("Material cevi:"));
        materialBox = new JComboBox<>(new String[]{"plastična", "kovinska"});
        vnosPanel.add(materialBox);

        // Izbira prej prednastavljeni premeri (fi) cevi
        vnosPanel.add(new JLabel("Premer cevi v (fi):"));
        fiBox = new JComboBox<>(new String[]{"16", "22", "32", "40", "50"});
        vnosPanel.add(fiBox);

        // Zapis tlaka v sistemu
        vnosPanel.add(new JLabel("Tlak v cevi:"));
        tlakField = new JTextField();
        vnosPanel.add(tlakField);

        // Dodatno zapišemo (vlaga v % ali max tlak)
        vnosPanel.add(new JLabel("Dodatno (vlaga v % ali max tlak):"));
        dodatnoField = new JTextField();
        vnosPanel.add(dodatnoField);

        // Gumb za dodajanje ventila na seznam
        dodajButton = new JButton("Dodaj ventil");
        dodajButton.addActionListener(this);
        vnosPanel.add(dodajButton);

        // Tabela za prikaz ventilov
        model = new DefaultTableModel(new String[]{"Tip", "Material", "Fi", "Tlak", "Dodatno", "Pretok"}, 0);
        tabela = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tabela);

        // Postavitev pojavnega okna - izgled
        setLayout(new BorderLayout());
        add(vnosPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
	
	// Preberemo izbrane ali vpisane podatke iz GUI 
    @Override
    public void actionPerformed(ActionEvent e) {
        String tip = (String) tipVentilaBox.getSelectedItem();			// Tip ventila (Osnovni, Pametni, Industrijski)
        String material = (String) materialBox.getSelectedItem();		// Material cevi (plastična/kovinska)
        String fiText = (String) fiBox.getSelectedItem();				// Prednastavljeni premer cevi
        String tlakText = tlakField.getText().trim();					// Uporabnik vnese vrednost tlaka
        String dodatnoText = dodatnoField.getText().trim();				// Vnešeni dodatni podatki (vlaga v % ali max tlak)

		// Preverimo, ali so osnovni podatki izpolnjeni
        if (material.isEmpty() || fiText.isEmpty() || tlakText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Izpolnite vse osnovne podatke!", "Napaka", JOptionPane.ERROR_MESSAGE);
            return;
        }

		// Pretvorimo tekstovne vnose v številke
        double fi, tlak;
        try {
            fi = Double.parseDouble(fiText);		// fi cevi
            tlak = Double.parseDouble(tlakText);	// Tlak v cevi
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Premer ali tlak nista številki!", "Napaka", JOptionPane.ERROR_MESSAGE);
            return;
        }
	
		// Ustvarimo ustrezen objekt ventila glede na izbran tip ventila 
        try {
            switch (tip) {
                case "Osnovni":
                    double povrsina = 10.0;			// privzeta vrednost površine zalivanja
                    if (!dodatnoText.isEmpty()) povrsina = Double.parseDouble(dodatnoText);
                    FunkcijaVentila ventil = new FunkcijaVentila(material, fi, tlak);
                    ventil.odpriVentil();
                    ventil.zalivanje(povrsina);
                    seznamVentilov.add(ventil);		// Dodaj ventil v seznam
                    model.addRow(new Object[]{tip, material, fi, tlak, dodatnoText, ventil.pretok()});		// Dodaj v tabelo
                    break;

                case "Pametni":
                    double vlaga = 0;
                    if (!dodatnoText.isEmpty()) vlaga = Double.parseDouble(dodatnoText);
                    PametniVentil pametni = new PametniVentil(material, fi, tlak, vlaga);
                    pametni.avtomatskoZalivanje();	// Avtomatsko zalivanje glede na vlago
                    seznamVentilov.add(pametni);
                    model.addRow(new Object[]{tip, material, fi, tlak, vlaga, pametni.pretok()});
                    break;

                case "Industrijski":
                    double maxTlak = 0;
                    if (!dodatnoText.isEmpty()) maxTlak = Double.parseDouble(dodatnoText);
                    IndustrijskiVentil industrijski = new IndustrijskiVentil(material, fi, tlak, maxTlak);
                    industrijski.preveriVarnost();	// Preveri, ali je tlak varen
                    industrijski.odpriVentil();
                    seznamVentilov.add(industrijski);
                    model.addRow(new Object[]{tip, material, fi, tlak, maxTlak, industrijski.pretok()});
                    break;
            }
        } 
		catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Napaka pri ustvarjanju ventila: " + ex.getMessage(), "Napaka", JOptionPane.ERROR_MESSAGE);
        }

        // Po uspešnem vnosu počisti polja
        tlakField.setText("");
        dodatnoField.setText("");
    }

    // Glavna metoda za zagon GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ventil_GUI());
    }
}