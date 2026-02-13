package tn.esprit.tic.springbootproject.Entities;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Championnat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChampionnat;

    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    private String libelleC;

    private Integer annee;

    // Relation OneToMany avec DetailChampionnat
    @OneToMany(mappedBy = "championnat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetailChampionnat> details;

    // Constructeur vide
    public Championnat() {}

    // Getters et setters
    public Long getIdChampionnat() {
        return idChampionnat;
    }

    public void setIdChampionnat(Long idChampionnat) {
        this.idChampionnat = idChampionnat;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public String getLibelleC() {
        return libelleC;
    }

    public void setLibelleC(String libelleC) {
        this.libelleC = libelleC;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public List<DetailChampionnat> getDetails() {
        return details;
    }

    public void setDetails(List<DetailChampionnat> details) {
        this.details = details;
    }
}
