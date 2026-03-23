package com.peoplestrong.exit.workflow.service;

import com.peoplestrong.exit.workflow.entity.ExitRequest;
import com.peoplestrong.exit.workflow.entity.TimelineEvent;
import com.peoplestrong.exit.workflow.enums.ExitStatus;
import com.peoplestrong.exit.workflow.repository.ExitRequestRepository;
import com.peoplestrong.exit.workflow.repository.TimelineEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExitScheduler {

    private final ExitRequestRepository requestRepo;
    private final TimelineEventRepository timelineRepo;

    // Run every day at midnight
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void autoCloseExits() {
        log.info("Running auto-close exits scheduler job...");
        LocalDate today = LocalDate.now();
        List<ExitRequest> pendingClosure = requestRepo.findByLastWorkingDateBeforeAndStatus(today, ExitStatus.APPROVED);
        
        for (ExitRequest req : pendingClosure) {
            req.setStatus(ExitStatus.COMPLETED);
            requestRepo.save(req);
            
            TimelineEvent event = TimelineEvent.builder()
                .exitRequest(req)
                .eventTitle("Exit Auto-Closed")
                .eventDescription("Exit workflow automatically closed as Last Working Date has passed")
                .createdAt(LocalDateTime.now())
                .build();
            timelineRepo.save(event);
            
            log.info("Auto-closed exit request ID: {}", req.getId());
        }
        log.info("Finished auto-close exits job. Processed: {} records", pendingClosure.size());
    }
}
