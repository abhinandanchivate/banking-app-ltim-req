package com.learnlytica.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

// ========== Authentication DTOs ==========
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class LoginRequest {
    @NotBlank(message = "Username or email is required")
    private String usernameOrEmail;
    
    @NotBlank(message = "Password is required")
    private String password;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class LoginResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long userId;
    private String username;
    private String email;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class RegisterRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50)
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}

// ========== User DTOs ==========
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class UserResponse {
    private Long userId;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private Boolean isActive;
    private Boolean isVerified;
    private LocalDateTime createdAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class UpdateUserRequest {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String zipCode;
}

// ========== Account DTOs ==========
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class CreateAccountRequest {
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotBlank(message = "Account type is required")
    private String accountType; // SAVINGS, CURRENT, FIXED_DEPOSIT
    
    private BigDecimal initialDeposit;
    private BigDecimal overdraftLimit;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class AccountResponse {
    private Long accountId;
    private String accountNumber;
    private String accountType;
    private BigDecimal balance;
    private String currency;
    private String status;
    private BigDecimal interestRate;
    private BigDecimal overdraftLimit;
    private BigDecimal minimumBalance;
    private LocalDateTime createdAt;
    private UserSummary user;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class UserSummary {
    private Long userId;
    private String username;
    private String fullName;
    private String email;
}

// ========== Transaction DTOs ==========
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class DepositRequest {
    @NotNull(message = "Account ID is required")
    private Long accountId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;
    
    private String description;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class WithdrawalRequest {
    @NotNull(message = "Account ID is required")
    private Long accountId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;
    
    private String description;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class TransferRequest {
    @NotNull(message = "From account ID is required")
    private Long fromAccountId;
    
    @NotNull(message = "To account number is required")
    private String toAccountNumber;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;
    
    private String description;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class TransactionResponse {
    private Long transactionId;
    private String referenceNumber;
    private String transactionType;
    private BigDecimal amount;
    private String currency;
    private String description;
    private String status;
    private BigDecimal balanceAfter;
    private LocalDateTime transactionDate;
    private AccountSummary fromAccount;
    private AccountSummary toAccount;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class AccountSummary {
    private Long accountId;
    private String accountNumber;
    private String accountType;
}

// ========== Common DTOs ==========
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;
    
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class DashboardResponse {
    private Long totalAccounts;
    private BigDecimal totalBalance;
    private Long totalTransactions;
    private BigDecimal monthlyCredits;
    private BigDecimal monthlyDebits;
    private java.util.List<AccountResponse> recentAccounts;
    private java.util.List<TransactionResponse> recentTransactions;
}
