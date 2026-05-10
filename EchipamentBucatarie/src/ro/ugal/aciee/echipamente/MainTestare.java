/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author dianacodres
 */
public class MainTestare {

    
    static Object[] vf; //rares
    static Object[] vcf;//rares
    public static void main(String[] args) {
        
                      //=================DIANA==================
       // instante cls baza
       EchipamentBucatarie e1 = new EchipamentBucatarie("Bosch", "HomeBasic", 1200, 200, true);
       EchipamentBucatarie e2 = new EchipamentBucatarie();
       EchipamentBucatarie e3 = new EchipamentBucatarie(e1);
       
       // instante cls derivate Aragaz si Plita Electrica
       Aragaz a1 = new Aragaz("Beko", "FlameX", 2300.0, 250,false,280,false, "gaz","inox", true);
       Aragaz a2 = new Aragaz();
       Aragaz a3 = new Aragaz(a1);
       PlitaElectrica p1 = new PlitaElectrica( "Samsung", "InductaX", 1850.0, 180, true, 4,  "inductie",true, "negru","incorporabila" );
       PlitaElectrica p2 = new PlitaElectrica();
       PlitaElectrica p3 = new PlitaElectrica(p1);
      
       System.out.println("\n-----Instante EchipamentBucatarie:---- \n ");
       System.out.println(e1);
       System.out.println("- Cost extindere garantie: " + e1.calculeazaGarantieExtinsa() + " lei\n");
       System.out.println(e2);
       System.out.println(e3);
       
       System.out.println("\n-------Instante Aragaz:---------- \n ");
       System.out.println(a1);
       System.out.println("- Cost extindere garantie: " + a1.calculeazaGarantieExtinsa() + " lei\n");
       System.out.println(a2);
       System.out.println(a3);
       
       System.out.println("\n-------Instante PlitaElectrica: ------\n ");
       System.out.println(p1);
       System.out.println("- Cost extindere garantie: " + p1.calculeazaGarantieExtinsa() + " lei\n");
       System.out.println(p2);
       System.out.println(p3);
       
    // 1 - lista 10 ob de tip Aragaz
    ArrayList<Object> colectieAragaze = new ArrayList<>();
    String[] branduriAragaz = {"Beko", "Arctic", "Whirlpool", "Electrolux", "Bosch"};
    String[] materiale = {"inox", "sticla neagra"};

        for (int i = 0; i < 10; i++) {
            colectieAragaze.add(new Aragaz( branduriAragaz[i % branduriAragaz.length],  //  marca
                    "seria " + (2019 + i),  // model
                    1500.5 + i * 100,   // marim pretul cu fiecare ob
                    240 + i * 2,     // consum 
                    (i % 2 == 0),    // garantie extinsa: da/nu
                    250 + i * 5,     // temperatura maxima
                    (i % 3 == 0),      // are cuptor?
                    (i % 2 == 0 ? "gaz" : "electric"),   // tip cuptor
                    materiale[i % materiale.length],     // material
                    (i % 2 == 1) ));                 // are timer
            
        }
        
        // afisare - colectie Aragaze
        System.out.println("\n---- Colectie de Aragaze:-------\n");
        for (Object obj : colectieAragaze) {
            Aragaz a = (Aragaz) obj; //de la obj la aragaz pt apel
            System.out.println(a); 
            System.out.println("- Cost extindere garantie: " +
                    a.calculeazaGarantieExtinsa() + " lei\n");
        }
        
    // 2 - lista 10 ob de tip Plita Electrica
    ArrayList<Object> colectiePlite = new ArrayList<>();
    String[] branduriPlite = {"Samsung", "Bosch", "Electrolux", "Whirlpool", "Gorenje"};
    String[] culori = {"negru", "alb", "gri"};

        for (int i = 0; i < 10; i++) {
            colectiePlite.add(new PlitaElectrica( branduriPlite[i % branduriPlite.length],
                    "seria " + (100 + i),   // model 
                    1100.5 + i * 90,         // pret
                    170 + i * 2,         // consum
                    (i % 2 == 1),       // garantie extinsă
                    4,                 // nr zone
                    (i % 2 == 0 ? "inductie" : "mixta"),
                    (i % 3 == 0),        // protectie copii
                    culori[i % culori.length],     // culoare
                    "incorporabila"));
        }
    
    // afisare - colectie Plite
     System.out.println("\n----- Colectie de plite electrice: ------\n");
        for (Object obj : colectiePlite) {
            PlitaElectrica p = (PlitaElectrica) obj;//de la obj la plita pt apel
            System.out.println(p);
            System.out.println("- Cost extindere garantie: " +
                    p.calculeazaGarantieExtinsa() + " lei\n");
        }
        
        // 3 - lista 10 ob de tip EchipamentBucatarie
        ArrayList<Object> colectieEchipamente = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            colectieEchipamente.add(new EchipamentBucatarie(
                    "Brand" + i,
                    "seria" + (100 + i),
                    1000.5 + i * 80,
                    150 + i * 5,
                    (i % 2 == 0)  // garantie extinsa 
            ));
        }

         // afisare - colectie Echipamente
        System.out.println("\n----- Colectie de echipamente de bucatarie:------ \n");
        for (Object obj : colectieEchipamente) {
            EchipamentBucatarie e = (EchipamentBucatarie) obj;
            System.out.println(e);
            System.out.println("- Cost extindere garantie : " +
                    e.calculeazaGarantieExtinsa() + " lei\n");
        }
        
