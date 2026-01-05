// src/app/models/banking.models.ts

export interface User {
  userId: number;
  username: string;
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber?: string;
  dateOfBirth?: string;
  address?: string;
  city?: string;
  state?: string;
  zipCode?: string;
  country?: string;
  isActive: boolean;
  isVerified: boolean;
  createdAt: string;
}

export interface Account {
  accountId: number;
  accountNumber: string;
  accountType: 'SAVINGS' | 'CURRENT' | 'FIXED_DEPOSIT';
  balance: number;
  currency: string;
  status: 'ACTIVE' | 'INACTIVE' | 'FROZEN' | 'CLOSED';
  interestRate: number;
  overdraftLimit: number;
  minimumBalance: number;
  createdAt: string;
  user?: UserSummary;
}

export interface Transaction {
  transactionId: number;
  referenceNumber: string;
  transactionType: 'DEPOSIT' | 'WITHDRAWAL' | 'TRANSFER' | 'PAYMENT' | 'INTEREST';
  amount: number;
  currency: string;
  description?: string;
  status: 'PENDING' | 'COMPLETED' | 'FAILED' | 'REVERSED';
  balanceAfter: number;
  transactionDate: string;
  fromAccount?: AccountSummary;
  toAccount?: AccountSummary;
}

export interface UserSummary {
  userId: number;
  username: string;
  fullName: string;
  email: string;
}

export interface AccountSummary {
  accountId: number;
  accountNumber: string;
  accountType: string;
}

export interface CreateAccountRequest {
  userId: number;
  accountType: string;
  initialDeposit?: number;
  overdraftLimit?: number;
}

export interface DepositRequest {
  accountId: number;
  amount: number;
  description?: string;
}

export interface WithdrawalRequest {
  accountId: number;
  amount: number;
  description?: string;
}

export interface TransferRequest {
  fromAccountId: number;
  toAccountNumber: string;
  amount: number;
  description?: string;
}

export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
  timestamp: string;
}

export interface DashboardData {
  totalAccounts: number;
  totalBalance: number;
  totalTransactions: number;
  monthlyCredits: number;
  monthlyDebits: number;
  recentAccounts: Account[];
  recentTransactions: Transaction[];
}
