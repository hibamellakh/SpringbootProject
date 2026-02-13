package tn.esprit.tic.springbootproject.Entities;

import jakarta.persistence.*;

@Entity
public class DetailChampionnat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

    private String description;

    // Relation ManyToOne vers Championnat
    @ManyToOne
    @JoinColumn(name = "championnat_id")
    private Championnat championnat;  // ⚠️ le nom doit être exactement 'championnat'

    // Constructeur vide
    public DetailChampionnat() {}

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Championnat getChampionnat() {
        return championnat;
    }

    public void setChampionnat(Championnat championnat) {
        this.championnat = championnat;
    }
}