        //// !!!!!!Salvare în FISIERE - Diana
      scrieAragazeInFisier(colectieAragaze, "aragaze.txt");
      scriePliteInFisier(colectiePlite, "plite.txt");
      citesteAragazeDinFisier("aragaze.txt");
      citestePliteDinFisier("plite.txt");  
        
        
                       //==============COSMINA===============
        
        // Instanța clasei de bază:
        EchipamentBucatarie eb1 = new EchipamentBucatarie("Philips", "ProBlend", 349.99, 750, false);
        // Instanță a clasei derivată Espressor:
        Espressor s1 = new Espressor("Philips", "LatteGo 5400", 2899.99, 1500, true, 15.0, true, 1800, "negru", true);
        Espressor[] vs = new Espressor[10];
 
        vs[0] = new Espressor("Philips", "LatteGo 5400", 2899.99, 1500, true, 15.0, true, 1800, "negru", true);
        vs[1] = new Espressor("DeLonghi", "Magnifica S", 1999.00, 1450, true, 15.0, true, 1600, "argintiu", true);
        vs[2] = new Espressor("Krups", "Evidence Plus", 2499.50, 1400, false, 16.0, true, 2200, "negru", true);
        vs[3] = new Espressor("Bosch", "VeroCup 300", 1799.90, 1300, false, 15.0, false, 1200, "alb", false);
        vs[4] = new Espressor("Jura", "E6 Platinum", 3999.99, 1450, true, 15.0, true, 1900, "gri", true);
        vs[5] = new Espressor("Saeco", "Xelsis Deluxe", 4499.00, 1600, true, 19.0, true, 2500, "negru", true);
        vs[6] = new Espressor("Gaggia", "Classic Pro", 1599.00, 1350, false, 15.0, false, 2200, "inox", false);
        vs[7] = new Espressor("Beko", "Barista Express", 999.00, 1200, false, 9.0, false, 1000, "negru", false);
        vs[8] = new Espressor("Tefal", "Arabica Pro", 1299.50, 1400, true, 15.0, true, 1500, "negru", true);
        vs[9] = new Espressor("Siemens", "EQ.6 Plus", 3599.00, 1500, true, 15.0, true, 1800, "inox", true);
 
 
        // Instanță a clasei derivată Cafetiera:
        Cafetiera c1 = new Cafetiera("DeLonghi", "AromaPlus 1200", 349.99, 900, true, 1.25, true, true, "permanent", 7);
        Cafetiera[] vc = new Cafetiera[10];
 
        vc[0] = new Cafetiera("DeLonghi", "AromaPlus 1200", 349.99, 900, true, 1.25, true, true, "permanent", 7);
        vc[1] = new Cafetiera("Philips", "DailyBrew 1000", 249.50, 800, false, 1.0, true, false, "hartie", 10);
        vc[2] = new Cafetiera("Krups", "CafeJoy Mini", 199.00, 700, false, 0.9, false, false, "permanent", 12);
        vc[3] = new Cafetiera("Bosch", "EasyCoffee 500", 219.90, 650, false, 1.2, false, true, "hartie", 9);
        vc[4] = new Cafetiera("Tefal", "MorningUp 800", 189.99, 600, false, 0.8, false, false, "hartie", 11);
        vc[5] = new Cafetiera("Electrolux", "ProBrew XL", 379.90, 850, true, 1.5, true, true, "permanent", 6);
        vc[6] = new Cafetiera("Heinner", "CaffeMini 450", 149.99, 500, false, 0.6, false, false, "hartie", 14);
        vc[7] = new Cafetiera("Beko", "HotCup 1100", 229.90, 750, false, 1.1, true, false, "permanent", 8);
        vc[8] = new Cafetiera("Gorenje", "CoffeeTime", 199.00, 550, false, 1.3, false, true, "hartie", 10);
        vc[9] = new Cafetiera("Sharp", "CoffeeX Pro", 299.99, 800, true, 1.4, true, true, "permanent", 5);
 

        System.out.println(eb1);
        System.out.println("Cost extindere garanție: " + eb1.calculeazaGarantieExtinsa() + " lei\n");
        System.out.println(s1);
        System.out.println("Cost extindere garanție: " + s1.calculeazaGarantieExtinsa() + " lei\n");
        System.out.println(c1);
        System.out.println("Cost extindere garanție: " + c1.calculeazaGarantieExtinsa() + " lei\n");
        System.out.println("===== CAFETIERE =====");
        for (Object obj : vc) {
            System.out.println(obj);
        }
 
        System.out.println("\n===== ESPRESSOARE =====");
        for (Object obj : vs) {
            System.out.println(obj);
        }
        
        // Ultima cerință:
        System.out.println("\n===== Salvare în fișiere text =====");
 
        ManagerFisiereCosmina.salveazaEspressoare(vs, "espressoare.txt");
        ManagerFisiereCosmina.salveazaCafetiere(vc, "cafetiere.txt");
 
        System.out.println("\n===== Citire din fișiere text =====");
 
        Espressor[] espressoareDinFisier = ManagerFisiereCosmina.incarcaEspressoare("espressoare.txt");
        Cafetiera[] cafetiereDinFisier = ManagerFisiereCosmina.incarcaCafetiere("cafetiere.txt");
 
        System.out.println("\n--- Espressoare citite:");
        for (Espressor e : espressoareDinFisier) {
            System.out.println(e);
        }
 
        System.out.println("\n--- Cafetiere citite:");
        for (Cafetiera c : cafetiereDinFisier) {
            System.out.println(c);
        }
       
        
        
                    //=====================RARES===================
        
