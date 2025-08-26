import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Order } from '../models/order.model';
import { HttpClient } from '@angular/common/http';
import { API_URL } from '../app.constant';

@Injectable({
  providedIn: 'root'
})
export class OrderService {
  public apiUrl = API_URL + "/api/orders" ;

  constructor(private client:HttpClient) { }
  public placeOrder(order: Order): Observable<Order> {
    return this.client.post<Order>(`${this.apiUrl}`, order);
  }
  
  public deleteOrder(id: number): Observable<any> {
    return this.client.delete<any>(`${this.apiUrl}/${id}`);
  }
  
  public getOrderDetails(orderId: number): Observable<Order> {
    return this.client.get<Order>(`${this.apiUrl}/${orderId}`);
  }
  
  public getOrderByUserId(userId: number): Observable<Order> {
    return this.client.get<Order>(`${this.apiUrl}/user/${userId}`);
  }
  
  public getOrders(): Observable<Order[]> {
    return this.client.get<Order[]>(`${this.apiUrl}`);
  }
  
  public getOrdersByStatus(status: string): Observable<Order[]> {
    return this.client.get<Order[]>(`${this.apiUrl}/status/${status}`);
  }
  
  public updateOrderStatus(id: number, order: Order): Observable<Order> {
    return this.client.put<Order>(`${this.apiUrl}/${id}`, order);
  }
  
}
