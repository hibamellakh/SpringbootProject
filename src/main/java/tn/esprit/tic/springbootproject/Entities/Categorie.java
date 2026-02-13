package tn.esprit.tic.springbootproject.Entities;

public enum Categorie {

    FORMULA1("Formula 1"),
    MOTOGP("MotoGP");

    private final String libelle;

    // Constructeur de l'enum
    Categorie(String libelle) {
        this.libelle = libelle;
    }

    // Getter
    public String getLibelle() {
        return libelle;
    }
}
