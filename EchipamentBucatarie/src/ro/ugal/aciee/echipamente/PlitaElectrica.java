/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author dianacodres
 */
public class PlitaElectrica extends EchipamentBucatarie {
    
    private int nrZone; 
    private String tipPlita; // inductie, electrica, mixta
    private boolean protectieCopii; // sistem de siguranta, supraincalzire
    private String culoare;
    private String tipMontaj;

    
    //getteri pt metode - Plita Electrica
    public String getCuloare() {
        return culoare; 
    }
    public boolean isProtectieCopii() { 
        return protectieCopii; 
    }
    public String getTipPlita() { 
        return tipPlita; 
    }
    public int getNrZone() { 
        return nrZone; 
    }
    
    
    // Constructor fara argumente 
    public PlitaElectrica() {
        super();
        this.nrZone = 0;
        this.tipPlita = " ";
        this.protectieCopii = false;
        this.culoare = " ";
        this.tipMontaj=" ";
    }

    // Constructor cu toate argumentele 
    public PlitaElectrica(String marca, String model, double pret, int consum, boolean garantieExtinsa,
                          int nrZone, String tipPlita, boolean protectieCopii, String culoare, String tipMontaj) {
        super(marca, model, pret, consum, garantieExtinsa);
        this.nrZone = nrZone;
        this.tipPlita = tipPlita;
        this.protectieCopii = protectieCopii;
        this.culoare = culoare;
        this.tipMontaj=tipMontaj;
    }

    // Constructor de copiere 
    public PlitaElectrica(PlitaElectrica p) { //p - instanta a cls 
        super(p);
        this.nrZone = p.nrZone;
        this.tipPlita = p.tipPlita;
        this.protectieCopii = p.protectieCopii;
        this.culoare = p.culoare;
        this.tipMontaj=p.tipMontaj;
    }

         @Override
    public double calculeazaGarantieExtinsa() {
        double factor = protectieCopii ? 0.20 : 0.12;  // protecție = 20%, altfel 12%
        return pret * factor;
    }

    
    // metoda toString()
    @Override
    public String toString() {
        return "PlitaElectrica (" +
                super.toString() +
                ", nrZone=" + nrZone +
                ", tipPlita='" + tipPlita + '\'' +
                ", protectieCopii=" + protectieCopii +
                ", culoare= '" + culoare + '\'' + 
                ", tip montaj= '" + tipMontaj 
                + '\'' +')';
    }
}
