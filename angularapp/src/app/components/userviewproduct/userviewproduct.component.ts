import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Product } from 'src/app/models/product.model';
import { ProductService } from 'src/app/services/product.service';

@Component({
  selector: 'app-userviewproduct',
  templateUrl: './userviewproduct.component.html',
  styleUrls: ['./userviewproduct.component.css']
})
export class UserviewproductComponent implements OnInit {

  products: Product[] = [];
  cart: any[] = [];
  isLoading: boolean = false;
  recommendedCategories: any[];
  showRecommended: boolean = false;
  recommendedProducts: { [key: string]: Product[] } = {};
  category: string = '';
  page: number = 0;
  size: number = 3;
  totalPages: number = 0;
  showProducts: boolean = false;
  showCategories=false
  selectedCategory: string = '';

  constructor(private productService: ProductService, private router: Router) { }

  ngOnInit(): void {
    this.loadProducts();
    this.loadCartFromLocalStorage();
    this.loadRecentCategories();
  }

  loadRecentCategories(): void {
    const recentCategories = JSON.parse(localStorage.getItem(`recentCategories${localStorage.getItem('userId')}`) || '[]');

    if (recentCategories.length > 0) {
      this.recommendedCategories = recentCategories;
      this.showRecommended = true;
      this.isLoading = true;
  
      this.recommendedCategories.forEach(cat => {
        this.productService.getProductsByCategoryPagination(cat, 0, 2).subscribe(response => {
          this.recommendedProducts[cat] = response.content;
          this.isLoading = false;
        });
      });
    }
  }

  loadCartFromLocalStorage(): void {
    const storedCart = localStorage.getItem(`cart${localStorage.getItem('userId')}`);
    this.cart = storedCart ? JSON.parse(storedCart) : [];
  }

  isInCart(product: Product): boolean {
    return this.cart.some(item => item.productId === product.productId);
  }

  toggleCart(product: Product): void {
    if (this.isInCart(product)) {
      let item = this.cart.find(item => item.productId === product.productId);
      item.quantity++;
    }
    else {
      this.cart.push({ ...product, quantity: 1 });
    }
    localStorage.setItem(`cart${localStorage.getItem('userId')}`, JSON.stringify(this.cart));
  }

  loadProducts(): void {
    console.log(this.category)
    this.productService.getProductsByCategoryPagination(this.category, this.page, this.size)
      .subscribe(response => {
        console.log(this.products)
        this.products = response.content;
        this.totalPages = response.totalPages;
        console.log(this.products);
        this.isLoading = false;
      }, error => {
        console.error('Error fetching products:', error);
      });
  }

  nextPage(): void {
    if (this.page < this.totalPages - 1) {
      this.page++;
      this.loadProducts();
    }
  }

  prevPage(): void {
    if (this.page > 0) {
      this.page--;
      this.loadProducts();
    }
  }

  changeCategory(newCategory: string): void {
    this.category = newCategory;
    this.page = 0;
    this.loadProducts();
  }

  handleButtonClick(product: Product) {
    if (this.isInCart(product)) {
      this.router.navigate(['/user/user-add-cart']);
    } else {
      this.toggleCart(product);
    }
  }

  //adding codes for preferences
  selectCategory(category: string): void {
    this.selectedCategory = category;
    this.page = 0;
    this.category = category;
    this.showProducts = true;
    this.showRecommended = false;
    this.isLoading = true;

    // Save to recent categories
    let recentCategories = JSON.parse(localStorage.getItem(`recentCategories${localStorage.getItem('userId')}`) || '[]');
    recentCategories = [category, ...recentCategories.filter(c => c !== category)].slice(0, 3);
    localStorage.setItem(`recentCategories${localStorage.getItem('userId')}`, JSON.stringify(recentCategories));

    this.loadProducts();
  }
  goBack(): void {
    this.showProducts = false;
    this.selectedCategory = '';
    this.products = [];
    this.totalPages = 0;
    this.isLoading = true;
    this.showRecommended = true;
    this.loadRecentCategories();
  }


}