import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Product } from 'src/app/models/product.model';
import { ProductService } from 'src/app/services/product.service';

@Component({
  selector: 'app-adminviewproduct',
  templateUrl: './adminviewproduct.component.html',
  styleUrls: ['./adminviewproduct.component.css']
})
export class AdminviewproductComponent implements OnInit {

  isLoading = true
  isdelLoading=false
  productForm: FormGroup;
  products: Product[] = [];
  isUpdateClicked = false;
  isConfirm = false;
  selectedProductId = null;
  categories: string[] = ['Groceries', 'Lifestyle', 'Electronics', 'Fashion', 'Home Essentials', 'Books'];
  errorMessage: string = '';

  constructor(private service: ProductService, private fb: FormBuilder) { }

  ngOnInit(): void {
    this.loadProducts();
    this.productForm = this.fb.group({
      name: ['',[Validators.pattern('^[a-zA-Z0-9 ]{3,100}$')]],
      description: ['',Validators.required],
      price: ['',Validators.required],
      stock: ['',Validators.required],
      category: ['',Validators.required],
      photoImage: ['']
    });
  }

  updateProduct(id: number, product: Product) {
    this.isUpdateClicked = true;
    this.selectedProductId = id;
    this.errorMessage='';
    this.productForm.patchValue({
      name: product.name,
      description: product.description,
      price: product.price,
      stock: product.stock,
      category: product.category,
      photoImage: product.photoImage
    });
  }

  onImageChange(event: any) {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = () => {
        this.productForm.patchValue({ photoImage: reader.result });
      };
      reader.readAsDataURL(file);
    }
  }

  loadProducts() {
    this.service.getProducts().subscribe(
      (result) => {
        this.products = result;
        this.isLoading = false;
      },
      (error) => {
        console.log(error.error);
        this.isLoading = false;
      }
    );
  }

  submitUpdate() {
    if (this.selectedProductId != null) {
      this.service.updateProduct(this.selectedProductId, this.productForm.value).subscribe(
        (result) => {
          this.isUpdateClicked = false;
          this.loadProducts();
        },
        (error) => {
          this.errorMessage = error.error?.message || 'Product name already exists';
        }
      );
    }
  }
  confirmDelete(id: number) {
    this.selectedProductId = id;
    this.isConfirm = true
  }
  cancelDelete() {
    this.isConfirm = false;
  }

  cancelUpdate() {
    this.isUpdateClicked = false;
    this.productForm.reset();
  }

  deleteProduct(id: number) {
    this.isdelLoading=true
    this.service.deleteProduct(id).subscribe(
      (result) => {
        this.loadProducts();
        this.isConfirm = false;
        this.isdelLoading=false;
      },
      (error) => {
        console.log(error);
      }
    );
  }
}