        Object[] cuptoareIncorporabile = new Object[10];   
        Object[] cuptoareCuMicrounde = new Object[10];
        CuptorIncorporabil ci1 = new CuptorIncorporabil("Philips","Elite",500.0,200,true,"static",2,50,true,"sticla");
        CuptorIncorporabil ci2 = new CuptorIncorporabil("Bosch", "B100", 1500, 200, true, "convectie", 3, 60.0, true, "sticla");
        CuptorIncorporabil ci3 = new CuptorIncorporabil("Samsung", "S300", 1700, 180, false, "static", 2, 58.5, false, "inox");
        CuptorIncorporabil ci4 = new CuptorIncorporabil("Electrolux", "E900", 1900, 210, true, "mixt", 3, 62.0, true, "inox");
        CuptorIncorporabil ci5 = new CuptorIncorporabil("Whirlpool", "W220", 1300, 160, false, "convectie", 2, 55.5, true, "sticla");
        CuptorIncorporabil ci6 = new CuptorIncorporabil("Beko", "BK450", 1100, 170, true, "static", 2, 59.0, false, "inox");
        CuptorIncorporabil ci7 = new CuptorIncorporabil("LG", "LG800", 2000, 190, true, "mixt", 4, 63.0, true, "sticla");
        CuptorIncorporabil ci8 = new CuptorIncorporabil("Arctic", "AR55", 900, 150, false, "static", 2, 57.0, false, "inox");
        CuptorIncorporabil ci9 = new CuptorIncorporabil("Gorenje", "G600", 1600, 175, true, "convectie", 3, 61.0, true, "sticla");
        CuptorIncorporabil ci10  = new CuptorIncorporabil("Siemens", "SM900", 2200, 200, true, "mixt", 4, 64.5, true, "inox");
        CuptorCuMicrounde ccm1 =  new CuptorCuMicrounde("Samsung", "MW100", 450, 120, true, "orizontal", 5, 30.0, true, "digital");
        CuptorCuMicrounde ccm2 = new CuptorCuMicrounde("LG", "LG20", 500, 130, false, "vertical", 6, 35.0, true, "mecanic");
        CuptorCuMicrounde ccm3 = new CuptorCuMicrounde("Whirlpool", "WHX2", 400, 110, true, "orizontal", 4, 25.0, false, "digital");
        CuptorCuMicrounde ccm4 = new CuptorCuMicrounde("Bosch", "B55", 550, 140, true, "vertical", 8, 40.0, true, "digital");
        CuptorCuMicrounde ccm5 = new CuptorCuMicrounde("Electrolux", "EL90", 480, 125, false, "orizontal", 7, 33.0, true, "mecanic");
        CuptorCuMicrounde ccm6 = new CuptorCuMicrounde("Beko", "BK10", 350, 100, false, "orizontal", 3, 20.0, false, "mecanic");
        CuptorCuMicrounde ccm7 = new CuptorCuMicrounde("Heinner", "H33", 300, 90, false, "vertical", 5, 25.0, true, "digital");
        CuptorCuMicrounde ccm8 = new CuptorCuMicrounde("Philips", "PH20", 520, 135, true, "orizontal", 6, 32.0, true, "digital");
        CuptorCuMicrounde ccm9 = new CuptorCuMicrounde("Siemens", "SMX9", 600, 150, true, "vertical", 9, 45.0, true, "touch");
        CuptorCuMicrounde ccm10 = new CuptorCuMicrounde("Gorenje", "G77", 390, 115, false, "orizontal", 4, 28.0, false, "mecanic");

        cuptoareIncorporabile[0] = ci1;
        cuptoareIncorporabile[1] = ci2;
        cuptoareIncorporabile[2] = ci3;
        cuptoareIncorporabile[3] = ci4;
        cuptoareIncorporabile[4] = ci5;
        cuptoareIncorporabile[5] = ci6;
        cuptoareIncorporabile[6] = ci7;
        cuptoareIncorporabile[7] = ci8;
        cuptoareIncorporabile[8] = ci9;
        cuptoareIncorporabile[9] = ci10;
        cuptoareCuMicrounde[0] = ccm1;
        cuptoareCuMicrounde[1] = ccm2;
        cuptoareCuMicrounde[2] = ccm3;
        cuptoareCuMicrounde[3] = ccm4;
        cuptoareCuMicrounde[4] = ccm5;
        cuptoareCuMicrounde[5] = ccm6;
        cuptoareCuMicrounde[6] = ccm7;
        cuptoareCuMicrounde[7] = ccm8;
        cuptoareCuMicrounde[8] = ccm9;
        cuptoareCuMicrounde[9] = ccm10;

        ci1.setNumarLuni(24);
        ccm1.setNumarLuni(24);
 
        
              for (int i = 0; i < cuptoareIncorporabile.length; i=i+2) {
                System.out.println("---------------");
                System.out.println(cuptoareIncorporabile[i].toString());
                                                         }  

                for (int i = 0; i < cuptoareCuMicrounde.length; i++) {
                System.out.println("---------------");
                System.out.println(cuptoareCuMicrounde[i].toString());}
                
              ///FISIERE  
        FileUtilRares.salveazaVector("cuptoare_incorporabile.dat", cuptoareIncorporabile);
        FileUtilRares.salveazaVector("cuptoare_microunde.dat", cuptoareCuMicrounde);
 
                
                    //======================LUCAS=========================
        // Instanța clasei de bază:
        EchipamentBucatarie ep1 = new EchipamentBucatarie("Arctic", "BasicCool", 999.99, 150, false);
 
        // Instanță a clasei derivată Congelator:
       Congelator c = new Congelator(
        "Beko",
        "FrostX200",
        1299.99,
        180,
        true,
        250.0,   
        5,       
        true,    
        -24.0);
 
