package com.peoplestrong.exit.workflow.repository;

import com.peoplestrong.exit.workflow.entity.ExitDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExitDocumentRepository extends JpaRepository<ExitDocument, Long> {
    List<ExitDocument> findByExitRequestId(Long exitRequestId);
}
