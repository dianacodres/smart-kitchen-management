package ro.ugal.aciee.echipamente;
import javax.swing.*;

import javax.swing.table.DefaultTableModel;

import java.awt.*;

//import java.awt.event.*;
 
/**

*

* @author Profesor

*/

public class EspressorCafetiera extends JFrame {

    // Radio buttons pentru tip echipament

    private JRadioButton rbEspressor;

    private JRadioButton rbCafetiera;

    private JComboBox<String> comboFiltrare;

    private JPanel panelCriterii;

    private JTable table;

    private DefaultTableModel tableModel;

    // Câmpuri pentru criterii

    private JTextField tfPresiuneMin, tfPretMax;

    private JTextField tfCuloare, tfConsumMin;

    private JTextField tfCapacitateMin, tfConsumMax, tfPretMaxCafetiera;

    private JCheckBox cbFiltruPermanent;

    // Vectorii tăi de obiecte 

    private Object[] vs; // Vector pentru espressoare.

    private Object[] vc; // Vector pentru cafetiere.

    public EspressorCafetiera() {

        setTitle("Espressor & Cafetieră");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(900, 600);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(255, 230, 230));
 
        initData();      // Cu ajutorul ei, se inițializează vectorii vs și vc.

        initTopPanel();  // Se creează butoane Espressoare / Cafetiere + selecție filtrare.

        initCenterPanel(); // Se creează panou criterii + tabel.
 
