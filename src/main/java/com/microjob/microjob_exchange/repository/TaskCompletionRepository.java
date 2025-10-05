package com.microjob.microjob_exchange.repository;

import com.microjob.microjob_exchange.model.TaskCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskCompletionRepository extends JpaRepository<TaskCompletion, Long> {
}
