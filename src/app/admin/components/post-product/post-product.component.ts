import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { AdminService } from '../../service/admin.service';
import { Category } from './category.enums';
import { AuthService } from '../../../services/auth/auth.service';

@Component({
  selector: 'app-post-product',
  templateUrl: './post-product.component.html',
  styleUrls: ['./post-product.component.scss'],
})
export class PostProductComponent {
  productForm: FormGroup;
  categoryList: string[] = Object.values(Category); // Get enum values directly
  selectedFile: File | null; // Initialize as null
  imagePreview: string | ArrayBuffer | null; // Initialize as null
  listOfCatalogs: any = [];

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private snackBar: MatSnackBar,
    private adminService: AdminService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.productForm = this.fb.group({
      category: [null, [Validators.required]], // This will hold the enum value
      name: [null, [Validators.required]],
      price: [null, [Validators.required]],
      description: [null, [Validators.required]],
      catalogId: [null, Validators.required], // Make sure catalogId is present
    });
    this.getAllCatalogs();
  }

  getAllCatalogs() {
    this.adminService.getAllCatalogs().subscribe((res) => {
      this.listOfCatalogs = res;
    });
  }
  isAdmin(): boolean {
    return this.authService.isAdmin();
  }
  addProduct(): void {
    if (this.productForm.valid) {
      const formData: FormData = new FormData();

      // Retrieve the selected category directly as an enum value
      const category = this.productForm.get('category').value;
      const catalogId = this.productForm.get('catalogId').value;

      // Append the values to formData
      formData.append('catalogId', catalogId);
      formData.append('category', category); // Use enum value directly
      formData.append('name', this.productForm.get('name').value);
      formData.append('description', this.productForm.get('description').value);
      formData.append('price', this.productForm.get('price').value);

      this.adminService.addProduct(formData).subscribe((res) => {
        if (res.id != null) {
          this.snackBar.open('Product Posted Successfully!', 'Close', {
            duration: 5000,
          });
          this.router.navigateByUrl('/admin/dashboard');
        } else {
          this.snackBar.open(res.message, 'ERROR', {
            duration: 5000,
          });
        }
      });
    } else {
      // Mark all form controls as dirty to show validation errors
      for (const i in this.productForm.controls) {
        this.productForm.controls[i].markAsDirty();
        this.productForm.controls[i].updateValueAndValidity();
      }
    }
  }
}
