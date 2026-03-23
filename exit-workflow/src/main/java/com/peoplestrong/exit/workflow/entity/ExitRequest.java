package com.peoplestrong.exit.workflow.entity;

import com.peoplestrong.exit.workflow.enums.ExitStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Table(name = "exit_requests")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExitRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee manager;

    @Enumerated(EnumType.STRING)
    private ExitStatus status;

    private LocalDate resignationDate;
    private LocalDate lastWorkingDate;
    
    @Column(length = 1000)
    private String reason;

    @OneToOne(mappedBy = "exitRequest", cascade = CascadeType.ALL)
    private ExitChecklist checklist;
}
