/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class LadaFrigorifica extends EchipamentBucatarie {
 
    private int capacitateLitri;
    private boolean areRotiTransport;
    private String tipDeschidere; // De exemplu, vertical sau orizontal.
    private boolean functieCongelareRapida;
 
    public int getCapacitateLitri() { 
        return capacitateLitri; 
    }
    public boolean isAreRotiTransport() { 
        return areRotiTransport;
    }
    public boolean isFunctieCongelareRapida() { 
        return functieCongelareRapida; 
    }
    public String getTipDeschidere() { 
        return tipDeschidere; 
    }
    
    // Constructor fără argumente:
    public LadaFrigorifica() {
        super(); // apelare constructor gol din EchipamentBucatarie.
        this.capacitateLitri = 0;
        this.areRotiTransport = false;
        this.tipDeschidere = " ";
        this.functieCongelareRapida = false;
    }
 
    // Constructor cu toate argumentele:
    public LadaFrigorifica(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                           int capacitateLitri, boolean areRotiTransport, String tipDeschidere, boolean functieCongelareRapida) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.capacitateLitri = capacitateLitri;
        this.areRotiTransport = areRotiTransport;
        this.tipDeschidere = tipDeschidere;
        this.functieCongelareRapida = functieCongelareRapida;
    }
 
    // Constructor de copiere:
    public LadaFrigorifica(LadaFrigorifica l) {
        super(l);
        this.capacitateLitri = l.capacitateLitri;
        this.areRotiTransport = l.areRotiTransport;
        this.tipDeschidere = l.tipDeschidere;
        this.functieCongelareRapida = l.functieCongelareRapida;
    }
 
    // Metodă de afișare toString():
    @Override
    public String toString() {
        return "Ladă Frigorifică:\n"
                + super.toString() + "\n"
                + " - Capacitate: " + capacitateLitri + " litri\n"
                + " - Are roți pentru transport: " + (areRotiTransport ? "Da" : "Nu") + "\n"
                + " - Tip deschidere: " + tipDeschidere + "\n"
                + " - Funcție de congelare rapidă: " + (functieCongelareRapida ? "Activată" : "Dezactivată") + "\n";
    }
}
