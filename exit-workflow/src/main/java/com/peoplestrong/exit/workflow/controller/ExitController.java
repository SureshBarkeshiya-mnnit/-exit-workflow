package com.peoplestrong.exit.workflow.controller;

import com.peoplestrong.exit.workflow.dto.ExitWorkflowDtos.*;
import com.peoplestrong.exit.workflow.enums.DocumentType;
import com.peoplestrong.exit.workflow.service.ExitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/exits")
@RequiredArgsConstructor
public class ExitController {

    private final ExitService exitService;

    @PostMapping
    public ResponseEntity<Long> create(@RequestBody CreateRequest request) {
        Long id = exitService.createExitRequest(request);
        return ResponseEntity.ok(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExitDetails> getDetails(@PathVariable Long id) {
        return ResponseEntity.ok(exitService.getDetails(id));
    }

    @PutMapping("/{id}/approve/manager")
    public ResponseEntity<Void> approveByManager(@PathVariable Long id) {
        exitService.approveByManager(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/approve/hr")
    public ResponseEntity<Void> approveByHR(@PathVariable Long id) {
        exitService.approveByHR(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/checklist")
    public ResponseEntity<Void> updateChecklist(@PathVariable Long id, @RequestBody ChecklistUpdate update) {
        exitService.updateChecklist(id, update);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/documents")
    public ResponseEntity<Void> uploadDocument(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") DocumentType type) throws IOException {

        // Basic local file storage
        String folderPath = "uploads/" + id;
        Path path = Paths.get(folderPath);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }

        String filename = file.getOriginalFilename();
        if (filename == null || filename.isEmpty()) {
            filename = "upload_" + System.currentTimeMillis();
        }
        
        Path filePath = path.resolve(filename).toAbsolutePath();
        Files.copy(file.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        exitService.addDocument(id, filename, filePath.toString(), type);

        return ResponseEntity.ok().build();
    }
}
