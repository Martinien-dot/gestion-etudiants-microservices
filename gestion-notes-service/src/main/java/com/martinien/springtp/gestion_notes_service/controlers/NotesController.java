package com.martinien.springtp.gestion_notes_service.controlers;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.martinien.springtp.gestion_notes_service.entities.Etudiant;
import com.martinien.springtp.gestion_notes_service.repository.EtudiantRepository;

@RestController
@RequestMapping("/api/notes")
public class NotesController {
    @Autowired
    private EtudiantRepository repository;

    // Ajouter Etudiant
    @PostMapping
    public boolean ajouterEtudiant(@RequestBody Etudiant etudiant) {
        repository.save(etudiant);
        return true; // Simplifié pour H2 (pas de limite de tableau fixe comme en C)
    }

    // GetNote (Consultation) [cite: 71]
    @GetMapping("/{nom}")
    public double getNote(@PathVariable String nom) {
        Etudiant e = repository.findByNom(nom);
        return (e != null) ? e.getNoteGlobale() : -1;
    }

    // Endpoint pour communication interne (par ID pour plus de précision)
    @GetMapping("/id/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // GetEtudiantsValidant [cite: 76]
    @GetMapping("/validant")
    public List<Etudiant> getEtudiantsValidant() {
        return repository.findAll().stream()
                .filter(e -> e.getNoteGlobale() >= 12)
                .collect(Collectors.toList());
    }

    // GetMajorant [cite: 80]
    @GetMapping("/majorant")
    public Etudiant getMajorant() {
        return repository.findAll().stream()
                .max(Comparator.comparingDouble(Etudiant::getNoteGlobale))
                .orElse(null);
    }

    // GetEtudiantTries [cite: 84]
    @GetMapping("/tries")
    public List<Etudiant> getEtudiantsTries() {
        List<Etudiant> list = repository.findAll();
        list.sort((e1, e2) -> Double.compare(e2.getNoteGlobale(), e1.getNoteGlobale()));
        return list;
    }
}