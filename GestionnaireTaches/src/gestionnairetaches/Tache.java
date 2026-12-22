/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionnairetaches;

/**
 *
 * @author nella
 */
public class Tache {
    private String titre;
    private boolean terminee;

    public Tache(String titre) {
        this.titre = titre;
        this.terminee = false;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public void marquerTerminee() {
        this.terminee = true;
    }

    @Override
    public String toString() {
        String statut = terminee ? "[X]" : "[ ]";
        return statut + " " + titre;
    }
    
}
