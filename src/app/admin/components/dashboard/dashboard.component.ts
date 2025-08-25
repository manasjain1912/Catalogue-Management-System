import { Component } from '@angular/core';
import { AdminService } from '../../service/admin.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ReactiveFormsModule } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { EditProductComponent } from '../edit-product/edit-product.component';
import { AuthService } from '../../../services/auth/auth.service';
@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss',
})
export class DashboardComponent {
  products: any[] = [];
  searchProductForm!: FormGroup;
  searchProductFormById!: FormGroup;
  constructor(
    private adminService: AdminService,
    private fb: FormBuilder,
    private snackBar: MatSnackBar,
    private dialog: MatDialog,
    private authService: AuthService
  ) {}

  ngOnInit() {
    this.getAllProducts();
    this.searchProductForm = this.fb.group({
      title: [null, [Validators.required]],
    });
    this.searchProductFormById = this.fb.group({
      catalogId: [null, [Validators.required]],
    });
  }
  getAllProducts() {
    this.products = [];

    this.adminService.getAllProducts().subscribe((res) => {
      res.forEach((element) => {
        this.products.push(element);
      });
      console.log(this.products);
    });
  }

  submitForm() {
    this.products = [];
    const title = this.searchProductForm.get('title')!.value;
    this.adminService.getAllProductsByName(title).subscribe((res) => {
      res.forEach((element) => {
        this.products.push(element);
      });
      console.log(this.products);
    });
  }
  submitFormById() {
    this.products = [];
   
    const catalogId = this.searchProductFormById.get('catalogId').value;

    this.adminService.getProductsByCatalogId(catalogId).subscribe((res) => {
      res.forEach((element) => {
        this.products.push(element);
      });
      console.log(this.products);
    });
  }
  isMinLength(): boolean {
    const value = this.searchProductForm.get('title')?.value;
    return value && value.length >= 3;
  }
  isMinLengthId(): boolean {
    const value = this.searchProductFormById.get('catalogId')?.value;
    return value && value.length >= 1;
  }
  openEditDialog(product: any) {
    const dialogRef = this.dialog.open(EditProductComponent, {
      width: '400px',
      data: { product },
    });

    // After the dialog is closed, update the product list
    dialogRef.afterClosed().subscribe((result) => {
      if (result) {
        this.adminService.editProduct(product.id, result).subscribe({
          next: (res) => {
            this.snackBar.open('Getting updated products', 'Close', {
              duration: 5000,
            });
            this.getAllProducts(); // Refresh the product list
          },
          error: (err) => {
            this.snackBar.open(
              err.error.message || 'Error updating product',
              'Close',
              {
                duration: 5000,
                panelClass: 'error-snackbar',
              }
            );
          },
        });
      }
    });
  }
  isAdmin(): boolean {
    return this.authService.isAdmin();
  }
  deleteProduct(productId: any) {
    this.adminService.deleteProduct(productId).subscribe({
      next: (res) => {
        this.snackBar.open('Product Deleted Successfully', 'Close', {
          duration: 5000,
        });
        this.getAllProducts();
      },
      error: (err) => {
        this.snackBar.open(
          err.error.message || 'Error deleting product',
          'Close',
          {
            duration: 5000,
            panelClass: 'error-snackbar',
          }
        );
      },
    });
  }
}
