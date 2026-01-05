package com.learnlytica.banking.service;

import com.learnlytica.banking.dto.*;
import com.learnlytica.banking.entity.Account;
import com.learnlytica.banking.entity.Account.AccountStatus;
import com.learnlytica.banking.entity.Account.AccountType;
import com.learnlytica.banking.entity.Transaction;
import com.learnlytica.banking.entity.User;
import com.learnlytica.banking.exception.ResourceNotFoundException;
import com.learnlytica.banking.repository.AccountRepository;
import com.learnlytica.banking.repository.TransactionRepository;
import com.learnlytica.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public AccountResponse createAccount(CreateAccountRequest request) {
        log.info("Creating new account for user ID: {}", request.getUserId());
        
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + request.getUserId()));

        // Generate unique account number
        String accountNumber = generateAccountNumber();
        
        // Create account
        Account account = Account.builder()
                .user(user)
                .accountNumber(accountNumber)
                .accountType(AccountType.valueOf(request.getAccountType()))
                .balance(BigDecimal.ZERO)
                .status(AccountStatus.ACTIVE)
                .interestRate(getInterestRateForType(request.getAccountType()))
                .overdraftLimit(request.getOverdraftLimit() != null ? request.getOverdraftLimit() : BigDecimal.ZERO)
                .minimumBalance(new BigDecimal("1000.00"))
                .build();

        account = accountRepository.save(account);
        log.info("Account created successfully: {}", accountNumber);

        // If initial deposit is provided, create deposit transaction
        if (request.getInitialDeposit() != null && request.getInitialDeposit().compareTo(BigDecimal.ZERO) > 0) {
            Transaction depositTransaction = Transaction.builder()
                    .toAccount(account)
                    .transactionType(Transaction.TransactionType.DEPOSIT)
                    .amount(request.getInitialDeposit())
                    .description("Initial deposit")
                    .status(Transaction.TransactionStatus.COMPLETED)
                    .createdBy(user)
                    .build();

            account.credit(request.getInitialDeposit());
            depositTransaction.setBalanceAfter(account.getBalance());
            
            transactionRepository.save(depositTransaction);
            accountRepository.save(account);
            
            log.info("Initial deposit of {} completed for account: {}", request.getInitialDeposit(), accountNumber);
        }

        return mapToAccountResponse(account);
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long accountId) {
        log.debug("Fetching account with ID: {}", accountId);
        Account account = accountRepository.findByIdWithUser(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
        return mapToAccountResponse(account);
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountByNumber(String accountNumber) {
        log.debug("Fetching account with number: {}", accountNumber);
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with number: " + accountNumber));
        return mapToAccountResponse(account);
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAccountsByUserId(Long userId) {
        log.debug("Fetching accounts for user ID: {}", userId);
        List<Account> accounts = accountRepository.findByUser_UserId(userId);
        return accounts.stream()
                .map(this::mapToAccountResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAllAccounts() {
        log.debug("Fetching all accounts");
        return accountRepository.findAll().stream()
                .map(this::mapToAccountResponse)
                .collect(Collectors.toList());
    }

    public AccountResponse updateAccountStatus(Long accountId, String status) {
        log.info("Updating status for account ID: {} to: {}", accountId, status);
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));

        account.setStatus(AccountStatus.valueOf(status));
        account = accountRepository.save(account);
        
        log.info("Account status updated successfully");
        return mapToAccountResponse(account);
    }

    @Transactional(readOnly = true)
    public BigDecimal getAccountBalance(Long accountId) {
        log.debug("Fetching balance for account ID: {}", accountId);
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
        return account.getBalance();
    }

    private String generateAccountNumber() {
        Random random = new Random();
        String accountNumber;
        do {
            // Generate account number: ACC + 1 digit + 15 random digits
            accountNumber = "ACC1" + String.format("%015d", Math.abs(random.nextLong() % 1000000000000000L));
        } while (accountRepository.existsByAccountNumber(accountNumber));
        return accountNumber;
    }

    private BigDecimal getInterestRateForType(String accountType) {
        return switch (accountType) {
            case "SAVINGS" -> new BigDecimal("4.00");
            case "FIXED_DEPOSIT" -> new BigDecimal("6.50");
            default -> BigDecimal.ZERO;
        };
    }

    private AccountResponse mapToAccountResponse(Account account) {
        return AccountResponse.builder()
                .accountId(account.getAccountId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType().name())
                .balance(account.getBalance())
                .currency(account.getCurrency())
                .status(account.getStatus().name())
                .interestRate(account.getInterestRate())
                .overdraftLimit(account.getOverdraftLimit())
                .minimumBalance(account.getMinimumBalance())
                .createdAt(account.getCreatedAt())
                .user(UserSummary.builder()
                        .userId(account.getUser().getUserId())
                        .username(account.getUser().getUsername())
                        .fullName(account.getUser().getFullName())
                        .email(account.getUser().getEmail())
                        .build())
                .build();
    }
}
