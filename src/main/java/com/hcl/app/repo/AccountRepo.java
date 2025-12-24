package com.hcl.app.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hcl.app.Entity.Account1;

import jakarta.persistence.LockModeType;

public interface AccountRepo extends JpaRepository<Account1, Long> {

    @Lock(LockModeType.PESSIMISTIC_READ)
    @Query("select a from Account1 a where a.id = :id")
    Optional<Account1> findByIdForRead(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from Account1 a where a.id = :id")
    Optional<Account1> findByIdForWrite(@Param("id") Long id);
}