        setVisible(true);

    }


    private void initData() {

    vs = new Object[10];

    vc = new Object[10];
 
    // Espressoare:

    vs[0] = new Espressor("Philips", "LatteGo 5400", 2899.99, 1500, true, 15.0, true, 1800, "negru", true);

    vs[1] = new Espressor("DeLonghi", "Magnifica S", 1999.00, 1450, true, 15.0, true, 1600, "argintiu", true);

    vs[2] = new Espressor("Krups", "Evidence Plus", 2499.50, 1400, false, 16.0, true, 2200, "negru", true);

    vs[3] = new Espressor("Bosch", "VeroCup 300", 1799.90, 1300, false, 15.0, false, 1200, "alb", false);

    vs[4] = new Espressor("Jura", "E6 Platinum", 3999.99, 1450, true, 15.0, true, 1900, "gri", true);

    vs[5] = new Espressor("Saeco", "Xelsis Deluxe", 4499.00, 1600, true, 19.0, true, 2500, "negru", true);

    vs[6] = new Espressor("Gaggia", "Classic Pro", 1599.00, 1350, false, 15.0, false, 2200, "inox", false);

    vs[7] = new Espressor("Beko", "Barista Express", 999.00, 1200, false, 9.0, false, 1000, "negru", false);

    vs[8] = new Espressor("Tefal", "Arabica Pro", 1299.50, 1400, true, 15.0, true, 1500, "negru", true);

    vs[9] = new Espressor("Siemens", "EQ.6 Plus", 3599.00, 1500, true, 15.0, true, 1800, "inox", true);
 
    // Cafetiere:

    vc[0] = new Cafetiera("DeLonghi", "AromaPlus 1200", 349.99, 900, true, 1.25, true, true, "permanent", 7);

    vc[1] = new Cafetiera("Philips", "DailyBrew 1000", 249.50, 800, false, 1.0, true, false, "hartie", 10);

    vc[2] = new Cafetiera("Krups", "CafeJoy Mini", 199.00, 700, false, 0.9, false, false, "permanent", 12);

    vc[3] = new Cafetiera("Bosch", "EasyCoffee 500", 219.90, 650, false, 1.2, false, true, "hartie", 9);

    vc[4] = new Cafetiera("Tefal", "MorningUp 800", 189.99, 600, false, 0.8, false, false, "hartie", 11);

    vc[5] = new Cafetiera("Electrolux", "ProBrew XL", 379.90, 850, true, 1.5, true, true, "permanent", 6);

    vc[6] = new Cafetiera("Heinner", "CaffeMini 450", 149.99, 500, false, 0.6, false, false, "hartie", 14);

    vc[7] = new Cafetiera("Beko", "HotCup 1100", 229.90, 750, false, 1.1, true, false, "permanent", 8);

    vc[8] = new Cafetiera("Gorenje", "CoffeeTime", 199.00, 550, false, 1.3, false, true, "hartie", 10);

    vc[9] = new Cafetiera("Sharp", "CoffeeX Pro", 299.99, 800, true, 1.4, true, true, "permanent", 5);

}

    private void initTopPanel() {

    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
 
    JLabel lblTip = new JLabel(" Bună dimineața! Cu ce vrei să lucrezi astăzi? ");

    lblTip.setForeground(new Color(120, 0, 0));

    rbEspressor = new JRadioButton("Espressoare");

    rbCafetiera = new JRadioButton("Cafetiere");

    ButtonGroup group = new ButtonGroup();

    group.add(rbEspressor);

    group.add(rbCafetiera);

    topPanel.setBackground(new Color(255, 200, 200));

    rbEspressor.setForeground(new Color(120, 0, 0));

    rbCafetiera.setForeground(new Color(120, 0, 0));
 
 
    // Combo pentru tip filtrare

    comboFiltrare = new JComboBox<>();

    comboFiltrare.setPreferredSize(new Dimension(260, 25));

    comboFiltrare.setForeground(new Color(120, 0, 0));

    comboFiltrare.setBackground(new Color(255, 240, 240));
 
 
    // Când selectezi Espressor:

    rbEspressor.addActionListener(e -> {

        comboFiltrare.removeAllItems();

        comboFiltrare.addItem("Presiune minimă + preț maxim");

        comboFiltrare.addItem("Culoare + consum minim");

    });
 
    // Când selectezi Cafetieră:

    rbCafetiera.addActionListener(e -> {

        comboFiltrare.removeAllItems();

        comboFiltrare.addItem("Capacitate + filtru permanent");

        comboFiltrare.addItem("Consum maxim + preț maxim");

    });
 
    topPanel.add(lblTip);

    topPanel.add(rbEspressor);

    topPanel.add(rbCafetiera);

    JLabel lblTipFiltrare = new JLabel("Tip filtrare:");

    lblTipFiltrare.setForeground(new Color(120, 0, 0));  // roșu închis

    topPanel.add(lblTipFiltrare);

    lblTipFiltrare.setFont(lblTipFiltrare.getFont().deriveFont(Font.BOLD));
 
 
    topPanel.add(comboFiltrare);
 
    add(topPanel, BorderLayout.NORTH);

}
 
    private void initCenterPanel() {

    JPanel centerPanel = new JPanel(new BorderLayout());
 
    // Panel pentru criterii

    panelCriterii = new JPanel();

    panelCriterii.setLayout(new FlowLayout(FlowLayout.LEFT));
 
    JButton btnAplicare = new JButton("Aplică filtrul");

    btnAplicare.addActionListener(e -> aplicaFiltrul());
 
    // Construim JTable

    tableModel = new DefaultTableModel();

    table = new JTable(tableModel);

    table.setBackground(new Color(255, 230, 230));

    table.setForeground(new Color(120, 0, 0));

    table.setSelectionBackground(new Color(255, 150, 150));

    table.setSelectionForeground(Color.WHITE);
 
    table.getTableHeader().setBackground(new Color(255, 150, 150));

    table.getTableHeader().setForeground(Color.WHITE);

    JScrollPane scroll = new JScrollPane(table);
 
    // La schimbarea selecției de filtrare, reconstruim panoul de criterii

    comboFiltrare.addActionListener(e -> actualizeazaCriterii());
 
    centerPanel.add(panelCriterii, BorderLayout.NORTH);

    centerPanel.add(btnAplicare, BorderLayout.CENTER);

    centerPanel.add(scroll, BorderLayout.SOUTH);
 
    add(centerPanel, BorderLayout.CENTER);

    btnAplicare.setBackground(new Color(255, 150, 150));

    btnAplicare.setForeground(Color.WHITE);

    btnAplicare.setFocusPainted(false);

    btnAplicare.setBorder(BorderFactory.createLineBorder(new Color(120, 0, 0), 2));
 
}
 
