package com.peoplestrong.exit.workflow.repository;

import com.peoplestrong.exit.workflow.entity.ExitChecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExitChecklistRepository extends JpaRepository<ExitChecklist, Long> {
    Optional<ExitChecklist> findByExitRequestId(Long exitRequestId);
}
