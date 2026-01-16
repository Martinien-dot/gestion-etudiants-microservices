package com.martinien.springtp.gestion_absence_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor
public class EtudiantAbsence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idEtudiantNotes; // ID correspondant dans le service Notes
    private String nom;
    private String prenom;
    private String cne;
    private String niveau;
    private int heuresAbsence;

    // Calcul du Taux (T) - Supposons que le max d'heures est 100 pour l'exemple
    public double getTauxAbsence() {
        return (double) heuresAbsence / 100.0;
    }
}