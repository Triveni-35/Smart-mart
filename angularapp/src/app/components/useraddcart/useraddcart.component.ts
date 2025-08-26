import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ProductService } from 'src/app/services/product.service';

@Component({
  selector: 'app-useraddcart',
  templateUrl: './useraddcart.component.html',
  styleUrls: ['./useraddcart.component.css']
})
export class UseraddcartComponent implements OnInit {

  cart: any[] = [];
  shippingAddress: string = '';
  showSuccessModal: boolean = false;
  showOutOfStockModal: boolean = false;
  isLoading=false;
  orderId: number | null = null; 
  errorMessage: string | null = null;


  constructor(private productService: ProductService, private router: Router) { }

  ngOnInit(): void {

    this.productService.loadCart();

    this.productService.getCart().subscribe(cart => {
      this.cart = cart;
      console.log(this.cart)
    });


  }

  increaseQty(product: any) {
    if (product.quantity < product.stock) {
      product.quantity++;
      this.productService.updateLocalStorage(this.cart);
    }
    else{
      this.showOutOfStockModal=true;
    }
  }

  decreaseQty(product: any) {
    if (product.quantity > 1) {
      product.quantity--;
      this.productService.updateLocalStorage(this.cart);
    }
    else if(product.quantity===1){
      this.productService.removeFromCart(product);
    }
  }

  removeFromCart(product: any) {
    this.productService.removeFromCart(product);
  }

  getSubtotal(): number {
    return this.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
  }

  getGST(): number {
    return this.getSubtotal() * 0.12; // 12% GST
  }

  getDeliveryCharge(): number {
    return this.getSubtotal() * 0.01; // 1% Delivery
  }

  getTotal(): number {
    return this.getSubtotal() + this.getGST() + this.getDeliveryCharge();
  }
  placeOrder(): void {
    this.isLoading=true
    if (this.shippingAddress.trim() === '') {
      alert('Please enter a shipping address.');
      return;
    }
  
    let products = [];
    this.cart.forEach(item => {
      for (let i = 0; i < item.quantity; i++)
        products.push({ 'productId': item.productId });
    });
  
    let myOrder = {
      "user": {
        "userId": +localStorage.getItem('userId')
      },
      "product": [...products],
      "shippingAddress": this.shippingAddress.trim()
    };
  
    this.productService.saveMyOrder(myOrder).subscribe(
      (result) => {
        console.log(result);
        this.orderId = result.orderId;
        this.showSuccessModal = true;
        this.isLoading=false;
  
        setTimeout(() => {
          this.showSuccessModal = false;
          this.orderId = null;
          this.router.navigate(['/user/orders']);
          this.productService.removeAllFromCart();
          this.shippingAddress = '';
        }, 3000);
      },
      (error) => {
        this.errorMessage = error;
      }
    );
  }
  




}
