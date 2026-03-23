package com.peoplestrong.exit.workflow.dto;

import com.peoplestrong.exit.workflow.enums.ExitStatus;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ExitWorkflowDtos {
    
    @Data
    public static class CreateRequest {
        private Long employeeId;
        private Long managerId;
        private String reason;
        private LocalDate resignationDate;
        private LocalDate lastWorkingDate;
    }
    
    @Data
    public static class ChecklistUpdate {
        private boolean laptopReturned;
        private boolean idCardReturned;
        private boolean knowledgeTransferDone;
        private Long clearedById;
    }
    
    @Data
    public static class ExitDetails {
        private Long id;
        private Long employeeId;
        private Long managerId;
        private ExitStatus status;
        private String reason;
        private LocalDate resignationDate;
        private LocalDate lastWorkingDate;
        private ChecklistUpdate checklist;
        private List<DocumentDto> documents;
        private List<TimelineDto> timeline;
    }
    
    @Data
    public static class DocumentDto {
        private Long id;
        private String fileName;
        private String documentType;
        private String fileUrl;
    }
    
    @Data
    public static class TimelineDto {
        private String eventTitle;
        private String eventDescription;
        private LocalDateTime createdAt;
    }
}
