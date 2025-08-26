import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ProductService } from 'src/app/services/product.service';

@Component({
  selector: 'app-usernavbar',
  templateUrl: './usernavbar.component.html',
  styleUrls: ['./usernavbar.component.css']
})
export class UsernavbarComponent implements OnInit {

  cartCount=null;
  constructor(private router:Router,private service:ProductService) {}

  logout() {
    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('userRole')
    localStorage.removeItem('username')
    this.router.navigate(['/home']);
  }

  ngOnInit(): void {
    this.service.getCart().subscribe(
      (res)=>{
        this.cartCount=res.length
      }
    )
  }

}
