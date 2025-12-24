package com.hcl.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hcl.app.Entity.Account1;
import com.hcl.app.repo.AccountRepo;

@Service
public class AccountService {

    private final AccountRepo repo;

    public AccountService(AccountRepo repo) {
        this.repo = repo;
    }

    // PESSIMISTIC_READ: holds a shared lock while sleeping
    @Transactional
    public Account1 readWithShareLock(Long id, long holdMillis) throws InterruptedException {
        Account1 a = repo.findByIdForRead(id)
                .orElseThrow(() -> new RuntimeException("Account not found: " + id));
        // simulate long processing while holding the lock
        Thread.sleep(holdMillis);
        return a;
    }

    // PESSIMISTIC_WRITE: holds exclusive lock while updating and sleeping
    @Transactional
    public Account1 updateWithWriteLock(Long id, int delta, long holdMillis) throws InterruptedException {
        Account1 a = repo.findByIdForWrite(id)
                .orElseThrow(() -> new RuntimeException("Account not found: " + id));
        a.setBalance(a.getBalance() + delta);
        // save (optional, flush will happen on commit)
        repo.save(a);
        Thread.sleep(holdMillis);
        return a;
    }

    @Transactional
    public Account1 create(String name, int balance) {
        return repo.save(new Account1(name, balance));
    }
}