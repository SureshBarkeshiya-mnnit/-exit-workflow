package com.peoplestrong.exit.workflow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exit_checklists")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExitChecklist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exit_request_id")
    private ExitRequest exitRequest;

    private boolean laptopReturned;
    private boolean idCardReturned;
    private boolean knowledgeTransferDone;

    @Column(name = "cleared_by_id")
    private Long clearedBy; // ID of the HR/Manager who cleared it
}
