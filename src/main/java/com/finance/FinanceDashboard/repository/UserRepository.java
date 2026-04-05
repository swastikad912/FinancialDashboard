package com.finance.FinanceDashboard.repository;

import com.finance.FinanceDashboard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
