/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class Cafetiera extends EchipamentBucatarie {
    
    private double capacitateCarafaL; 
    private boolean arePlitaIncalzire; 
    private boolean programabila; 
    private String tipFiltru; 
    private int frecventaCuratareZile; // La câte zile este recomandată curățarea, pentru funcționare optimă.
    
    
    public double getCapacitateCarafaL() {
        return capacitateCarafaL;
    }
    public String getTipFiltru() {
        return this.tipFiltru;
    }
    
    // Constructor fără argumente:
    public Cafetiera() {
        super(); // apelare constructor gol din EchipamentBucatarie.
        this.capacitateCarafaL = 0.0; 
        this.arePlitaIncalzire = false; 
        this.programabila = false; 
        this.tipFiltru = " "; 
        this.frecventaCuratareZile = 0;
    }
    
    // Constructor cu toate argumentele:
    public Cafetiera ( String marca, String model, double pret, int consum, boolean garantieExtinsa, 
            double capacitateCarafaL, boolean arePlitaIncalzire, boolean programabila, String tipFiltru, int frecventaCuratareZile) {
        super(marca, model, pret, consum, garantieExtinsa); 
        this.capacitateCarafaL = capacitateCarafaL; 
        this.arePlitaIncalzire = arePlitaIncalzire; 
        this.programabila = programabila; 
        this.tipFiltru = tipFiltru; 
        this.frecventaCuratareZile = frecventaCuratareZile;
    }
    
    // Constructor de copiere:
    public Cafetiera (Cafetiera c) {
        super(c); 
        this.capacitateCarafaL = c.capacitateCarafaL; 
        this.arePlitaIncalzire = c.arePlitaIncalzire; 
        this.programabila = c.programabila; 
        this.tipFiltru = c.tipFiltru; 
        this.frecventaCuratareZile = c.frecventaCuratareZile;
    }
    
    // Metodă de afișare toString():
    @Override 
    public String toString() {
        return "Cafetiera:\n" 
                + super.toString() + "\n" 
                + " - Capacitate carafă: " + capacitateCarafaL + " L\n" 
                + " - Plită de încălzire: " + (arePlitaIncalzire ? "Da" : "Nu") + "\n" 
                + " - Programabilă: " + (programabila ? "Da" : "Nu") + "\n" 
                + " - Tip filtru: " + tipFiltru + "\n"
                + " - De câte ori trebuie curățată cafetiera pentru o funcționare optimă: o dată la " + frecventaCuratareZile + " zile\n";
    }

    String isArePlitaIncalzire() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String isProgramabila() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getFrecventaCuratareZile() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
