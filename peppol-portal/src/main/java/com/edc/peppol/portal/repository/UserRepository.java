package com.edc.peppol.portal.repository;

import com.edc.peppol.portal.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
