package com.learnlytica.banking.repository;

import com.learnlytica.banking.entity.Account;
import com.learnlytica.banking.entity.Account.AccountStatus;
import com.learnlytica.banking.entity.Account.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByUser_UserId(Long userId);

    List<Account> findByAccountType(AccountType accountType);

    List<Account> findByStatus(AccountStatus status);

    Boolean existsByAccountNumber(String accountNumber);

    @Query("SELECT a FROM Account a WHERE a.user.userId = :userId AND a.status = :status")
    List<Account> findByUserIdAndStatus(@Param("userId") Long userId, 
                                        @Param("status") AccountStatus status);

    @Query("SELECT a FROM Account a WHERE a.balance < a.minimumBalance AND a.status = 'ACTIVE'")
    List<Account> findAccountsBelowMinimumBalance();

    @Query("SELECT SUM(a.balance) FROM Account a WHERE a.user.userId = :userId AND a.status = 'ACTIVE'")
    BigDecimal getTotalBalanceByUserId(@Param("userId") Long userId);

    @Query("SELECT a FROM Account a LEFT JOIN FETCH a.user WHERE a.accountId = :accountId")
    Optional<Account> findByIdWithUser(@Param("accountId") Long accountId);

    @Query("SELECT COUNT(a) FROM Account a WHERE a.user.userId = :userId AND a.status = 'ACTIVE'")
    Long countActiveAccountsByUserId(@Param("userId") Long userId);

    @Query("SELECT a FROM Account a WHERE a.accountType = :accountType AND a.status = 'ACTIVE'")
    List<Account> findActiveAccountsByType(@Param("accountType") AccountType accountType);
}
