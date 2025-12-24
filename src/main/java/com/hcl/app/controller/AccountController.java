package com.hcl.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.app.Entity.Account1;
import com.hcl.app.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService svc;

    public AccountController(AccountService svc) { this.svc = svc; }

    @PostMapping("/create")
    public ResponseEntity<Account1> create(@RequestParam String name, @RequestParam int balance) {
        return ResponseEntity.ok(svc.create(name, balance));
    }

    // start a shared read lock and hold for holdMillis milliseconds
    @GetMapping("/read-lock/{id}")
    public ResponseEntity<Account1> readLock(@PathVariable Long id,
                                            @RequestParam(defaultValue = "30000") long holdMillis) throws InterruptedException {
        Account1 a = svc.readWithShareLock(id, holdMillis);
        return ResponseEntity.ok(a);
    }

    // start a write lock and update balance by delta, hold for holdMillis
    @PostMapping("/write-lock/{id}")
    public ResponseEntity<Account1> writeLock(@PathVariable Long id,
                                             @RequestParam int delta,
                                             @RequestParam(defaultValue = "10000") long holdMillis) throws InterruptedException {
        Account1 a = svc.updateWithWriteLock(id, delta, holdMillis);
        return ResponseEntity.ok(a);
    }
}
