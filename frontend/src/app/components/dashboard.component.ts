// src/app/components/dashboard.component.ts

import { Component, OnInit } from '@angular/core';
import { AccountService } from '../services/account.service';
import { TransactionService } from '../services/transaction.service';
import { Account, Transaction } from '../models/banking.models';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  accounts: Account[] = [];
  selectedAccount: Account | null = null;
  transactions: Transaction[] = [];
  loading = false;
  error: string | null = null;

  // Transaction form data
  depositAmount: number = 0;
  withdrawalAmount: number = 0;
  transferAmount: number = 0;
  transferToAccount: string = '';
  description: string = '';

  constructor(
    private accountService: AccountService,
    private transactionService: TransactionService
  ) {}

  ngOnInit(): void {
    this.loadAccounts();
  }

  loadAccounts(): void {
    this.loading = true;
    this.error = null;
    
    this.accountService.getAllAccounts().subscribe({
      next: (accounts) => {
        this.accounts = accounts;
        if (accounts.length > 0) {
          this.selectAccount(accounts[0]);
        }
        this.loading = false;
      },
      error: (error) => {
        this.error = 'Failed to load accounts: ' + error.message;
        this.loading = false;
      }
    });
  }

  selectAccount(account: Account): void {
    this.selectedAccount = account;
    this.loadTransactions(account.accountId);
  }

  loadTransactions(accountId: number): void {
    this.transactionService.getTransactionsByAccountId(accountId).subscribe({
      next: (transactions) => {
        this.transactions = transactions.slice(0, 10); // Show last 10 transactions
      },
      error: (error) => {
        console.error('Failed to load transactions:', error);
      }
    });
  }

  performDeposit(): void {
    if (!this.selectedAccount || this.depositAmount <= 0) {
      alert('Please select an account and enter a valid amount');
      return;
    }

    this.transactionService.deposit({
      accountId: this.selectedAccount.accountId,
      amount: this.depositAmount,
      description: this.description || 'Deposit'
    }).subscribe({
      next: (transaction) => {
        alert('Deposit successful! Reference: ' + transaction.referenceNumber);
        this.depositAmount = 0;
        this.description = '';
        this.loadAccounts();
        this.loadTransactions(this.selectedAccount!.accountId);
      },
      error: (error) => {
        alert('Deposit failed: ' + error.error.message);
      }
    });
  }

  performWithdrawal(): void {
    if (!this.selectedAccount || this.withdrawalAmount <= 0) {
      alert('Please select an account and enter a valid amount');
      return;
    }

    this.transactionService.withdraw({
      accountId: this.selectedAccount.accountId,
      amount: this.withdrawalAmount,
      description: this.description || 'Withdrawal'
    }).subscribe({
      next: (transaction) => {
        alert('Withdrawal successful! Reference: ' + transaction.referenceNumber);
        this.withdrawalAmount = 0;
        this.description = '';
        this.loadAccounts();
        this.loadTransactions(this.selectedAccount!.accountId);
      },
      error: (error) => {
        alert('Withdrawal failed: ' + error.error.message);
      }
    });
  }

  performTransfer(): void {
    if (!this.selectedAccount || this.transferAmount <= 0 || !this.transferToAccount) {
      alert('Please fill in all transfer details');
      return;
    }

    this.transactionService.transfer({
      fromAccountId: this.selectedAccount.accountId,
      toAccountNumber: this.transferToAccount,
      amount: this.transferAmount,
      description: this.description || 'Fund Transfer'
    }).subscribe({
      next: (transaction) => {
        alert('Transfer successful! Reference: ' + transaction.referenceNumber);
        this.transferAmount = 0;
        this.transferToAccount = '';
        this.description = '';
        this.loadAccounts();
        this.loadTransactions(this.selectedAccount!.accountId);
      },
      error: (error) => {
        alert('Transfer failed: ' + error.error.message);
      }
    });
  }

  getTotalBalance(): number {
    return this.accounts.reduce((sum, account) => sum + account.balance, 0);
  }

  getAccountTypeClass(type: string): string {
    return type.toLowerCase().replace('_', '-');
  }

  getTransactionTypeClass(type: string): string {
    return type.toLowerCase();
  }

  formatCurrency(amount: number): string {
    return '₹' + amount.toLocaleString('en-IN', { minimumFractionDigits: 2 });
  }

  formatDate(dateString: string): string {
    return new Date(dateString).toLocaleString('en-IN');
  }
}
