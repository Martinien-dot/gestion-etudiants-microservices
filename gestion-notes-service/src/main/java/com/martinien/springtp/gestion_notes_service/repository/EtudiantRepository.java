package com.martinien.springtp.gestion_notes_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.martinien.springtp.gestion_notes_service.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Etudiant findByNom(String nom);
    List<Etudiant> findAllByOrderByNote1Desc(); // Pour le tri
}