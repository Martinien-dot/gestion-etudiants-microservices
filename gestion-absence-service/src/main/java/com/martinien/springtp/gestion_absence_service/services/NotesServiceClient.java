package com.martinien.springtp.gestion_absence_service.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.martinien.springtp.gestion_absence_service.controllers.EtudiantNoteDTO;

import lombok.Data;

@FeignClient(name = "gestion-notes-service")
public interface NotesServiceClient {
    // Appelle l'endpoint défini dans le service 1
	@GetMapping("/api/notes/id/{id}")
	EtudiantNoteDTO getEtudiantById(@PathVariable("id") Long id); 
}
