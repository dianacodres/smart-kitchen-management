/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class Congelator extends EchipamentBucatarie {
 
    private double capacitateLitri;
    private int numarCompartimente;
    private boolean sistemNoFrost;
    private double temperaturaMinima;
 
    public double getCapacitateLitri() {
        return capacitateLitri;
    }
 
    public int getNumarCompartimente() {
        return numarCompartimente;
    }
 
    public boolean isSistemNoFrost() {
        return sistemNoFrost;
    }
 
    public double getTemperaturaMinima() {
        return temperaturaMinima;
    }
    
    // Constructor fără argumente:
    public Congelator() {
        super(); // apelare constructor gol din EchipamentBucatarie.
        this.capacitateLitri = 0.0;
        this.numarCompartimente = 0;
        this.sistemNoFrost = false;
        this.temperaturaMinima = 0.0;
    }
 
    // Constructor cu toate argumentele:
    public Congelator(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                      double capacitateLitri, int numarCompartimente, boolean sistemNoFrost,
                      double temperaturaMinima) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.capacitateLitri = capacitateLitri;
        this.numarCompartimente = numarCompartimente;
        this.sistemNoFrost = sistemNoFrost;
        this.temperaturaMinima = temperaturaMinima;
    }
 
    // Constructor de copiere:
    public Congelator(Congelator c) {
        super(c);
        this.capacitateLitri = c.capacitateLitri;
        this.numarCompartimente = c.numarCompartimente;
        this.sistemNoFrost = c.sistemNoFrost;
        this.temperaturaMinima = c.temperaturaMinima;
    }
 
    // Metodă de afișare toString():
    @Override
    public String toString() {
        return "Congelator:\n"
                + super.toString() + "\n"
                + " - Capacitate: " + capacitateLitri + " litri\n"
                + " - Număr compartimente: " + numarCompartimente + "\n"
                + " - Sistem No Frost: " + (sistemNoFrost ? "Da" : "Nu") + "\n"
                + " - Temperatura minimă: " + temperaturaMinima + " °C\n";
    }
}
