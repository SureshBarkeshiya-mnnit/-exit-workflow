package com.peoplestrong.exit.workflow.repository;

import com.peoplestrong.exit.workflow.entity.ExitRequest;
import com.peoplestrong.exit.workflow.enums.ExitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExitRequestRepository extends JpaRepository<ExitRequest, Long> {
    List<ExitRequest> findByStatus(ExitStatus status);
    List<ExitRequest> findByLastWorkingDateBeforeAndStatus(LocalDate date, ExitStatus status);
    long countByStatus(ExitStatus status);
}
