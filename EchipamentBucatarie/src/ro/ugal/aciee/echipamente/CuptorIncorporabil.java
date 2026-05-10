/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;

/**
 *
 * @author Profesor
 */
public class CuptorIncorporabil extends EchipamentBucatarie {
    private String tipIncalzire;     // ex: convectie, static, mixt
    private int numarTavi;           // câte tăvi se pot introduce
    private double inaltimeCm;       // înălțimea cuptorului
    private boolean areTimerSonor;   // dacă semnalizează sfârșitul programului
    private String materialUsa;      // sticlă, inox etc.
 
    
    public String getTipIncalzire() {
    return tipIncalzire;
    }
 
    public int getNumarTavi() {
        return numarTavi;
    }
 
    public boolean isAreTimerSonor() {
        return areTimerSonor;
    }

    public String getMaterialUsa() {
        return materialUsa;
    }
 
    public double getInaltimeCm() {
        return inaltimeCm;
    }
    
 
    // Constructor fără argumente:
    public CuptorIncorporabil() {
        this.tipIncalzire = "";
        this.numarTavi = 0;
        this.inaltimeCm = 0.0;
        this.areTimerSonor = false;
        this.materialUsa = "";
    }
 
  public CuptorIncorporabil(String marca, String model, double pret, int consum, boolean garantieExtinsa, String tipIncalzire, int numarTavi, double inaltimeCm, boolean areTimerSonor, String materialUsa) {
      super(marca,model,pret,consum,garantieExtinsa);
        this.tipIncalzire = tipIncalzire;
        this.numarTavi = numarTavi;
        this.inaltimeCm = inaltimeCm;
        this.areTimerSonor = areTimerSonor;
        this.materialUsa = materialUsa;
    }
 
    // Constructor de copiere:
    public CuptorIncorporabil(CuptorIncorporabil altul) {
        this.tipIncalzire = altul.tipIncalzire;
        this.numarTavi = altul.numarTavi;
        this.inaltimeCm = altul.inaltimeCm;
        this.areTimerSonor = altul.areTimerSonor;
        this.materialUsa = altul.materialUsa;
    }
 
    // Suprascriere toString()
    @Override
    public String toString() {
        return "Cuptor incorporabil:" +
               "\nTip încălzire: " + tipIncalzire +
               "\nNumăr tăvi: " + numarTavi +
               "\nÎnălțime: " + inaltimeCm + " cm" +
               "\nTimer sonor: " + (areTimerSonor ? "Da" : "Nu") +
               "\nMaterial ușă: " + materialUsa;
    }
    
    public static void afiseazaConvectieMin3Tavi(Object[] cuptoareIncorporabile) {
        System.out.println("=== Cuptoare incorporabile cu convectie si minim 3 tavi ===");
 
        for (int i = 0; i < cuptoareIncorporabile.length; i++) {
            CuptorIncorporabil c = (CuptorIncorporabil) cuptoareIncorporabile[i];
 
            if (c.getTipIncalzire().equalsIgnoreCase("convectie") && c.getNumarTavi() >= 3) {
                System.out.println(c);
                System.out.println("-------------------");
            }
        }
    }
    public static void afiseazaTimerSiSticla(Object[] cuptoareIncorporabile) {
        System.out.println("=== Cuptoare incorporabile cu timer sonor si usa din sticla ===");
 
        for (int i = 0; i < cuptoareIncorporabile.length; i++) {
            CuptorIncorporabil c = (CuptorIncorporabil) cuptoareIncorporabile[i];
 
            if (c.isAreTimerSonor() && c.getMaterialUsa().equalsIgnoreCase("sticla")) {
                System.out.println(c);
                System.out.println("-------------------");
            }
        }
    }
}

