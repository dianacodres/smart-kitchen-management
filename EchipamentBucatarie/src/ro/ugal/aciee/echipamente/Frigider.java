/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class Frigider extends EchipamentBucatarie {
    
    private double capacitateLitri;
    private int numarRafturi;
    private boolean areNoFrost;
    private float temperaturaMinima;
    private boolean areDispenserApa; // 

    
    public boolean isAreNoFrost() {
        return this.areNoFrost;
    }
 
    public double getCapacitateLitri() {
        return this.capacitateLitri;
    }
 

    // Constructor fără argumente:
    public Frigider() {
        super(); // apelare constructor gol din EchipamentBucatarie.
        this.capacitateLitri = 0.0;
        this.numarRafturi = 0;
        this.areNoFrost = false;
        this.temperaturaMinima = 0.0f;
        this.areDispenserApa = false;
    }

    // Constructor cu toate argumentele:
    public Frigider(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                    double capacitateLitri, int numarRafturi, boolean areNoFrost,
                    float temperaturaMinima, boolean areDispenserApa) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.capacitateLitri = capacitateLitri;
        this.numarRafturi = numarRafturi;
        this.areNoFrost = areNoFrost;
        this.temperaturaMinima = temperaturaMinima;
        this.areDispenserApa = areDispenserApa;
    }

    // Constructor de copiere:
    public Frigider(Frigider f) {
        super(f);
        this.capacitateLitri = f.capacitateLitri;
        this.numarRafturi = f.numarRafturi;
        this.areNoFrost = f.areNoFrost;
        this.temperaturaMinima = f.temperaturaMinima;
        this.areDispenserApa = f.areDispenserApa;
    }

    // Metodă de afișare toString():
    @Override
    public String toString() {
        return "Frigider:\n"
            + super.toString() + "\n"
            + " - Capacitate: " + capacitateLitri + " litri\n"
            + " - Număr rafturi: " + numarRafturi + "\n"
            + " - Sistem No Frost: " + (areNoFrost ? "Da" : "Nu") + "\n"
            + " - Temperatură minimă: " + temperaturaMinima + " °C\n"
            + " - Dispenser apă: " + (areDispenserApa ? "Da" : "Nu") + "\n";
    }

    public int getNumarRafturi() {
        return this.numarRafturi;
    }
}
