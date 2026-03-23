package com.peoplestrong.exit.workflow.service;

import com.peoplestrong.exit.workflow.dto.DashboardStats;
import com.peoplestrong.exit.workflow.enums.ExitStatus;
import com.peoplestrong.exit.workflow.repository.ExitRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ExitRequestRepository requestRepo;

    public DashboardStats getStats() {
        long pendingManager = requestRepo.countByStatus(ExitStatus.PENDING_MANAGER);
        long pendingHR = requestRepo.countByStatus(ExitStatus.PENDING_HR);
        long completed = requestRepo.countByStatus(ExitStatus.COMPLETED);
        
        // Count exits happening this week
        LocalDate startOfWeek = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate endOfWeek = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        
        long exitsThisWeek = requestRepo.findAll().stream()
            .filter(r -> r.getLastWorkingDate() != null)
            .filter(r -> !r.getLastWorkingDate().isBefore(startOfWeek) && !r.getLastWorkingDate().isAfter(endOfWeek))
            .count();
            
        return DashboardStats.builder()
            .pendingApprovals(pendingManager + pendingHR)
            .exitsThisWeek(exitsThisWeek)
            .completedExits(completed)
            .build();
    }
}
