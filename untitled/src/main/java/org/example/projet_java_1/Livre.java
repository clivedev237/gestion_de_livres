package org.example.projet_java_1;

public class Livre {
    private int id;
    private String nom;
    private String nomAuteur;
    private int anneePublication;
    private Genre genre;

    // Constructeur avec id (pour la base de données)
    public Livre(int id, String nom, String nomAuteur, int anneePublication, Genre genre) {
        this.id = id;
        this.nom = nom;
        this.nomAuteur = nomAuteur;
        this.anneePublication = anneePublication;
        this.genre = genre;
    }

    // Constructeur sans id (pour la création)
    public Livre(String nom, String nomAuteur, int anneePublication, Genre genre) {
        this(0, nom, nomAuteur, anneePublication, genre);
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNomAuteur() {
        return nomAuteur;
    }

    public void setNomAuteur(String nomAuteur) {
        this.nomAuteur = nomAuteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Titre: " + nom +
                " | Auteur: " + nomAuteur +
                " | Année: " + anneePublication +
                " | Genre: " + genre;
    }
}