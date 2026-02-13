package tn.esprit.tic.springbootproject.Entities;

import jakarta.persistence.*;

@Entity
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPosition;

    private Integer classement;

    private Integer noPoints;

    // Relation ManyToOne avec Course
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Relation ManyToOne avec Pilote
    @ManyToOne
    @JoinColumn(name = "pilote_id")
    private Pilote pilote;

    // Constructeur vide
    public Position() {}

    // Getters et setters
    public Long getIdPosition() {
        return idPosition;
    }

    public void setIdPosition(Long idPosition) {
        this.idPosition = idPosition;
    }

    public Integer getClassement() {
        return classement;
    }

    public void setClassement(Integer classement) {
        this.classement = classement;
    }

    public Integer getNoPoints() {
        return noPoints;
    }

    public void setNoPoints(Integer noPoints) {
        this.noPoints = noPoints;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public void setPilote(Pilote pilote) {
        this.pilote = pilote;
    }
}
