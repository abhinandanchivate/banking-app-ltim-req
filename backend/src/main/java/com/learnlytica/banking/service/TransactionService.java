package com.learnlytica.banking.service;

import com.learnlytica.banking.dto.*;
import com.learnlytica.banking.entity.Account;
import com.learnlytica.banking.entity.Transaction;
import com.learnlytica.banking.entity.Transaction.TransactionStatus;
import com.learnlytica.banking.entity.Transaction.TransactionType;
import com.learnlytica.banking.exception.InsufficientFundsException;
import com.learnlytica.banking.exception.InvalidTransactionException;
import com.learnlytica.banking.exception.ResourceNotFoundException;
import com.learnlytica.banking.repository.AccountRepository;
import com.learnlytica.banking.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionResponse deposit(DepositRequest request) {
        log.info("Processing deposit of {} for account ID: {}", request.getAmount(), request.getAccountId());
        
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + request.getAccountId()));

        if (!account.isActive()) {
            throw new InvalidTransactionException("Account is not active");
        }

        // Create transaction
        Transaction transaction = Transaction.builder()
                .toAccount(account)
                .transactionType(TransactionType.DEPOSIT)
                .amount(request.getAmount())
                .description(request.getDescription() != null ? request.getDescription() : "Deposit")
                .status(TransactionStatus.COMPLETED)
                .createdBy(account.getUser())
                .build();

        // Update account balance
        account.credit(request.getAmount());
        transaction.setBalanceAfter(account.getBalance());

        transactionRepository.save(transaction);
        accountRepository.save(account);

        log.info("Deposit completed successfully. Reference: {}", transaction.getReferenceNumber());
        return mapToTransactionResponse(transaction);
    }

    public TransactionResponse withdraw(WithdrawalRequest request) {
        log.info("Processing withdrawal of {} from account ID: {}", request.getAmount(), request.getAccountId());
        
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + request.getAccountId()));

        if (!account.isActive()) {
            throw new InvalidTransactionException("Account is not active");
        }

        if (!account.hasSufficientBalance(request.getAmount())) {
            throw new InsufficientFundsException("Insufficient funds in account");
        }

        // Create transaction
        Transaction transaction = Transaction.builder()
                .fromAccount(account)
                .transactionType(TransactionType.WITHDRAWAL)
                .amount(request.getAmount())
                .description(request.getDescription() != null ? request.getDescription() : "Withdrawal")
                .status(TransactionStatus.COMPLETED)
                .createdBy(account.getUser())
                .build();

        // Update account balance
        account.debit(request.getAmount());
        transaction.setBalanceAfter(account.getBalance());

        transactionRepository.save(transaction);
        accountRepository.save(account);

        log.info("Withdrawal completed successfully. Reference: {}", transaction.getReferenceNumber());
        return mapToTransactionResponse(transaction);
    }

    public TransactionResponse transfer(TransferRequest request) {
        log.info("Processing transfer of {} from account ID: {} to account: {}", 
                request.getAmount(), request.getFromAccountId(), request.getToAccountNumber());
        
        // Get source account
        Account fromAccount = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Source account not found"));

        // Get destination account
        Account toAccount = accountRepository.findByAccountNumber(request.getToAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Destination account not found with number: " + request.getToAccountNumber()));

        // Validations
        if (!fromAccount.isActive() || !toAccount.isActive()) {
            throw new InvalidTransactionException("One or both accounts are not active");
        }

        if (fromAccount.getAccountId().equals(toAccount.getAccountId())) {
            throw new InvalidTransactionException("Cannot transfer to the same account");
        }

        if (!fromAccount.hasSufficientBalance(request.getAmount())) {
            throw new InsufficientFundsException("Insufficient funds in source account");
        }

        // Create transaction
        Transaction transaction = Transaction.builder()
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .transactionType(TransactionType.TRANSFER)
                .amount(request.getAmount())
                .description(request.getDescription() != null ? request.getDescription() : "Fund Transfer")
                .status(TransactionStatus.COMPLETED)
                .createdBy(fromAccount.getUser())
                .build();

        // Update account balances
        fromAccount.debit(request.getAmount());
        toAccount.credit(request.getAmount());
        transaction.setBalanceAfter(fromAccount.getBalance());

        transactionRepository.save(transaction);
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        log.info("Transfer completed successfully. Reference: {}", transaction.getReferenceNumber());
        return mapToTransactionResponse(transaction);
    }

    @Transactional(readOnly = true)
    public TransactionResponse getTransactionById(Long transactionId) {
        log.debug("Fetching transaction with ID: {}", transactionId);
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with ID: " + transactionId));
        return mapToTransactionResponse(transaction);
    }

    @Transactional(readOnly = true)
    public TransactionResponse getTransactionByReference(String referenceNumber) {
        log.debug("Fetching transaction with reference: {}", referenceNumber);
        Transaction transaction = transactionRepository.findByReferenceNumber(referenceNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with reference: " + referenceNumber));
        return mapToTransactionResponse(transaction);
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionsByAccountId(Long accountId) {
        log.debug("Fetching transactions for account ID: {}", accountId);
        List<Transaction> transactions = transactionRepository.findByAccountId(accountId);
        return transactions.stream()
                .map(this::mapToTransactionResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionsByAccountIdAndDateRange(
            Long accountId, LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("Fetching transactions for account ID: {} between {} and {}", accountId, startDate, endDate);
        List<Transaction> transactions = transactionRepository.findByAccountIdAndDateRange(accountId, startDate, endDate);
        return transactions.stream()
                .map(this::mapToTransactionResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<TransactionResponse> getTransactionsByAccountIdPaginated(Long accountId, Pageable pageable) {
        log.debug("Fetching paginated transactions for account ID: {}", accountId);
        return transactionRepository.findByAccountId(accountId, pageable)
                .map(this::mapToTransactionResponse);
    }

    private TransactionResponse mapToTransactionResponse(Transaction transaction) {
        TransactionResponse.TransactionResponseBuilder builder = TransactionResponse.builder()
                .transactionId(transaction.getTransactionId())
                .referenceNumber(transaction.getReferenceNumber())
                .transactionType(transaction.getTransactionType().name())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .description(transaction.getDescription())
                .status(transaction.getStatus().name())
                .balanceAfter(transaction.getBalanceAfter())
                .transactionDate(transaction.getTransactionDate());

        if (transaction.getFromAccount() != null) {
            builder.fromAccount(AccountSummary.builder()
                    .accountId(transaction.getFromAccount().getAccountId())
                    .accountNumber(transaction.getFromAccount().getAccountNumber())
                    .accountType(transaction.getFromAccount().getAccountType().name())
                    .build());
        }

        if (transaction.getToAccount() != null) {
            builder.toAccount(AccountSummary.builder()
                    .accountId(transaction.getToAccount().getAccountId())
                    .accountNumber(transaction.getToAccount().getAccountNumber())
                    .accountType(transaction.getToAccount().getAccountType().name())
                    .build());
        }

        return builder.build();
    }
}
