/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionnairetaches;

import java.util.Scanner;

public class GestionnaireTaches {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListeTaches liste = new ListeTaches();
        int choix = -1;

        while (choix != 4) {
            System.out.println("\n=== Gestionnaire de taches ===");
            System.out.println("1. Ajouter une tache");
            System.out.println("2. Afficher les taches");
            System.out.println("3. Marquer une tache comme terminee");
            System.out.println("4. Quitter");
            System.out.print("Choix : ");

            if (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un chiffre valide.");
                scanner.nextLine();
                continue;
            }

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Titre de la tache : ");
                    String titre = scanner.nextLine();
                    liste.ajouterTache(titre);
                    System.out.println("Tache ajoutee.");
                    break;
                case 2:
                    liste.afficherTaches();
                    break;
                case 3:
                    liste.afficherTaches();
                    System.out.print("Numero de la tache a terminer : ");
                    if (scanner.hasNextInt()) {
                        int num = scanner.nextInt();
                        scanner.nextLine();
                        if (liste.marquerTerminee(num)) {
                            System.out.println("Tache marquee comme terminee.");
                        } else {
                            System.out.println("Numero invalide.");
                        }
                    } else {
                        System.out.println("Entree invalide.");
                        scanner.nextLine();
                    }
                    break;
                case 4:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix inconnu.");
            }
        }

        scanner.close();
    }
}
