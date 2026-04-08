package com.albertogalvez.Login.repository;

import com.albertogalvez.Login.model.task;
import com.albertogalvez.Login.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<task, Long> {
    List<task> findByUserAndCompletedOrderByCreatedAtDesc(user user, boolean completed);
    List<task> findByUserOrderByCreatedAtDesc(user user);
}