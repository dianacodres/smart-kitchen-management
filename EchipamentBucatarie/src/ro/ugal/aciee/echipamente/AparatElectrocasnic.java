/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author dianacodres
 */
public abstract class AparatElectrocasnic {

    private int numarLuni; //incapsulare
    public int getNumarLuni() {
        return numarLuni;
    }
    public void setNumarLuni(int numarLuni) {
        this.numarLuni = numarLuni;
    }
    // metoda abstracta – fiecare echipament o va implementa in felul lui
    public abstract double calculeazaGarantieExtinsa();
    
}
