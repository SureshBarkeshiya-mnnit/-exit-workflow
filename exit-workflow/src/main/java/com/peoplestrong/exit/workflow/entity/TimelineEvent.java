package com.peoplestrong.exit.workflow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "timeline_events")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TimelineEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exit_request_id")
    private ExitRequest exitRequest;

    private String eventTitle;
    
    @Column(length = 500)
    private String eventDescription;

    private LocalDateTime createdAt;
}
