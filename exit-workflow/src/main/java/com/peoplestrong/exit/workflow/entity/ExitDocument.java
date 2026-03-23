package com.peoplestrong.exit.workflow.entity;

import com.peoplestrong.exit.workflow.enums.DocumentType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exit_documents")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExitDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exit_request_id")
    private ExitRequest exitRequest;

    private String fileName;
    private String fileUrl; // Path to local storage

    @Enumerated(EnumType.STRING)
    private DocumentType documentType;
}
