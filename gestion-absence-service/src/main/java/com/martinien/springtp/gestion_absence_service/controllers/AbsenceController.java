package com.martinien.springtp.gestion_absence_service.controllers;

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

import com.martinien.springtp.gestion_absence_service.entities.EtudiantAbsence;
import com.martinien.springtp.gestion_absence_service.services.NotesServiceClient;

@RestController
@RequestMapping("/api/absences")
public class AbsenceController {
    @Autowired
    private AbsenceRepository repository; // (Interface JPA standard)
    @Autowired
    private NotesServiceClient notesClient;

    // CRUD: Add [cite: 14]
    @PostMapping
    public EtudiantAbsence add(@RequestBody EtudiantAbsence e) {
        return repository.save(e);
    }

    // CRUD: Read [cite: 18]
    @GetMapping("/{id}")
    public double getTaux(@PathVariable Long id) {
        EtudiantAbsence e = repository.findById(id).orElseThrow();
        return e.getTauxAbsence();
    }

    // BlackListCreate [cite: 29]
    @GetMapping("/blacklist/{seuil}")
    public List<EtudiantAbsence> getBlackList(@PathVariable double seuil) {
        List<EtudiantAbsence> all = repository.findAll();
        return all.stream()
            .filter(e -> e.getTauxAbsence() >= seuil)
            // Tri: Heures desc, puis Nom alpha [cite: 35, 36]
            .sorted(Comparator.comparingInt(EtudiantAbsence::getHeuresAbsence).reversed()
                    .thenComparing(EtudiantAbsence::getNom))
            .collect(Collectors.toList());
    }

    // Règle de Calcul des Notes (Pénalisation) [cite: 37]
    // N = M - (T * M)
    @GetMapping("/note-finale/{id}")
    public double getNoteFinale(@PathVariable Long id) {
        // 1. Récupérer l'étudiant local (Taux T)
        EtudiantAbsence eAbsence = repository.findById(id).orElseThrow();
        double T = eAbsence.getTauxAbsence();

        // 2. Appeler le microservice Notes pour avoir la moyenne (M)
        EtudiantNoteDTO eNote = notesClient.getEtudiantById(eAbsence.getIdEtudiantNotes());
        if (eNote == null) return 0.0;
        double M = eNote.getNoteGlobale();

        // 3. Appliquer la formule [cite: 40]
        return M - (T * M);
    }
}