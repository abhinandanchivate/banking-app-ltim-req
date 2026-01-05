// src/app/services/account.service.ts

import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { 
  Account, 
  CreateAccountRequest, 
  ApiResponse 
} from '../models/banking.models';

@Injectable({
  providedIn: 'root'
})
export class AccountService {
  private apiUrl = 'http://localhost:8080/api/accounts';

  constructor(private http: HttpClient) {}

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Content-Type': 'application/json'
    });
  }

  createAccount(request: CreateAccountRequest): Observable<Account> {
    return this.http.post<ApiResponse<Account>>(this.apiUrl, request, { 
      headers: this.getHeaders() 
    }).pipe(
      map(response => response.data)
    );
  }

  getAccountById(id: number): Observable<Account> {
    return this.http.get<ApiResponse<Account>>(`${this.apiUrl}/${id}`, {
      headers: this.getHeaders()
    }).pipe(
      map(response => response.data)
    );
  }

  getAccountByNumber(accountNumber: string): Observable<Account> {
    return this.http.get<ApiResponse<Account>>(`${this.apiUrl}/number/${accountNumber}`, {
      headers: this.getHeaders()
    }).pipe(
      map(response => response.data)
    );
  }

  getAccountsByUserId(userId: number): Observable<Account[]> {
    return this.http.get<ApiResponse<Account[]>>(`${this.apiUrl}/user/${userId}`, {
      headers: this.getHeaders()
    }).pipe(
      map(response => response.data)
    );
  }

  getAllAccounts(): Observable<Account[]> {
    return this.http.get<ApiResponse<Account[]>>(this.apiUrl, {
      headers: this.getHeaders()
    }).pipe(
      map(response => response.data)
    );
  }

  updateAccountStatus(id: number, status: string): Observable<Account> {
    return this.http.put<ApiResponse<Account>>(
      `${this.apiUrl}/${id}/status?status=${status}`, 
      null,
      { headers: this.getHeaders() }
    ).pipe(
      map(response => response.data)
    );
  }

  getAccountBalance(id: number): Observable<number> {
    return this.http.get<ApiResponse<number>>(`${this.apiUrl}/${id}/balance`, {
      headers: this.getHeaders()
    }).pipe(
      map(response => response.data)
    );
  }
}
