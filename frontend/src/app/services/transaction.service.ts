// src/app/services/transaction.service.ts

import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { 
  Transaction,
  DepositRequest,
  WithdrawalRequest,
  TransferRequest,
  ApiResponse 
} from '../models/banking.models';

@Injectable({
  providedIn: 'root'
})
export class TransactionService {
  private apiUrl = 'http://localhost:8080/api/transactions';

  constructor(private http: HttpClient) {}

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Content-Type': 'application/json'
    });
  }

  deposit(request: DepositRequest): Observable<Transaction> {
    return this.http.post<ApiResponse<Transaction>>(
      `${this.apiUrl}/deposit`,
      request,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  withdraw(request: WithdrawalRequest): Observable<Transaction> {
    return this.http.post<ApiResponse<Transaction>>(
      `${this.apiUrl}/withdraw`,
      request,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  transfer(request: TransferRequest): Observable<Transaction> {
    return this.http.post<ApiResponse<Transaction>>(
      `${this.apiUrl}/transfer`,
      request,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  getTransactionById(id: number): Observable<Transaction> {
    return this.http.get<ApiResponse<Transaction>>(
      `${this.apiUrl}/${id}`,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  getTransactionByReference(referenceNumber: string): Observable<Transaction> {
    return this.http.get<ApiResponse<Transaction>>(
      `${this.apiUrl}/reference/${referenceNumber}`,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  getTransactionsByAccountId(accountId: number): Observable<Transaction[]> {
    return this.http.get<ApiResponse<Transaction[]>>(
      `${this.apiUrl}/account/${accountId}`,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  getTransactionsByDateRange(
    accountId: number,
    startDate: string,
    endDate: string
  ): Observable<Transaction[]> {
    const params = `startDate=${startDate}&endDate=${endDate}`;
    return this.http.get<ApiResponse<Transaction[]>>(
      `${this.apiUrl}/account/${accountId}/date-range?${params}`,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }
}