        // VECTOR CONGELATOARE (10 obiecte)
        Object[] vcc = new Object[10];
        
    vcc[0]=new Congelator("Arctic","CF100",899.99,150,false,180.0,4,false,-18.0);
    vcc[1]=new Congelator("Beko","CF200",999.50,160,true,200.0,5,true,-20.0);
   vcc[2]=new Congelator("Samsung","IcePro300",1399.99,180,true,250.0,6,true,-22.0);
    vcc[3]=new Congelator("LG","FreezeMaster",1599.00,200,false,260.0,5,true,-24.0);
    vcc[4]=new Congelator("Whirlpool","DeepCool",1199.49,170,false,190.0,4,false,-18.0);
    vcc[5]=new Congelator("Electrolux","FrostGuard",1499.99,190,true,230.0,7,true,-23.0);
    vcc[6]=new Congelator("Bosch","XFreezer",1799.00,210,true,280.0,8,true,-25.0);
    vcc[7]=new Congelator("Heinner","CoolBox",749.99,130,false,150.0,3,false,-16.0);
    vcc[8]=new Congelator("Gorenje","IceLine",999.00,155,false,200.0,4,false,-18.0);
    vcc[9]=new Congelator("Sharp","FreezeX",1299.99,165,true,220.0,5,true,-21.0);
 
        
 
        // Instanță a clasei derivată Lada Frigorifica:
        LadaFrigorifica l1 = new LadaFrigorifica(
                "Arctic",
                "LF250",
                1199.90,
                160,
                false,
                250,
                true,
                "orizontală",
                true
        );
 
        // VECTOR LAZI (10 obiecte)
        Object[] vl = new Object[10];
 
        vl[0] = new LadaFrigorifica("Beko", "L500", 1399.99, 180, true, 300, true, "orizontală", true);
        vl[1] = new LadaFrigorifica("Arctic", "L450", 1299.90, 170, false, 250, false, "orizontală", false);
        vl[2] = new LadaFrigorifica("Samsung", "ChestPro300", 1599.50, 200, true, 350, true, "orizontală", true);
        vl[3] = new LadaFrigorifica("Whirlpool", "FreezeBox", 1499.99, 190, true, 320, false, "orizontală", true);
        vl[4] = new LadaFrigorifica("LG", "CoolChest", 1799.00, 210, true, 400, true, "orizontală", true);
        vl[5] = new LadaFrigorifica("Electrolux", "Box250", 1199.50, 160, false, 230, false, "orizontală", false);
        vl[6] = new LadaFrigorifica("Bosch", "MaxFreeze", 1999.99, 230, true, 420, true, "orizontală", true);
        vl[7] = new LadaFrigorifica("Heinner", "HF150", 799.99, 120, false, 150, false, "orizontală", false);
        vl[8] = new LadaFrigorifica("Gorenje", "IceBox", 1099.90, 140, false, 200, true, "orizontală", false);
        vl[9] = new LadaFrigorifica("Sharp", "BigCool", 1699.00, 195, true, 360, true, "orizontală", true);
 
 
        
        //   AFIȘARE OBIECTE

 
        System.out.println(e1);
        System.out.println("Cost extindere garanție: " + ep1.calculeazaGarantieExtinsa() + " lei\n");
 
        System.out.println(c1);
        System.out.println("Cost extindere garanție: " + c.calculeazaGarantieExtinsa() + " lei\n");
 
        System.out.println(l1);
        System.out.println("Cost extindere garanție: " + l1.calculeazaGarantieExtinsa() + " lei\n");
 
        System.out.println("===== LAZI FRIGORIFICE =====");
        for (Object obj : vl) {
            System.out.println(obj);
        }
 
        System.out.println("\n===== CONGELATOARE =====");
        for (Object obj : vcc) {
            System.out.println(obj);
        }
        try {
    // Salvează congelatoarele în fisier text
    FileWriter fwCongelatoare = new FileWriter("congelatoare.txt");
    for (Object obj : vcc) {
        fwCongelatoare.write(obj.toString());
        fwCongelatoare.write("\n--------------------------\n");
    }
    fwCongelatoare.close();

    // Salvează lăzile frigorifice în fisier text
    FileWriter fwLazi = new FileWriter("lazi.txt");
    for (Object obj : vl) {
        fwLazi.write(obj.toString());
        fwLazi.write("\n--------------------------\n");
    }
    fwLazi.close();

    System.out.println("Datele au fost salvate în fișierele .txt!");

} catch (IOException e) {
    System.out.println("Eroare la scriere: " + e.getMessage());
}
try {
    BufferedReader brCong = new BufferedReader(new FileReader("congelatoare.txt"));
    String line;
    System.out.println("\n=== CONȚINUT congelatoare.txt ===");
    while ((line = brCong.readLine()) != null) {
        System.out.println(line);
    }
    brCong.close();

    BufferedReader brLazi = new BufferedReader(new FileReader("lazi.txt"));
    System.out.println("\n=== CONȚINUT lazi.txt ===");
    while ((line = brLazi.readLine()) != null) {
        System.out.println(line);
    }
    brLazi.close();

} catch (IOException e) {
    System.out.println("Eroare la citire: " + e.getMessage());
}
    //// Salvare în FISIERE - Diana
      
                   //====================DAVID==================
        
        Frigider ef1 = new Frigider("Philips", "CoolMax 300", 1299.99, 120, true,
                                   320.0, 4, true, 2.0f, true);
 
