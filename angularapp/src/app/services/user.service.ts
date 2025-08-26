import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../app.constant';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  apiUrl:string = API_URL

  getUsers():Observable<any>{
    return this.client.get(`${this.apiUrl}/api/user`);
  }
  deleteUser(userId: number):Observable<any>{
    return this.client.delete(`${this.apiUrl}/api/user/${userId}`);
  }
  constructor(private client:HttpClient) { }
}
