package com.microjob.microjob_exchange.repository;

import com.microjob.microjob_exchange.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