        // Vector cu 10 Frigidere
        Frigider [] vf = new Frigider[10];
        vf[0] = new Frigider("Arctic", "F100", 899.99, 110, false, 250.0, 3, false, 4.0f, false);
        vf[1] = new Frigider("Beko", "B-Home 200", 749.50, 95, false, 210.0, 3, true, 3.0f, true);
        vf[2] = new Frigider("Bosch", "Serie4", 1599.00, 125, true, 345.0, 5, true, 1.5f, true);
        vf[3] = new Frigider("Samsung", "CoolPlus", 1399.90, 115, true, 300.0, 4, true, 2.0f, false);
        vf[4] = new Frigider("LG", "FreshHome", 1199.00, 105, false, 280.0, 4, false, 3.0f, false);
        vf[5] = new Frigider("Whirlpool", "SmartFridge", 1699.99, 130, true, 370.0, 6, true, 0.5f, true);
        vf[6] = new Frigider("Heinner", "H-Classic", 599.99, 90, false, 190.0, 2, false, 5.0f, false);
        vf[7] = new Frigider("Gorenje", "EcoLine", 799.90, 100, false, 230.0, 3, false, 4.0f, false);
        vf[8] = new Frigider("Indesit", "SimpleCool", 699.00, 98, false, 220.0, 3, false, 4.5f, false);
        vf[9] = new Frigider("Siemens", "IQ500", 1899.00, 140, true, 400.0, 6, true, 0.0f, true);
 
        // Vector cu 10 Combine Frigorifice
        CombinaFrigorifica[] vcf = new CombinaFrigorifica[10];
        vcf[0] = new CombinaFrigorifica("Electrolux", "ComboX 500", 1999.99, 180, true,
                                       420.0, 120.0, true, 12, "digital");
        vcf[1] = new CombinaFrigorifica("Arctic", "ComboLite", 1099.50, 150, false,
                                       350.0, 90.0, false, 8, "mechanic");
        vcf[2] = new CombinaFrigorifica("Beko", "FamilyPro", 1599.00, 165, true,
                                       380.0, 110.0, true, 10, "digital");
        vcf[3] = new CombinaFrigorifica("Bosch", "AllInOne", 2299.90, 190, true,
                                       460.0, 140.0, true, 14, "touch");
        vcf[4] = new CombinaFrigorifica("LG", "DualZone", 1799.00, 170, true,
                                       400.0, 125.0, true, 11, "digital");
        vcf[5] = new CombinaFrigorifica("Samsung", "TwinCool", 1899.99, 175, true,
                                       410.0, 130.0, true, 12, "touch");
        vcf[6] = new CombinaFrigorifica("Whirlpool", "EcoCombo", 1499.99, 160, false,
                                       360.0, 100.0, false, 9, "mechanic");
        vcf[7] = new CombinaFrigorifica("Heinner", "ComboMini", 899.99, 135, false,
                                       300.0, 80.0, false, 6, "mechanic");
        vcf[8] = new CombinaFrigorifica("Gorenje", "SmartCombo", 1699.00, 168, true,
                                       395.0, 120.0, true, 10, "digital");
        vcf[9] = new CombinaFrigorifica("Siemens", "ProCombo", 2499.00, 200, true,
                                       480.0, 150.0, true, 16, "touch");
 
        System.out.println("--- Exemplu instanță Frigider (ef1) ---");
        System.out.println(ef1);
        System.out.println();
 
        System.out.println("===== FRIGIDERE =====");
        for (Object obj : vf) {
            System.out.println(obj);
        }
 
        System.out.println("\n===== COMBINE FRIGORIFICE =====");
        for (Object obj : vcf) {
            System.out.println(obj);
        }
        
        //// Salvare în FISIERE - David
        
            
System.out.println("\n===== Salvare în fișiere text =====");
 
ManagerFisiereDavid.salveazaFrigidere(vf, "frigidere.txt");

ManagerFisiereDavid.salveazaCombine(vcf, "combine.txt");
 
System.out.println("\n===== Citire din fișiere text =====");
 
Frigider[] frigidereDinFisier = ManagerFisiereDavid.incarcaFrigidere("frigidere.txt");

CombinaFrigorifica[] combineDinFisier = ManagerFisiereDavid.incarcaCombine("combine.txt");
 
System.out.println("\n--- Frigidere citite:");

for (Frigider f : frigidereDinFisier) {

    System.out.println(f);

}
 
System.out.println("\n--- Combine citite:");

for (CombinaFrigorifica cf : combineDinFisier) {

    System.out.println(cf);

        
           

                      
        

    
 



 


}
 
     ///===========================================================================
     //=============================================================================
        
