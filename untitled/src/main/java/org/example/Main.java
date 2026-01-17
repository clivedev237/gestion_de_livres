package org.example;

import org.example.projet_java_1.DatabaseConnection;
import org.example.projet_java_1.Genre;
import org.example.projet_java_1.Livre;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   static ArrayList<Livre> livres= new ArrayList<>();
    Livre nouveauLivre;
   static Scanner scanner= new Scanner(System.in);

    public static void main(String[] args) {

        DatabaseConnection.getConnection();


        int choix ;

        do{
            System.out.println(
                    "Menu: \n" +
                            "0- Sortie\n" +
                            "1- Ajouter un livre \n" +
                            "2-Supprimer un livre\n" +
                            "3-Mettre à jour un livre\n" +
                            "4-Rechercher un livre\n" +
                            "5-Afficher les livres"
            );
             choix = scanner.nextInt();
             scanner.nextLine();
            switch (choix){
                case 0: System.out.print("Au Revoir!!!");
                break;
                case 1:{
                   ajouterLivre();
                }
                    break;
                case 2:{
                    supprimerLivre();
                }
                    break;
                case 3:{
                    modifierLivre();
                }
                    break;
                case 4:{
                    rechercherLivre();
                }
                    break;
                case 5: {
                  afficherLivre();
                }
                break;
                default: System.out.println("choix invalide!!");
            };

        }while (choix!=0);


    }
    public static Livre creationLivre (){
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                "\n --- Formulaire de création de livre---"
        );
        System.out.print("Entre le tire du livre: ");
        String nomLivre = scanner.nextLine();
        System.out.print("Entrer le nom de l'auteur: ");
        String nomAuteur = scanner.nextLine();
        System.out.print("entrer l'année de publication ");
        int anneePub = scanner.nextInt();
        System.out.println("Choisissez le genre :");
        Genre[] genres = Genre.values();
        for (int i = 0; i < genres.length; i++) {
            System.out.println(i + ". " + genres[i]);
        }
        System.out.print("Numéro du genre : ");
        int indexGenre = scanner.nextInt();
        scanner.nextLine();
        Genre genreChoisi = genres[indexGenre];

       Livre nouveauLivre = new Livre(nomLivre,nomAuteur,anneePub,genreChoisi);
        return nouveauLivre;
    }
    public  static void ajouterLivre(){
         Livre livreCree = creationLivre();
                    livres.add(livreCree);
                    System.out.println("livre enregistrer avec succès!!");
    }
    public static void supprimerLivre(){
        System.out.println("entrer le nom du livre: ");
        String nom = scanner.nextLine().toLowerCase();
        int tailleAvant = livres.size();
        livres.removeIf(l -> l.getNom().toLowerCase().contains(nom));
        if (livres.size()< tailleAvant){
            System.out.println("livre supprimé avec succès!!");
        }else {
            System.out.println("Aucun livre trouvé!!");
        }
    }
    public static void rechercherLivre(){
        System.out.println("\n vous souhaiter faire une recherche par: \n" +
                            "1- le titre du livre \n" +
                            "2-l'auteur \n" +
                            "3-l'année de publication \n" +
                            "4- le genre");
                    int critere = scanner.nextInt();
                    scanner.nextLine();


                    boolean trouve = false;
                    System.out.println(" \n que cherchez vous? :");
                    String recherche = scanner.nextLine().toLowerCase();

                    for (Livre l : livres){
                        boolean correspond = false;
                        switch (critere){
                            case 1: if (l.getNom().toLowerCase().contains(recherche)) correspond=true;
                            break;
                            case 2:if (l.getNomAuteur().toLowerCase().contains(recherche)) correspond=true;
                            break;
                            case 3: if (String.valueOf(l.getAnneePublication()).equals(recherche)) correspond = true;
                            break;
                            case 4: if (l.getGenre().name().toLowerCase().contains(recherche)) correspond = true;
                            break;
                            default:
                                System.out.println("choix invalide!!");
                        }
                        if (correspond){
                            System.out.println(l);
                            trouve= true;
                        }
                    }
                    if (!trouve) System.out.println("aucun livre ne correspond à votre recherche.");
    }
    public static void afficherLivre(){
        System.out.println("\n --- LISTE DES LIVRES ENN STOCK----");
        if(livres.isEmpty()){
            System.out.println("La bibliotheque est vide.");
        }else{
            for(Livre l :livres){
                System.out.println(l);
            }
        }
    }
    public static  void modifierLivre(){
        if (livres.isEmpty()){
            System.out.println("la bibliotheque est vide.");
            return;
        }

            System.out.println("entrer le titre du livre à modifier");
            String modifier = scanner.nextLine().toLowerCase();
            boolean trouve = false;

        for (Livre l: livres){
            if(l.getNom().toLowerCase().contains(modifier)){
                trouve = true;
                System.out.println("Que souhaitez vous modifier?? \n" +
                        "1-le titre de l'ouvrage\n" +
                        "2-le nom de l'auteur\n" +
                        "3-l'année de publication\n" +
                        "4-le genre ");
                int choix = scanner.nextInt();
                scanner.nextLine();

                switch (choix){
                    case 1: {
                        System.out.println("entrer le nouveau titre:");
                        l.setNom(scanner.nextLine());
                    }
                    break;
                    case 2:{
                        System.out.println("Nouvel auteur:  ");
                        l.setNomAuteur(scanner.nextLine());
                    }
                    break;
                    case 3:{
                        System.out.println("la nouvelle année de publication: ");
                        l.setAnneePublication(scanner.nextInt());
                    }
                    break;
                    case 4:{
                        Genre[] genres = Genre.values();
                        for (int i=0; i< genres.length; i++){
                            System.out.println(i +"-" + genres[i]);
                        }
                                                                     System.out.println("Nouveau numero de genre : ");
                        l.setGenre(genres[scanner.nextInt()]);
                        scanner.nextLine();
                    }
                    break;
                    default:
                        System.out.println("votre choix est invalide!!!");
                }
                System.out.println("Modification reussie !");
                break;
            }


        }
        if (!trouve){
            System.out.println("Desolé, aucun livre ne porte le nom " + modifier + " !!");
        }

    }

}
