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
public class ManagerFisiereDavid {
    
    //================================
    // SALVARE VECTOR FRIGIDERE TEXT
    // ================================
    public static void salveazaFrigidere(Frigider[] vector, String numeFisier) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(numeFisier))) {
 
            for (Frigider f : vector) {
                if (f != null) {
                    pw.println(
                        f.getMarca() + ";" +
                        f.getModel() + ";" +
                        f.getPret() + ";" +
                        f.getCapacitateLitri() + ";" +
                        f.getNumarRafturi() + ";" +
                        f.isAreNoFrost()
                    );
                }
            }
 
            System.out.println("Frigidere salvate în " + numeFisier);
 
        } catch (Exception e) {
            System.out.println(" Eroare la salvare frigidere: " + e.getMessage());
        }
    }
 
    // ================================
    // ÎNCĂRCARE VECTOR FRIGIDERE TEXT
    // ================================
    public static Frigider[] incarcaFrigidere(String numeFisier) {
        List<Frigider> lista = new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
 
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] parts = linie.split(";");
 
                Frigider f = new Frigider(
        parts[0],                            // marca
        parts[1],                            // model
        Double.parseDouble(parts[2]),        // pret

        0,                                   // consum (valoare default)
        false,                               // garantieExtinsa (default)

        Double.parseDouble(parts[3]),        // capacitateLitri
        Integer.parseInt(parts[4]),          // numarRafturi
        Boolean.parseBoolean(parts[5]),      // areNoFrost

        0.0f,                                // temperaturaMinima (default)
        false                                // areDispenserApa (default)
);
 
                lista.add(f);
            }
 
            System.out.println(" Frigidere încărcate din " + numeFisier);
 
        } catch (Exception e) {
            System.out.println(" Eroare la citire frigidere: " + e.getMessage());
        }
 
        return lista.toArray(new Frigider[0]);
    }
 
 
    // =========================================
    // SALVARE COMBINE FRIGORIFICE TEXT
    // =========================================
    public static void salveazaCombine(CombinaFrigorifica[] vector, String numeFisier) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(numeFisier))) {
 
            for (CombinaFrigorifica cf : vector) {
                if (cf != null) {
                    pw.println(
                        cf.getMarca() + ";" +
                        cf.getModel() + ";" +
                        cf.getPret() + ";" +
                        cf.getVolumCongelatorLitri() + ";" +
                        cf.getAutonomieFaraCurentOre() + ";" +
                        cf.getTipControl()
                    );
                }
            }
 
            System.out.println("Combine salvate în " + numeFisier);
 
        } catch (Exception e) {
            System.out.println(" Eroare la salvare combine: " + e.getMessage());
        }
    }
 
    // =========================================
    // ÎNCĂRCARE COMBINE FRIGORIFICE TEXT
    // =========================================
    public static CombinaFrigorifica[] incarcaCombine(String numeFisier) {
        List<CombinaFrigorifica> lista = new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
 
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] parts = linie.split(";");
 
                CombinaFrigorifica cf = new CombinaFrigorifica(
                    parts[0],                          // marca
                    parts[1],                          // model
                    Double.parseDouble(parts[2]),      // pret

                    0,                                 // consum (nu e in fisier → punem 0)
                    false,                             // garantieExtinsa (default: false)

                    0.0,                               // volumTotalLitri (nu e in fisier → punem 0.0)
                    Double.parseDouble(parts[3]),      // volumCongelatorLitri (din fisier)
                    false,                             // areNoFrost (nu e in fisier → punem false)
                    Integer.parseInt(parts[4]),        // autonomieFaraCurentOre (din fisier)
                    parts[5]                           // tipControl (din fisier)
            );
                        
                lista.add(cf);
            }
 
            System.out.println(" Combine încărcate din " + numeFisier);
 
        } catch (Exception e) {
            System.out.println(" Eroare la citire combine: " + e.getMessage());
        }
 
        return lista.toArray(new CombinaFrigorifica[0]);
    }
}

