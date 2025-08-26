import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ProductService } from 'src/app/services/product.service';
import { Product } from 'src/app/models/product.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-adminaddproduct',
  templateUrl: './adminaddproduct.component.html',
  styleUrls: ['./adminaddproduct.component.css']
})
export class AdminaddproductComponent implements OnInit {
  productForm: FormGroup;
  categories: string[] = ['Groceries', 'Lifestyle', 'Electronics', 'Fashion', 'Home Essentials', 'Books'];
  base64Image: string = '';
  errorMessage:string='';

  constructor(private fb: FormBuilder, private productService: ProductService, private router: Router) {
    this.productForm = this.fb.group({
      name: ['', [Validators.required,Validators.pattern('^[a-zA-Z0-9 ]{3,100}$')]],
      description: ['', Validators.required],
      price: [null, [Validators.required, Validators.min(0)]],
      stock: [null, [Validators.required, Validators.min(0)]],
      category: ['', Validators.required],
      photoImage: [null]
    });
  }

  ngOnInit(): void { }

  onImageChange(event: any): void {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = () => {
        this.base64Image = reader.result as string;
        this.productForm.patchValue({ photoImage: this.base64Image });
      };
      reader.readAsDataURL(file);
    }
  }

  onSubmit(): void {
    if (this.productForm.valid) {
      const product: Product = {
        name: this.productForm.value.name,
        description: this.productForm.value.description,
        price: this.productForm.value.price,
        stock: this.productForm.value.stock,
        category: this.productForm.value.category,
        photoImage: this.base64Image,
        createdAt: new Date(),
        updatedAt: new Date(),
        user: {
          userId: +localStorage.getItem('userId')
        }
      };

      this.productService.addProduct(product).subscribe(
        response => {
          this.productForm.reset();
          this.base64Image = '';
          this.router.navigate(['/admin/products']);
        },
        error => {
          this.errorMessage = error.error?.message || 'An error occurred while adding the product.';

        }
      );
    } else {
      this.productForm.markAllAsTouched();
    }
  }
}
