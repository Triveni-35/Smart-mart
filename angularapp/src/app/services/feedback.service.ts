import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Feedback } from '../models/feedback.model';
import { Observable } from 'rxjs';
import { API_URL } from '../app.constant';
@Injectable({
  providedIn: 'root'
})
export class FeedbackService {
  private apiUrl:string= API_URL
  constructor(private httpClient:HttpClient) { }

  createFeedback(feedback:Feedback):Observable<Feedback>{
    return this.httpClient.post(`${this.apiUrl}/api/feedback`,feedback)
  }
  getAllFeedback():Observable<any>{
    return this.httpClient.get(`${this.apiUrl}/api/feedback`);
  }
  updateFeedback(id: number, feedback: Feedback):Observable<any>{
    return this.httpClient.put(`${this.apiUrl}/api/feedback/${id}`,feedback);
  }
  deleteFeedback(id: number):Observable<any>{
    return this.httpClient.delete(`${this.apiUrl}/api/feedback/${id}`);
  }
  getFeedbackByUserId(userId: number):Observable<any>{
    return this.httpClient.get(`${this.apiUrl}/api/feedback/user/${userId}`)
  }
}