      /*  //================APEL METODE==================
        
       
              //-------------DIANA--------------------
    Scanner sc = new Scanner(System.in); //ob de tip scanner care citeste val de la tastatura
    int optiune; 

    do {
        System.out.println("\n===== METODE ARAGAZ SI PLITA ELECTRICA: =====");
        System.out.println("1. Selectare aragaze dupa tip + temperatura");
        System.out.println("2. Selectare aragaze dupa consum + timer");
        System.out.println("3. Selectare plite dupa culoare + protectie copii");
        System.out.println("4. Selectare plite dupa tip + nr zone");
        System.out.println("0. Iesire");
        System.out.print("Alege metoda: ");

        optiune = sc.nextInt(); //citire nr ales
        sc.nextLine(); // golire enter, sare peste urmat citiri

        switch (optiune) {
            case 1 -> metodaAragazeTipSiTemperatura(colectieAragaze);
            case 2 -> metodaAragazeConsumSiTimer(colectieAragaze);
            case 3 -> metodaPliteCuloareSiProtectie(colectiePlite);
            case 4 -> metodaPliteTipSiZone(colectiePlite);
            case 0 -> System.out.println("Gata!");
            default -> System.out.println("Metoda invalida!");
        }

    } while (optiune != 0);


       
                     //-------------COSMINA--------------------
       filtreazaEspressoare_PresiunePret(vs);
       filtreazaEspressoare_CuloareConsum(vs);
       filtreazaCafetiere_CapacitateFiltru(vc);
       filtreazaCafetiere_ConsumPret(vc);
       
       
                         //-------------RARES------------------
       CuptorIncorporabil.afiseazaTimerSiSticla(cuptoareIncorporabile);
       CuptorIncorporabil.afiseazaConvectieMin3Tavi(cuptoareIncorporabile);
        
       
                        //-------------LUCAS-------------------
             // Filtrări Congelatoare
    filtreazaCongelatoare_CapacitatePret(vcc);
    filtreazaCongelatoare_NoFrostCompartimente(vcc);
 
            // Filtrări Lada Frigorifica
    filtreazaLazi_CapacitateTipDeschidere(vl);
    filtreazaLazi_RotiFunctie(vl);
                
             
                        //-------------DAVID--------------------
  
    filtreazaFrigidere_CapacitatePret(vf);
    filtreazaFrigidere_NoFrostRafturi(vf);
    filtreazaCombine_VolumCongelatorControl(vcf);
    filtreazaCombine_AutonomiePret(vcf);
 */
}
    /////--------------------CREARE FISIERE----------------------------
    ////-------------------------------------------------------------
    
    
    //=========DIANA======
    
    //  scriere in fisier - Aragaze
       public static void scrieAragazeInFisier(ArrayList<Object> colectieAragaze, String numeFisier) {
    try {
        FileWriter fw = new FileWriter(numeFisier);

        for (Object obj : colectieAragaze) {
            Aragaz a = (Aragaz) obj;

            fw.write(a.toString() + "\n");
            fw.write("Cost extindere garantie: " + a.calculeazaGarantieExtinsa() + " lei\n");
            
        }

        fw.close();
        System.out.println("Aragazele au fost salvate în fisierul: " + numeFisier);

    } catch (IOException e) {
        System.out.println("Eroare la scriere: " + e.getMessage());
    }
}
    // citire din fisier - Aragaze
       public static void citesteAragazeDinFisier(String numeFisier) {
    try {
        //cit caractere si citire linie cu linie
        BufferedReader br = new BufferedReader(new FileReader(numeFisier));
        String linie;

        System.out.println("\n=== CONTINUT FISIER ARAGAZE ===");
        while ((linie = br.readLine()) != null) {
            System.out.println(linie);
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Eroare la citire: " + e.getMessage());
    }
}
       
       // scriere in fisier - Plite
       public static void scriePliteInFisier(ArrayList<Object> colectiePlite, String numeFisier) {
    try {
        FileWriter fw = new FileWriter(numeFisier);

        for (Object obj : colectiePlite) {
            PlitaElectrica p = (PlitaElectrica) obj;

            fw.write(p.toString() + "\n");
            fw.write("Cost extindere garantie: " + p.calculeazaGarantieExtinsa() + " lei\n");
            
        }

        fw.close();
        System.out.println("Plitele au fost salvate în fisierul: " + numeFisier);

    } catch (IOException e) {
        System.out.println("Eroare la scriere: " + e.getMessage());
    }
}
       
     ///citire din fisier - Plite
       public static void citestePliteDinFisier(String numeFisier) {
    try {
        BufferedReader br = new BufferedReader(new FileReader(numeFisier));
        String linie;

        System.out.println("\n=== CONTINUT FISIER PLITE ===");
        while ((linie = br.readLine()) != null) {
            System.out.println(linie);
        }

        br.close();

    } catch (IOException e) {
        System.out.println("Eroare la citire: " + e.getMessage());
    }
}
       

    
//=================================METODE======================================
    
                 //------------------DIANA---------------------
   
//=========METODE ARAGAZ===============
    
   public static void metodaAragazeTipSiTemperatura(ArrayList<Object> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce tipul de cuptor (gaz/electric): ");
        String tipCautat = sc.nextLine();
        System.out.print("Introduce temperatura minima: ");
        int tempMin = sc.nextInt();
        System.out.println("\n--- Rezultate: Aragaze cu tip " + tipCautat + " si temperatura ≥ " + tempMin + "°C ---\n");

    for (Object obj : lista) {
        Aragaz a = (Aragaz) obj;    
        if (a.getTipCuptor().equalsIgnoreCase(tipCautat) && a.getTempMax() >= tempMin) {
            
            System.out.println(a);
            System.out.println("Cost extindere garantie: " + a.calculeazaGarantieExtinsa() + " lei\n");
        }
    }
}
    
   public static void metodaAragazeConsumSiTimer(ArrayList<Object> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce consumul maxim admis (W): ");
        int consumMax = sc.nextInt();
        System.out.print("Sa aiba timer? (true/false): ");
        boolean timer = sc.nextBoolean();
        System.out.println("\n--- Aragaze cu consum ≤ " + consumMax + " W și timer = " + timer + " ---\n");

    for (Object obj : lista) {
        Aragaz a = (Aragaz) obj;   // conversie Object la Aragaz
        if (a.getConsum() <= consumMax && a.isAreTimer() == timer) {
            
            System.out.println(a);
            System.out.println("Cost extindere garantie: " +  a.calculeazaGarantieExtinsa() + " lei\n");
        }
    }
}
  
   //=========METODE PLITA ELECTRICA===============
   public static void metodaPliteCuloareSiProtectie(ArrayList<Object> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce culoarea plitei (negru, alb, gri): ");
        String culoare = sc.nextLine();
        System.out.print("Sa aiba protectie copii? (true/false): ");
        boolean protectie = sc.nextBoolean();
        System.out.println("\n--- Plite de culoare " + culoare +  " cu protectie copii = " + protectie + " ---\n");

    for (Object obj : lista) {
        PlitaElectrica p = (PlitaElectrica) obj;   // conversie Object la PlitaElectrica

        if (p.getCuloare().equalsIgnoreCase(culoare)  && p.isProtectieCopii() == protectie) {

            System.out.println(p);
            System.out.println("Cost extindere garantie: " +  p.calculeazaGarantieExtinsa() + " lei\n");
        }
    }
}

   public static void metodaPliteTipSiZone(ArrayList<Object> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce tipul plitei (inductie, mixta): ");
        String tip = sc.nextLine();
        System.out.print("Introduce nr minim de zone: ");
        int zoneMin = sc.nextInt();
        System.out.println("\n--- Plite de tip " + tip +  " cu cel putin " + zoneMin + " zone ---\n");

    for (Object obj : lista) {
        PlitaElectrica p = (PlitaElectrica) obj;
        if (p.getTipPlita().equalsIgnoreCase(tip) && p.getNrZone() >= zoneMin) {

            System.out.println(p);
            System.out.println("Cost extindere garantie: " +  p.calculeazaGarantieExtinsa() + " lei\n");
        }
    }
}
   
   //---------------------COSMINA-------------------------
   
   // ======= METODE PENTRU ESPRESSOR =======
 
    // Metoda 1: filtrare Espressoare după presiune minimă și preț maxim (citite de la tastatură).
    public static void filtreazaEspressoare_PresiunePret(Object[] vs) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu presiunea minimă (bar): ");
        double presiuneMin = sc.nextDouble();
 
        System.out.print("Introdu prețul maxim: ");
        double pretMax = sc.nextDouble();
 
        System.out.println("\nEspressoare care îndeplinesc condițiile:");
 
        for (Object obj : vs) {
            if (obj instanceof Espressor e) {
                if (e.getPresiuneBar() >= presiuneMin && e.getPret() <= pretMax) {
                    System.out.println(e);
                }
            }
        }
    }
    // Metoda 2: filtrare Espressoare după culoare și consum minim (citite de la tastatură).
    public static void filtreazaEspressoare_CuloareConsum(Object[] vs) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu culoarea: ");
        String culoare = sc.nextLine();
 
        System.out.print("Introdu consumul minim (W): ");
        int consumMin = sc.nextInt();
 
        System.out.println("\nEspressoare care îndeplinesc condițiile:");
 
        for (Object obj : vs) {
            if (obj instanceof Espressor e) {
                if (e.getCuloare().equalsIgnoreCase(culoare) &&
                    e.getConsum() >= consumMin) {
                    System.out.println(e);
                }
            }
        }
    }
    
    // ======= METODE PENTRU CAFETIERA =======
 
    // Metoda 1: filtrare Cafetiere după capacitate și filtrul permanent ( citite de la tastatură ).

    public static void filtreazaCafetiere_CapacitateFiltru(Object[] vs) {

        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu capacitatea minimă a carafei (în litri): ");

        double capacitateMin = sc.nextDouble();
 
        System.out.print("Are filtru permanent? (true/false): ");

        boolean filtrare = sc.nextBoolean();
 
        System.out.println("\nCafetiere care îndeplinesc condițiile:");
 
        for (Object obj : vs) {

            if (obj instanceof Cafetiera c) {

                if (c.getCapacitateCarafaL() >= capacitateMin &&

                    c.getTipFiltru().equalsIgnoreCase("permanent")) {

                    System.out.println(c);

                }

            }

        }

    }
 
    // Metoda 2: filtrare Cafetiere după consum și preț ( citite de la tastatură ).

    public static void filtreazaCafetiere_ConsumPret(Object[] vs) {

        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu consumul maxim (W): ");

        int consumMax = sc.nextInt();
 
        System.out.print("Introdu prețul maxim: ");

        double pretMax = sc.nextDouble();
 
        System.out.println("\nCafetiere care îndeplinesc condițiile:");
 
        for (Object obj : vs) {

            if (obj instanceof Cafetiera c) {

                if (c.getConsum() <= consumMax && c.getPret() <= pretMax) {

                    System.out.println(c);

                }

            }

        }

    }

    
 //----------------LUCAS----------------------
    /// METODA PT LAZI FRIGORIFICE
 
