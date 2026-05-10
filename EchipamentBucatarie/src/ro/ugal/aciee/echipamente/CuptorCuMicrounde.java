/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class CuptorCuMicrounde extends EchipamentBucatarie {
    private String tipDeschidere;   // ex: laterală, verticală
    private int nivelPutere;        // de la 1 la 10
    private double timpMaximMinute; // timp maxim de funcționare
    private boolean areIluminare;   // dacă se aprinde în interior
    private String tipControl;      // mecanic, digital
 
    public String getTipDeschidere() { 
        return tipDeschidere; 
    }
    public int getNivelPutere() { 
        return nivelPutere; 
    }
    public double getTimpMaximMinute() { 
        return timpMaximMinute;
    }
    public boolean isAreIluminare() { 
        return areIluminare; 
    }
    public String getTipControl() { 
        return tipControl; 
    }
    
    // Constructor fără argumente
    public CuptorCuMicrounde() {
        this.tipDeschidere = "";
        this.nivelPutere = 0;
        this.timpMaximMinute = 0.0;
        this.areIluminare = false;
        this.tipControl = "";
    }
 
    // Constructor cu toate argumentele
    public CuptorCuMicrounde(String marca, String model, double pret, int consum, boolean garantieExtinsa, String tipDeschidere, int nivelPutere, double timpMaximMinute, boolean areIluminare, String tipControl) {
    super(marca,model,pret,consum,garantieExtinsa);        
        this.tipDeschidere = tipDeschidere;
        this.nivelPutere = nivelPutere;
        this.timpMaximMinute = timpMaximMinute;
        this.areIluminare = areIluminare;
        this.tipControl = tipControl;
    }
 
    // Constructor de copiere
    public CuptorCuMicrounde(CuptorCuMicrounde altul) {
        this.tipDeschidere = altul.tipDeschidere;
        this.nivelPutere = altul.nivelPutere;
        this.timpMaximMinute = altul.timpMaximMinute;
        this.areIluminare = altul.areIluminare;
        this.tipControl = altul.tipControl;
    }
 
    // Suprascriere toString()
    @Override
    public String toString() {
        return "Cuptor cu microunde:" +
               "\nTip deschidere: " + tipDeschidere +
               "\nNivel putere: " + nivelPutere +
               "\nTimp maxim: " + timpMaximMinute + " minute" +
               "\nIluminare interioară: " + (areIluminare ? "Da" : "Nu") +
               "\nTip control: " + tipControl;
    }
}
