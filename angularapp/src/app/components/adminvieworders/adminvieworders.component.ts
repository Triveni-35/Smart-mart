import { Component, OnInit } from '@angular/core';
import { Order } from 'src/app/models/order.model';
import { OrderService } from 'src/app/services/order.service';


@Component({
  selector: 'app-adminvieworders',
  templateUrl: './adminvieworders.component.html',
  styleUrls: ['./adminvieworders.component.css']
})
export class AdminviewordersComponent implements OnInit {

  constructor(private service: OrderService) { }
  isdelLoading=false
  showdelModel=false;
  orders: any[] = [];
  selectedProductOrderId: number | null = null;
  selectedUserOrderId: number | null = null;
  status: string = '';
  filteredOrders: Order[] = []
  isLoading = true;
  orderStatusOptions = ['PENDING', 'ACCEPTED', 'PACKED', 'SHIPPED', 'DELIVERED', 'OUT_OF_STOCK', 'OUT_FOR_DELIVERY', 'CANCELLED']
  orderStatusMap: { [orderId: string]: string } = {};
  orderStatustoFilter: string = '';

  selectedCancelOrderId: number | null = null;
  cancelledOrders = new Set<number>();

openCancelModal(orderId: number): void {
  this.showdelModel=true;
  this.selectedCancelOrderId = orderId;
}

confirmCancelOrder(): void {
  if (this.selectedCancelOrderId !== null) {
    this.isdelLoading=true
    this.showdelModel=false;
    this.service.deleteOrder(this.selectedCancelOrderId).subscribe(() => {
      this.cancelledOrders.add(this.selectedCancelOrderId!);
      this.isdelLoading=false
      this.loadOrders();
      this.selectedCancelOrderId = null;
    });
  }
}


  ngOnInit() {
    this.loadOrders();
  }

  loadOrders() {
    this.service.getOrders().subscribe((res) => {
      this.orders = res;
      console.log(res);
      this.isLoading = false
      this.filteredOrders  = res
      this.cancelledOrders = new Set([...this.cancelledOrders, ...res.filter(order => order.status === 'CANCELLED').map(order => order.orderId)]);
    })
  }
  toggleProductView(orderId: number) {
    this.selectedProductOrderId = this.selectedProductOrderId === orderId ? null : orderId;
  }

  toggleUserView(orderId: number) {
    this.selectedUserOrderId = this.selectedUserOrderId === orderId ? null : orderId;
  }

  cancelOrder(order: Order) {
    if (order.status != 'DELIVERED') {
      this.service.deleteOrder(order.orderId).subscribe(() => {
        this.loadOrders();
      }, (error) => {
        alert("Could not cancel the order");
      })
    }
    else {
      alert("Cannot delete an Order that is already delivered");
    }

  }
  cancelDelete(){
    this.showdelModel=false;
  }

  updateOrderStatus(order: Order): void {
    const newStatus = this.orderStatusMap[order.orderId];
      order.status = newStatus;
      this.service.updateOrderStatus(order.orderId, order).subscribe(() => {
        this.loadOrders();
      }, (error) => {
        alert("Error in updating Order");
      })
  }


  getOrdersByStatus(orderStatustoFilter: string) {
    if (orderStatustoFilter == '') {
      this.loadOrders();
      this.filteredOrders = this.orders;
    }
    this.service.getOrdersByStatus(orderStatustoFilter).subscribe((res) => {
      this.filteredOrders = res;
    })
  }

}