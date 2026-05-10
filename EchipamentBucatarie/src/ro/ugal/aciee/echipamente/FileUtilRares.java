/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.ugal.aciee.echipamente;
import java.io.*;
/**
 *
 * @author dianacodres
 */
public class FileUtilRares {
    public static void salveazaVector(String numeFisier, Object[] vector) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(numeFisier))) {
 
            out.writeInt(vector.length);   // salvăm întâi lungimea
            for (Object obj : vector) {
                out.writeObject(obj);      // apoi fiecare obiect
            }
 
            System.out.println("Salvat cu succes în " + numeFisier);
 
        } catch (IOException e) {
            System.out.println("Eroare la salvare: " + e.getMessage());
        }
    }

}
