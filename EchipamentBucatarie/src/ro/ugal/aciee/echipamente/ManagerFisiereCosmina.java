/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author dianacodres
 */
public class ManagerFisiereCosmina {
    
    // ==========================================
    // SALVARE VECTOR ESPRESSOARE TEXT:
    // ==========================================
    public static void salveazaEspressoare(Espressor[] vector, String numeFisier) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(numeFisier))) {
 
            for (Espressor e : vector) {
                if (e != null) {
                    // Scriem cele 10 câmpuri separate prin punct și virgulă.
                    pw.println(
                        e.getMarca() + ";" +
                        e.getModel() + ";" +
                        e.getPret() + ";" +
                        e.getConsum() + ";" +
                        e.isGarantieExtinsa() + ";" +
                        e.getPresiuneBar() + ";" +
                        e.isAreRasnita() + ";" +
                        e.getCapacitateRezervor() + ";" +
                        e.getCuloare() + ";" +
                        e.isFunctieSpumareLapte()
                    );
                }
            }
            System.out.println("Espressoare salvate în " + numeFisier);
 
        } catch (Exception e) {
            System.out.println("Eroare la salvare espressoare: " + e.getMessage());
        }
    }
 
    // ==========================================
    // ÎNCĂRCARE VECTOR ESPRESSOARE TEXT:
    // ==========================================
    public static Espressor[] incarcaEspressoare(String numeFisier) {
        List<Espressor> lista = new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] parts = linie.split(";");
 
                // Trebuie să avem 10 elemente, altfel linia e incompletă.
                if (parts.length < 10) continue;
 
                // Reconstruim obiectul folosind ordinea exactă din constructor.
                Espressor e = new Espressor(
                    parts[0],                           // marca
                    parts[1],                           // model
                    Double.parseDouble(parts[2]),       // pret
                    Integer.parseInt(parts[3]),         // consum
                    Boolean.parseBoolean(parts[4]),     // garantie
                    Double.parseDouble(parts[5]),       // presiuneBar
                    Boolean.parseBoolean(parts[6]),     // areRasnita
                    Integer.parseInt(parts[7]),         // capRezervor
                    parts[8],                           // culoare
                    Boolean.parseBoolean(parts[9])      // spumareLapte
                );
 
                lista.add(e);
            }
            System.out.println("Espressoare încărcate din " + numeFisier);
 
        } catch (Exception e) {
            System.out.println("Eroare la citire espressoare: " + e.getMessage());
        }
 
        // Convertim lista în vector clasic.
        return lista.toArray(new Espressor[0]);
    }
 
    // ==========================================
    // SALVARE VECTOR CAFETIERE TEXT:
    // ==========================================
    public static void salveazaCafetiere(Cafetiera[] vector, String numeFisier) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(numeFisier))) {
 
            for (Cafetiera c : vector) {
                if (c != null) {
                    pw.println(
                        c.getMarca() + ";" +
                        c.getModel() + ";" +
                        c.getPret() + ";" +
                        c.getConsum() + ";" +
                        c.isGarantieExtinsa() + ";" +
                        c.getCapacitateCarafaL() + ";" +
                        c.isArePlitaIncalzire() + ";" +
                        c.isProgramabila() + ";" +
                        c.getTipFiltru() + ";" +
                        c.getFrecventaCuratareZile()
                    );
                }
            }
            System.out.println("Cafetiere salvate în " + numeFisier);
 
        } catch (Exception e) {
            System.out.println("Eroare la salvare cafetiere: " + e.getMessage());
        }
    }
 
    // ==========================================
    // ÎNCĂRCARE VECTOR CAFETIERE TEXT:
    // ==========================================
    public static Cafetiera[] incarcaCafetiere(String numeFisier) {
        List<Cafetiera> lista = new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] parts = linie.split(";");
 
                if (parts.length < 10) continue;
 
                Cafetiera c = new Cafetiera(
                    parts[0],                           // marca
                    parts[1],                           // model
                    Double.parseDouble(parts[2]),       // pret
                    Integer.parseInt(parts[3]),         // consum
                    Boolean.parseBoolean(parts[4]),     // garantie
                    Double.parseDouble(parts[5]),       // capacitateCarafa
                    Boolean.parseBoolean(parts[6]),     // arePlita
                    Boolean.parseBoolean(parts[7]),     // programabila
                    parts[8],                           // tipFiltru
                    Integer.parseInt(parts[9])          // frecventaCuratare
                );
 
                lista.add(c);
            }
            System.out.println("Cafetiere încărcate din " + numeFisier);
 
        } catch (Exception e) {
            System.out.println("Eroare la citire cafetiere: " + e.getMessage());
        }
 
        return lista.toArray(new Cafetiera[0]);
    }

}