private void actualizeazaCriterii() {

    panelCriterii.removeAll();
 
    String selectie = (String) comboFiltrare.getSelectedItem();

    if (selectie == null) {

        panelCriterii.revalidate();

        panelCriterii.repaint();

        return;

    }
 
    // Curățăm câmpurile

    tfPresiuneMin = new JTextField(5);

    tfPretMax = new JTextField(5);

    tfCuloare = new JTextField(8);

    tfConsumMin = new JTextField(5);
 
    tfCapacitateMin = new JTextField(5);

    tfConsumMax = new JTextField(5);

    tfPretMaxCafetiera = new JTextField(5);

    cbFiltruPermanent = new JCheckBox("Filtru permanent");
 
    if (rbEspressor.isSelected()) {

        if (selectie.startsWith("Presiune")) {

            JLabel lblPresiune = new JLabel("Presiune minimă (bar): ");

            lblPresiune.setForeground(new Color(120, 0, 0));  

            panelCriterii.add(lblPresiune);

            tfPresiuneMin = new JTextField(5);

            tfPresiuneMin.setBackground(new Color(255, 240, 240)); 

            tfPresiuneMin.setForeground(new Color(120, 0, 0));      

            tfPresiuneMin.setCaretColor(new Color(120, 0, 0));      

            panelCriterii.add(tfPresiuneMin);

            JLabel lblPretMax = new JLabel("Preț maxim: ");

            lblPretMax.setForeground(new Color(120, 0, 0));   

            panelCriterii.add(lblPretMax);

            tfPretMax = new JTextField(5);

            tfPretMax.setBackground(new Color(255, 240, 240));

            tfPretMax.setForeground(new Color(120, 0, 0));

            tfPretMax.setCaretColor(new Color(120, 0, 0));

            panelCriterii.add(tfPretMax);

     } else {

            JLabel lblCuloare = new JLabel("Culoare: ");

            lblCuloare.setForeground(new Color(120, 0, 0));   

            panelCriterii.add(lblCuloare);
 
            tfCuloare = new JTextField(8);

            tfCuloare.setBackground(new Color(255, 240, 240));

            tfCuloare.setForeground(new Color(120, 0, 0));

            tfCuloare.setCaretColor(new Color(120, 0, 0));

            panelCriterii.add(tfCuloare);

            JLabel lblConsum = new JLabel("Consum minim (W): ");

            lblConsum.setForeground(new Color(120, 0, 0));   

            panelCriterii.add(lblConsum);
 
            tfConsumMin = new JTextField(5);

            tfConsumMin.setBackground(new Color(255, 240, 240));

            tfConsumMin.setForeground(new Color(120, 0, 0));

            tfConsumMin.setCaretColor(new Color(120, 0, 0));

            panelCriterii.add(tfConsumMin);

        }

    } else if (rbCafetiera.isSelected()) {

        if (selectie.startsWith("Capacitate")) {

            JLabel lblCapacitate = new JLabel("Capacitate minimă (L): ");

            lblCapacitate.setForeground(new Color(120, 0, 0));   

            panelCriterii.add(lblCapacitate);
 
            tfCapacitateMin = new JTextField(5);

            tfCapacitateMin.setBackground(new Color(255, 240, 240)); 

            tfCapacitateMin.setForeground(new Color(120, 0, 0));      

            tfCapacitateMin.setCaretColor(new Color(120, 0, 0));      

            panelCriterii.add(tfCapacitateMin);
 
            cbFiltruPermanent = new JCheckBox("Filtru permanent");

            cbFiltruPermanent.setForeground(new Color(120, 0, 0));    

            cbFiltruPermanent.setBackground(new Color(255, 230, 230)); 

            panelCriterii.add(cbFiltruPermanent);

        } else {

            JLabel lblConsumMax = new JLabel("Consum maxim (W): ");

            lblConsumMax.setForeground(new Color(120, 0, 0));   

            panelCriterii.add(lblConsumMax);
 
            tfConsumMax = new JTextField(5);

            tfConsumMax.setBackground(new Color(255, 240, 240)); 

            tfConsumMax.setForeground(new Color(120, 0, 0));      

            tfConsumMax.setCaretColor(new Color(120, 0, 0));      

            panelCriterii.add(tfConsumMax);
 
            JLabel lblPretMaxC = new JLabel("Preț maxim: ");

            lblPretMaxC.setForeground(new Color(120, 0, 0));     

            panelCriterii.add(lblPretMaxC);
 
            tfPretMaxCafetiera = new JTextField(5);

            tfPretMaxCafetiera.setBackground(new Color(255, 240, 240)); 

            tfPretMaxCafetiera.setForeground(new Color(120, 0, 0));

            tfPretMaxCafetiera.setCaretColor(new Color(120, 0, 0));

            panelCriterii.add(tfPretMaxCafetiera);

        }

    }
 
    panelCriterii.revalidate();

    panelCriterii.repaint();

    panelCriterii.setBackground(new Color(255, 230, 230));

    tfPresiuneMin.setBackground(new Color(255, 240, 240));

    tfPresiuneMin.setForeground(new Color(120, 0, 0));

    tfPresiuneMin.setCaretColor(new Color(120, 0, 0));
 
}
 
    private void aplicaFiltrul() {

    String selectie = (String) comboFiltrare.getSelectedItem();

    if (selectie == null) {

        JOptionPane.showMessageDialog(this, "Te rog alege tipul de filtrare.");

        return;

    }
 
    if (rbEspressor.isSelected()) {

        if (selectie.startsWith("Presiune")) {

            filtreazaEspressoare_PresiunePret_GUI();

        } else {

            filtreazaEspressoare_CuloareConsum_GUI();

        }

    } else if (rbCafetiera.isSelected()) {

        if (selectie.startsWith("Capacitate")) {

            filtreazaCafetiere_CapacitateFiltru_GUI();

        } else {

            filtreazaCafetiere_ConsumPret_GUI();

        }

    } else {

        JOptionPane.showMessageDialog(this, "Te rog alege Espressoare sau Cafetiere.");

    }

}
 
