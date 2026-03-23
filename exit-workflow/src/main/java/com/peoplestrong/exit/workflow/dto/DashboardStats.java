package com.peoplestrong.exit.workflow.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class DashboardStats {
    private long pendingApprovals;
    private long exitsThisWeek;
    private long completedExits;
}
