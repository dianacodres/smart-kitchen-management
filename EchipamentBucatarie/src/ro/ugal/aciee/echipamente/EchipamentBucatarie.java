/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author dianacodres
 */
//public abstract class EchipamentBucatarie{
public class EchipamentBucatarie extends AparatElectrocasnic {

    private String marca;
    private String model;
    protected double pret;
    private int consum; // putere electrica in wati
    private boolean garantieExtinsa; // true sau false
    
    
    //getteri pt metode
    public int getConsum() {
         return this.consum;
    }
    public double getPret() {
        return this.pret;
    }
    public boolean isGarantieExtinsa(){
        return garantieExtinsa;
    }
   
    // Constructor fara argumente
    public EchipamentBucatarie() {
        this.marca = "";
        this.model = "";
        this.pret = 0.0;
        this.consum = 0;
        this.garantieExtinsa = false;
    }

    // Constructor cu toate argumentele 
    public EchipamentBucatarie(String marca, String model, double pret, int consum, boolean garantieExtinsa) {
        this.marca =  marca;
        this.model = model;
        this.pret = pret;
        this.consum = consum;
        this.garantieExtinsa= garantieExtinsa;
    }

    // Constructor de copiere
    public EchipamentBucatarie(EchipamentBucatarie e) {
        this.marca = e. marca;
        this.model = e.model;
        this.pret = e.pret;
        this.consum= e.consum;
        this.garantieExtinsa = e.garantieExtinsa;
    }

    
    // metoda toString()
    @Override
    public String toString() {
        return "EchipamentBucatarie (" +
                "marca='" +  marca + '\'' +
                ", model='" + model + '\'' +
                ", pret=" + pret +
                ", consum= " + consum +
                ", garantieExtinsa=" + garantieExtinsa + '\'' +
                ')';
    }
    
    // Implementarea metodei abstracte
   @Override
    public double calculeazaGarantieExtinsa() 
    {
        double cost = pret * 0.10;  // 10% din prețul de bază
        return cost;}

  public String getMarca() {
    return marca;
}

    public String getModel() {
    return model;
}
}
