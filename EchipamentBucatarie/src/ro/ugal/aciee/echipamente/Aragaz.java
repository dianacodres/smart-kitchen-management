/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author dianacodres
 */
public class Aragaz extends EchipamentBucatarie {
    
    private int tempMax; //temp maxima la care ajunge
    private String tipCuptor; // gaz sau electric
    private String material;  // inox, sticla
    private boolean areCuptor; 
    private boolean areTimer;
    
    //getteri pt metode - Aragaz
    public String getTipCuptor() {
        return tipCuptor;
     }
    public int getTempMax() {
        return tempMax;
    }
    public boolean isAreTimer() {
         return areTimer;
    }

    
    // Constructor fara argumente 
    public Aragaz() {
        super(); //apelare constructor gol din EchipamentBucatarie
        this.tempMax = 0;
        this.areCuptor = false;
        this.tipCuptor = " ";
        this.material = " ";
        this.areTimer = false;
    }

    // Constructor cu toate argumentele 
    public Aragaz(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                  int tempMax, boolean areCuptor, String tipCuptor, String material, boolean areTimer) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.tempMax = tempMax;
        this.areCuptor = areCuptor;
        this.tipCuptor = tipCuptor;
        this.material = material;
        this.areTimer= areTimer;
    }

    // Constructor de copiere 
    public Aragaz(Aragaz a) {
        super(a);
        this.tempMax = a.tempMax;
        this.areCuptor = a.areCuptor;
        this.tipCuptor = a.tipCuptor;
        this.material = a.material;
        this.areTimer = a.areTimer;
    }

    
        @Override
    public double calculeazaGarantieExtinsa() {
        double extra = areCuptor ? 0.15 : 0.12; // cuptor = 15%, fără = 12%
        return pret * extra;}
    
    // metoda toString() 
    @Override
    public String toString() {
        return "Aragaz (" +
                super.toString() +
                ", tipCuptor='" + tipCuptor + '\'' +
                ", areCuptor='" + areCuptor +
                ", tempMax='" + tempMax  + '\'' +
                ", material='" + material + '\'' +
                ", are Timer='" + areTimer+ '\''+
                ')';
    }
}
