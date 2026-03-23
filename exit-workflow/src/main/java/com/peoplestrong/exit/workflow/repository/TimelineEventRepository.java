package com.peoplestrong.exit.workflow.repository;

import com.peoplestrong.exit.workflow.entity.TimelineEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimelineEventRepository extends JpaRepository<TimelineEvent, Long> {
    List<TimelineEvent> findByExitRequestIdOrderByCreatedAtDesc(Long exitRequestId);
}
