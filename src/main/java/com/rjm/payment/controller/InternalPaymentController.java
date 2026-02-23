package com.rjm.payment.controller;

import com.rjm.payment.model.InternalSubscriptionAccount;
import com.rjm.payment.repository.InternalSubscriptionAccountRepository;
import com.rjm.payment.security.EncryptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments/internal")
@RequiredArgsConstructor
public class InternalPaymentController {

    private final InternalSubscriptionAccountRepository accountRepository;
    private final EncryptionService encryptionService;

    @PostMapping("/accounts")
    public ResponseEntity<InternalSubscriptionAccount> addAccount(@RequestBody InternalSubscriptionAccount account) {
        // Encrypt account number before saving
        account.setAccountNumber(encryptionService.encrypt(account.getAccountNumber()));
        return ResponseEntity.ok(accountRepository.save(account));
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<InternalSubscriptionAccount>> getAllAccounts() {
        List<InternalSubscriptionAccount> accounts = accountRepository.findAll();
        // Decrypt for viewing (Careful in real prod, usually mask it)
        accounts.forEach(a -> a.setAccountNumber(encryptionService.decrypt(a.getAccountNumber())));
        return ResponseEntity.ok(accounts);
    }

    @PostMapping("/accounts/{id}/set-default")
    public ResponseEntity<Void> setDefault(@PathVariable Long id) {
        accountRepository.findAll().forEach(a -> {
            a.setDefault(a.getId().equals(id));
            accountRepository.save(a);
        });
        return ResponseEntity.ok().build();
    }

    @GetMapping("/accounts/default")
    public ResponseEntity<InternalSubscriptionAccount> getDefault() {
        return accountRepository.findByIsDefaultTrue()
                .map(a -> {
                    a.setAccountNumber(encryptionService.decrypt(a.getAccountNumber()));
                    return ResponseEntity.ok(a);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
