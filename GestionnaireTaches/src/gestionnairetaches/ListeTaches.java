/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionnairetaches;
import java.util.ArrayList;
/**
 *
 * @author nella
 */
public class ListeTaches {
    private ArrayList<Tache> taches;

    public ListeTaches() {
        this.taches = new ArrayList<>();
    }

    public void ajouterTache(String titre) {
        taches.add(new Tache(titre));
    }

    public void afficherTaches() {
        if (taches.isEmpty()) {
            System.out.println("Aucune tache pour le moment.");
            return;
        }
        for (int i = 0; i < taches.size(); i++) {
            System.out.println((i + 1) + ". " + taches.get(i));
        }
    }

    public boolean marquerTerminee(int numero) {
        if (numero < 1 || numero > taches.size()) {
            return false;
        }
        taches.get(numero - 1).marquerTerminee();
        return true;
    }

    public int getNombreTaches() {
        return taches.size();
    }
    
}