// Metodele de filtrare pentru Espressoare:

    // După PRESIUNE MINIMĂ și PREȚ MAXIM:

    private void filtreazaEspressoare_PresiunePret_GUI() {

    try {

        double presiuneMin = Double.parseDouble(tfPresiuneMin.getText());

        double pretMax = Double.parseDouble(tfPretMax.getText());
 
        tableModel.setColumnIdentifiers(new Object[]{

                "Marca", "Model", "Presiune (bar)", "Preț", "Consum (W)", "Culoare"

        });

        tableModel.setRowCount(0);
 
        for (Object obj : vs) {

            if (obj instanceof Espressor e) {

                if (e.getPresiuneBar() >= presiuneMin && e.getPret() <= pretMax) {

                    tableModel.addRow(new Object[]{

                            e.getMarca(), e.getModel(), e.getPresiuneBar(),

                            e.getPret(), e.getConsum(), e.getCuloare()

                    });

                }

            }

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Te rog introdu valori numerice corecte.");

    }

}
 
    // După CULOARE și CONSUM MINIM:

    private void filtreazaEspressoare_CuloareConsum_GUI() {

    try {

        String culoare = tfCuloare.getText().trim();

        int consumMin = Integer.parseInt(tfConsumMin.getText());
 
        tableModel.setColumnIdentifiers(new Object[]{

                "Marca", "Model", "Culoare", "Consum (W)", "Presiune (bar)", "Preț"

        });

        tableModel.setRowCount(0);
 
        for (Object obj : vs) {

            if (obj instanceof Espressor e) {

                if (e.getCuloare().equalsIgnoreCase(culoare) &&

                    e.getConsum() >= consumMin) {
 
                    tableModel.addRow(new Object[]{

                            e.getMarca(), e.getModel(), e.getCuloare(),

                            e.getConsum(), e.getPresiuneBar(), e.getPret()

                    });

                }

            }

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Valorile introduse nu sunt valide.");

    }

}
 
// Metodele de filtrare pentru Cafetiere:

    // După CAPACITATE MINIMĂ și FILTRU PERMANENT/HÂRTIE:

    private void filtreazaCafetiere_CapacitateFiltru_GUI() {

    try {

        double capacitateMin = Double.parseDouble(tfCapacitateMin.getText());

        boolean vreaPermanent = cbFiltruPermanent.isSelected();
 
        tableModel.setColumnIdentifiers(new Object[]{

                "Marca", "Model", "Capacitate (L)", "Tip filtru", "Consum (W)", "Preț"

        });

        tableModel.setRowCount(0);
 
        for (Object obj : vc) {

            if (obj instanceof Cafetiera c) {
 
                boolean arePermanent = c.getTipFiltru().equalsIgnoreCase("permanent");
 
                if (c.getCapacitateCarafaL() >= capacitateMin &&

                    (arePermanent == vreaPermanent)) {
 
                    tableModel.addRow(new Object[]{

                            c.getMarca(), c.getModel(), c.getCapacitateCarafaL(),

                            c.getTipFiltru(), c.getConsum(), c.getPret()

                    });

                }

            }

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Valorile introduse nu sunt valide.");

    }

}
 
    // După CONSUM MAXIM și PREȚ MAXIM:

    private void filtreazaCafetiere_ConsumPret_GUI() {

    try {

        int consumMax = Integer.parseInt(tfConsumMax.getText());

        double pretMax = Double.parseDouble(tfPretMaxCafetiera.getText());
 
        tableModel.setColumnIdentifiers(new Object[]{

                "Marca", "Model", "Consum (W)", "Preț", "Tip filtru", "Capacitate (L)"

        });

        tableModel.setRowCount(0);
 
        for (Object obj : vc) {

            if (obj instanceof Cafetiera c) {

                if (c.getConsum() <= consumMax && c.getPret() <= pretMax) {
 
                    tableModel.addRow(new Object[]{

                            c.getMarca(), c.getModel(), c.getConsum(),

                            c.getPret(), c.getTipFiltru(), c.getCapacitateCarafaL()

                    });

                }

            }

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this, "Te rog introdu valori numerice corecte.");

    }

}
 
    

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new EspressorCafetiera());

    }

}

 
