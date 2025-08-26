import { Component, OnInit } from '@angular/core';
import { OrderService } from 'src/app/services/order.service';

@Component({
  selector: 'app-uservieworders',
  templateUrl: './uservieworders.component.html',
  styleUrls: ['./uservieworders.component.css']
})
export class UserviewordersComponent implements OnInit {

  constructor(private service: OrderService) { }
  userOrders: any = {}
  userId:number = parseInt(localStorage.getItem('userId') || '0', 10);
  isLoading=true;

  ngOnInit(): void {
    this.loadOrders();
  }
  loadOrders(){
    this.service.getOrderByUserId(this.userId).subscribe((res)=>{
      console.log(res)
     this.userOrders = res;
     this.isLoading=false;

    }, (error)=>{
      console.log(error)
    })

  }

}
