import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';
import { Product } from '../models/product.model';
import { API_URL } from '../app.constant';


@Injectable({
  providedIn: 'root'
})
export class ProductService {
  
  apiUrl:string = API_URL;
  private cart: any[] = [];
  private cartSubject = new BehaviorSubject<any[]>([]);

  getProductsByCategory(category: string):Observable<any>{
    return this.client.get(`${this.apiUrl}/api/products/category/${category}`);
  }

  getProducts():Observable<any>{
    return this.client.get(`${this.apiUrl}/api/products`);
  }

  getProductsByUserId(userId: number):Observable<any>{
    return this.client.get(`${this.apiUrl}/api/products/user/${userId}`);
  }

  addProduct(product: Product):Observable<any>{
    return this.client.post(`${this.apiUrl}/api/products`,product);
  }

  deleteProduct(id: number):Observable<any>{
    return this.client.delete(`${this.apiUrl}/api/products/${id}`);
  }

  updateProduct(id: number, updatedProduct: Product):Observable<any>{
    return this.client.put(`${this.apiUrl}/api/products/${id}`,updatedProduct);
  }

  getProductById(productId: number):Observable<any>{
    return this.client.get(`${this.apiUrl}/api/products/${productId}`);
  }

  

  
  getCart(): Observable<any[]> {
    return this.cartSubject.asObservable();
  }

  loadCart(): void {
    const storedCart = localStorage.getItem(`cart${localStorage.getItem('userId')}`);
    this.cart = storedCart ? JSON.parse(storedCart) : [];
    this.cartSubject.next(this.cart);
  }

  addToCart(product: any): void {
    const existing = this.cart.find(item => item.id === product.id);
    if (existing) {
      existing.quantity += 1;
    } else {
      this.cart.push({ ...product, quantity: 1 });
    }
    this.updateLocalStorage(this.cart);
  }

  removeFromCart(product: any): void {
    this.cart = this.cart.filter(item => item.productId !== product.productId);
    this.updateLocalStorage(this.cart);
  }

  removeAllFromCart(): void {
    this.cart = [];
    this.updateLocalStorage(this.cart);
  }

  updateLocalStorage(cart: any[]): void {
    localStorage.setItem(`cart${localStorage.getItem('userId')}`, JSON.stringify(cart));
    this.cartSubject.next(cart);
  }
  saveMyOrder(myOrder: any): Observable<any> {
    return this.client.post(`${this.apiUrl}/api/orders`,myOrder);
  }
  constructor(private client:HttpClient) { }
  
  getProductsByCategoryPagination(category: string, page: number, size: number) {
    return this.client.get<any>(`${this.apiUrl}/api/products/paging/category/${category}?page=${page}&size=${size}`);
  }
  
}
