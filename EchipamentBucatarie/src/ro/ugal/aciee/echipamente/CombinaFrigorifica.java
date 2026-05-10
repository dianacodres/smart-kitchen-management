/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class CombinaFrigorifica extends EchipamentBucatarie {
    
    private double volumTotalLitri;           
    private double volumCongelatorLitri;      
    private boolean areNoFrost;               
    private int autonomieFaraCurentOre;       
    private String tipControl;                
    
        public double getVolumTotalLitri() {
        return this.volumTotalLitri;
    }

    public double getVolumCongelatorLitri() {
        return this.volumCongelatorLitri;
    }
     public String getTipControl() {
        return this.tipControl;
    }
     public boolean isAreNoFrost() {
        return this.areNoFrost;
    }

    public int getAutonomieFaraCurentOre() {
        return this.autonomieFaraCurentOre;
    }
    
    // Constructor fără argumente:
    public CombinaFrigorifica() {
        super(); // apelare constructor gol din EchipamentBucatarie.
        this.volumTotalLitri = 0.0;
        this.volumCongelatorLitri = 0.0;
        this.areNoFrost = false;
        this.autonomieFaraCurentOre = 0;
        this.tipControl = "necunoscut";
    }
    
    // Constructor cu toate argumentele:
    public CombinaFrigorifica(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                              double volumTotalLitri, double volumCongelatorLitri,
                              boolean areNoFrost, int autonomieFaraCurentOre, String tipControl) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.volumTotalLitri = volumTotalLitri;
        this.volumCongelatorLitri = volumCongelatorLitri;
        this.areNoFrost = areNoFrost;
        this.autonomieFaraCurentOre = autonomieFaraCurentOre;
        this.tipControl = tipControl;
    }
    
    // Constructor de copiere:
    public CombinaFrigorifica(CombinaFrigorifica c) {
        super(c);
        this.volumTotalLitri = c.volumTotalLitri;
        this.volumCongelatorLitri = c.volumCongelatorLitri;
        this.areNoFrost = c.areNoFrost;
        this.autonomieFaraCurentOre = c.autonomieFaraCurentOre;
        this.tipControl = c.tipControl;
    }
    
    // Metodă de afișare toString():
    @Override
    public String toString() {
        return "Combina frigorifică:\n"
            + super.toString() + "\n"
            + " - Volum total: " + volumTotalLitri + " litri\n"
            + " - Volum congelator: " + volumCongelatorLitri + " litri\n"
            + " - Sistem No Frost: " + (areNoFrost ? "Da" : "Nu") + "\n"
            + " - Autonomie fără curent: " + autonomieFaraCurentOre + " ore\n"
            + " - Tip control: " + tipControl + "\n";
    }
}
