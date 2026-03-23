package com.peoplestrong.exit.workflow.service;

import com.peoplestrong.exit.workflow.dto.ExitWorkflowDtos.*;
import com.peoplestrong.exit.workflow.entity.*;
import com.peoplestrong.exit.workflow.enums.DocumentType;
import com.peoplestrong.exit.workflow.enums.ExitStatus;
import com.peoplestrong.exit.workflow.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExitService {

    private final ExitRequestRepository requestRepo;
    private final EmployeeRepository employeeRepo;
    private final ExitChecklistRepository checklistRepo;
    private final TimelineEventRepository timelineRepo;
    private final ExitDocumentRepository docRepo;

    @Transactional
    public Long createExitRequest(CreateRequest req) {
        Employee employee = employeeRepo.findById(req.getEmployeeId()).orElseThrow();
        Employee manager = employeeRepo.findById(req.getManagerId()).orElseThrow();
        
        ExitRequest exitReq = ExitRequest.builder()
            .employee(employee)
            .manager(manager)
            .reason(req.getReason())
            .resignationDate(req.getResignationDate())
            .lastWorkingDate(req.getLastWorkingDate() != null ? req.getLastWorkingDate() : req.getResignationDate().plusDays(30))
            .status(ExitStatus.PENDING_MANAGER)
            .build();
            
        requestRepo.save(exitReq);
        
        ExitChecklist checklist = ExitChecklist.builder()
            .exitRequest(exitReq)
            .build();
        checklistRepo.save(checklist);
        
        addTimelineEvent(exitReq, "Request Created", "Exit request initiated for employee " + employee.getName());
        return exitReq.getId();
    }

    @Transactional
    public void approveByManager(Long id) {
        ExitRequest req = requestRepo.findById(id).orElseThrow();
        if (req.getStatus() == ExitStatus.PENDING_MANAGER) {
            req.setStatus(ExitStatus.PENDING_HR);
            requestRepo.save(req);
            addTimelineEvent(req, "Manager Approved", "Manager approved the exit request");
        }
    }

    @Transactional
    public void approveByHR(Long id) {
        ExitRequest req = requestRepo.findById(id).orElseThrow();
        if (req.getStatus() == ExitStatus.PENDING_HR) {
            req.setStatus(ExitStatus.APPROVED);
            requestRepo.save(req);
            addTimelineEvent(req, "HR Approved", "HR fully approved the exit request pending last working date");
        }
    }

    @Transactional
    public void updateChecklist(Long id, ChecklistUpdate update) {
        ExitChecklist cl = checklistRepo.findByExitRequestId(id).orElseThrow();
        cl.setLaptopReturned(update.isLaptopReturned());
        cl.setIdCardReturned(update.isIdCardReturned());
        cl.setKnowledgeTransferDone(update.isKnowledgeTransferDone());
        cl.setClearedBy(update.getClearedById());
        checklistRepo.save(cl);
        addTimelineEvent(cl.getExitRequest(), "Checklist Updated", "Exit checklist items updated");
    }

    @Transactional
    public void addDocument(Long id, String fileName, String fileUrl, DocumentType docType) {
        ExitRequest req = requestRepo.findById(id).orElseThrow();
        ExitDocument doc = ExitDocument.builder()
            .exitRequest(req)
            .fileName(fileName)
            .fileUrl(fileUrl)
            .documentType(docType)
            .build();
        docRepo.save(doc);
        addTimelineEvent(req, "Document Uploaded", "Document " + fileName + " uploaded as " + docType);
    }

    public ExitDetails getDetails(Long id) {
        ExitRequest req = requestRepo.findById(id).orElseThrow();
        ExitDetails details = new ExitDetails();
        details.setId(req.getId());
        details.setEmployeeId(req.getEmployee().getId());
        details.setManagerId(req.getManager().getId());
        details.setStatus(req.getStatus());
        details.setReason(req.getReason());
        details.setResignationDate(req.getResignationDate());
        details.setLastWorkingDate(req.getLastWorkingDate());
        
        checklistRepo.findByExitRequestId(id).ifPresent(cl -> {
            ChecklistUpdate clDto = new ChecklistUpdate();
            clDto.setLaptopReturned(cl.isLaptopReturned());
            clDto.setIdCardReturned(cl.isIdCardReturned());
            clDto.setKnowledgeTransferDone(cl.isKnowledgeTransferDone());
            clDto.setClearedById(cl.getClearedBy());
            details.setChecklist(clDto);
        });
        
        List<DocumentDto> docs = docRepo.findByExitRequestId(id).stream().map(d -> {
            DocumentDto dto = new DocumentDto();
            dto.setId(d.getId());
            dto.setFileName(d.getFileName());
            dto.setDocumentType(d.getDocumentType().name());
            dto.setFileUrl(d.getFileUrl());
            return dto;
        }).collect(Collectors.toList());
        details.setDocuments(docs);
        
        List<TimelineDto> timeline = timelineRepo.findByExitRequestIdOrderByCreatedAtDesc(id).stream().map(t -> {
            TimelineDto dto = new TimelineDto();
            dto.setEventTitle(t.getEventTitle());
            dto.setEventDescription(t.getEventDescription());
            dto.setCreatedAt(t.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
        details.setTimeline(timeline);
        
        return details;
    }

    private void addTimelineEvent(ExitRequest req, String title, String desc) {
        TimelineEvent event = TimelineEvent.builder()
            .exitRequest(req)
            .eventTitle(title)
            .eventDescription(desc)
            .createdAt(LocalDateTime.now())
            .build();
        timelineRepo.save(event);
    }
}