// Metoda 1: filtrare după capacitate și tip deschidere
public static void filtreazaLazi_CapacitateTipDeschidere(Object[] vs) {
    Scanner sc = new Scanner(System.in);
 
    System.out.print("Introdu capacitatea minimă (litri): ");
    int capacitateMin = sc.nextInt();
    sc.nextLine(); // consumat enter
 
    System.out.print("Introdu tipul de deschidere dorit (vertical/orizontal): ");
    String tip = sc.nextLine().trim();
 
    System.out.println("\nLazi Frigorifice care îndeplinesc condițiile:");
 
    for (Object obj : vs) {
        if (obj instanceof LadaFrigorifica l) {
            if (l.getCapacitateLitri() >= capacitateMin
&& l.getTipDeschidere().equalsIgnoreCase(tip)) {
                System.out.println(l);
            }
        }
    }
}
 
// Metoda 2: filtrare după roți și funcție congelare rapidă
public static void filtreazaLazi_RotiFunctie(Object[] vs) {
    Scanner sc = new Scanner(System.in);
 
    System.out.print("Vrei doar lazi cu roți pentru transport? (da/nu): ");
    boolean cerRoti = sc.nextLine().trim().equalsIgnoreCase("da");
 
    System.out.print("Vrei doar lazi cu funcție de congelare rapidă? (da/nu): ");
    boolean cerFunctie = sc.nextLine().trim().equalsIgnoreCase("da");
 
    System.out.println("\nLazi Frigorifice care îndeplinesc condițiile:");
 
    for (Object obj : vs) {
        if (obj instanceof LadaFrigorifica l) {
            boolean okRoti = !cerRoti || l.isAreRotiTransport();
            boolean okFunctie = !cerFunctie || l.isFunctieCongelareRapida();
 
            if (okRoti && okFunctie) {
                System.out.println(l);
            }
        }
    }
}
 
