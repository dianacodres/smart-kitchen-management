/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class Espressor extends EchipamentBucatarie {
    
    private double presiuneBar; 
    private boolean areRasnita; 
    private int capacitateRezervor; 
    private String culoare; 
    private boolean functieSpumareLapte;
    
    public double getPresiuneBar() {
        return presiuneBar;
    }
    public String getCuloare() {
        return culoare;
    }
    
    // Constructor fără argumente:
    public Espressor() {
        super(); // apelare constructor gol din EchipamentBucatarie. 
        this.presiuneBar = 0.0; 
        this.areRasnita = false; 
        this.capacitateRezervor = 0; 
        this.culoare = " "; 
        this.functieSpumareLapte = false;
    }
    
    // Constructor cu toate argumentele:
    public Espressor ( String marca, String model, double pret, int consum, boolean garantieExtinsa, 
            double presiuneBar, boolean areRasnita, int capacitateRezervor, String culoare, boolean functieSpumareLapte) {
        super(marca, model, pret, consum, garantieExtinsa); 
        this.presiuneBar = presiuneBar; 
        this.areRasnita = areRasnita; 
        this.capacitateRezervor = capacitateRezervor; 
        this.culoare = culoare; 
        this.functieSpumareLapte = functieSpumareLapte;
    }
    
    // Constructor de copiere: 
    public Espressor (Espressor s) { 
        super(s); 
        this.presiuneBar = s.presiuneBar; 
        this.areRasnita = s.areRasnita; 
        this.capacitateRezervor = s.capacitateRezervor; 
        this.culoare = s.culoare; 
        this.functieSpumareLapte = s.functieSpumareLapte; 
    }
    
    // Metodă de afișare toString(): 
    @Override 
    public String toString() {
        return"Espressor:\n" 
                + super.toString() + "\n" 
                + " - Presiune pompă: " + presiuneBar + " bar\n" 
                + " - Râșniță integrată: " + (areRasnita ? "Da" : "Nu") + "\n" 
                + " - Capacitate rezervor: " + capacitateRezervor + " ml\n" 
                + " - Culoare: " + culoare + "\n" 
                + " - Funcție spumare lapte: " + (functieSpumareLapte ? "Da" : "Nu") + "\n";
    }

    String isAreRasnita() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getCapacitateRezervor() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String isFunctieSpumareLapte() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
