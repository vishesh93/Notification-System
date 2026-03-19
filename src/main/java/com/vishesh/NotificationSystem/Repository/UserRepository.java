package com.vishesh.NotificationSystem.Repository;

import com.vishesh.NotificationSystem.Entity.Appuser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<Appuser, Long> {

    Appuser findByUsername(String username);
}
