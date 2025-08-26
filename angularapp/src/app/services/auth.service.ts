
import { Injectable } from '@angular/core';
import { API_URL } from '../app.constant';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../models/user.model';
import { Login } from '../models/login.model';



@Injectable({
  providedIn: 'root'
})
export class AuthService {

  apiUrl=API_URL

  login(login: Login): Observable<any>{
    return this.http.post(`${this.apiUrl}/api/login`, login);
  }
  register(user: User): Observable<any>{
    return this.http.post(`${this.apiUrl}/api/register`, user)
  }
  constructor(private http:HttpClient) { }
  isUser(): boolean {
    return localStorage.getItem('userRole') === 'USER';
  }
  isAdmin(): boolean {
    return localStorage.getItem('userRole') === 'ADMIN';
  }
}