// METODA PT CONGELATOARE
 
// Metoda 1: filtrare după capacitate și preț
public static void filtreazaCongelatoare_CapacitatePret(Object[] vs) {
    Scanner sc = new Scanner(System.in);
 
    System.out.print("Introdu capacitatea minimă (litri): ");
    double capacitateMin = sc.nextDouble();
 
    System.out.print("Introdu prețul maxim: ");
    double pretMax = sc.nextDouble();
 
    System.out.println("\nCongelatoare care îndeplinesc condițiile:");
 
    for (Object obj : vs) {
        if (obj instanceof Congelator c) {
            if (c.getCapacitateLitri() >= capacitateMin
&& c.getPret() <= pretMax) {
                System.out.println(c);
            }
        }
    }
}
 
// Metoda 2: filtrare după sistem No Frost și număr compartimente
public static void filtreazaCongelatoare_NoFrostCompartimente(Object[] vs) {
    Scanner sc = new Scanner(System.in);
 
    System.out.print("Vrei doar congelatoare cu sistem No Frost? (da/nu): ");
    boolean cerNoFrost = sc.nextLine().trim().equalsIgnoreCase("da");
 
    System.out.print("Introdu numărul minim de compartimente: ");
    int numarMin = sc.nextInt();
 
    System.out.println("\nCongelatoare care îndeplinesc condițiile:");
 
    for (Object obj : vs) {
        if (obj instanceof Congelator c) {
            boolean okNoFrost = !cerNoFrost || c.isSistemNoFrost();
            boolean okCompartimente = c.getNumarCompartimente() >= numarMin;
 
            if (okNoFrost && okCompartimente) {
                System.out.println(c);
            }
        }
    }
}


 ///-----------------DAVID--------------------
// ======== METODE DE FILTRARE PENTRU FRIGIDER ========
 
// 1) Filtrare Frigidere după capacitate minimă și preț maxim
    public static void filtreazaFrigidere_CapacitatePret(Object[] vf) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu capacitatea minima (litri): ");
        double capacitateMin = sc.nextDouble();
 
        System.out.print("Introdu pretul maxim: ");
        double pretMax = sc.nextDouble();
 
        System.out.println("\nFrigidere care indeplinesc conditiile:");
 
        for (Object obj : vf) {
            if (obj instanceof Frigider f) {
                if (f.getCapacitateLitri() >= capacitateMin && f.getPret() <= pretMax) {
                    System.out.println(f);
		}
            }
        }
    }
 
// 2) Filtrare Frigidere dupa NoFrost (true/false) si numar minim de rafturi
  public static void filtreazaFrigidere_NoFrostRafturi(Object[] vf) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Se doreste No Frost? (true/false): ");
        boolean wantNoFrost = sc.nextBoolean();
 
        System.out.print("Introdu numarul minim de rafturi: ");
        int rafturiMin = sc.nextInt();
 
        System.out.println("\nFrigidere care indeplinesc conditiile:");
 
        for (Object obj : vf) {
            if (obj instanceof Frigider f) {
                if (f.isAreNoFrost() == wantNoFrost && f.getNumarRafturi() >= rafturiMin) {
                    System.out.println(f);
                }
            }
        }
    
}
 
// ======== METODE DE FILTRARE PENTRU COMBINA FRIGORIFICA ========
 
// 1) Filtrare Combine dupa volumul congelator minim si tip control (ex: "digital", "mechanic", "touch")
   public static void filtreazaCombine_VolumCongelatorControl(Object[] vcf) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu volumul minim al congelatorului (litri): ");
        double volumCongMin = sc.nextDouble();
        sc.nextLine();
 
        System.out.print("Introdu tipul de control (ex: digital, mechanic, touch): ");
        String tipControlReq = sc.nextLine();
 
        System.out.println("\nCombine care indeplinesc conditiile:");
        for (Object obj : vcf) {
            if (obj instanceof CombinaFrigorifica cf) {
                if (cf.getVolumCongelatorLitri() >= volumCongMin &&
                    cf.getTipControl().equalsIgnoreCase(tipControlReq)) {
                    System.out.println(cf);
                }
            }
        }
    }
 
    // 2) Filtrare Combine dupa autonomie maxima (fara curent) si pret maxim
public static void filtreazaCombine_AutonomiePret(Object[] vcf) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Introdu autonomia maxima fara curent (ore): ");
        int autonomieMax = sc.nextInt();
 
        System.out.print("Introdu pretul maxim: ");
        double pretMax = sc.nextDouble();
 
        System.out.println("\nCombine care indeplinesc conditiile:");
        for (Object obj : vcf) {
            if (obj instanceof CombinaFrigorifica cf) {
                if (cf.getAutonomieFaraCurentOre() <= autonomieMax && cf.getPret() <= pretMax) {
                    System.out.println(cf);
                }
            }
} 
}
}


 


             
            
        
  
    
    
