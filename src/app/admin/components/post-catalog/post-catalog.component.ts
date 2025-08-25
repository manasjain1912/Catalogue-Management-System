import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AdminService } from '../../service/admin.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { AuthService } from '../../../services/auth/auth.service';

@Component({
  selector: 'app-post-catalog',
  templateUrl: './post-catalog.component.html',
  styleUrls: ['./post-catalog.component.scss'],
})
export class PostCatalogComponent implements OnInit {
  catalogForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private adminService: AdminService,
    private snackBar: MatSnackBar,
    private router: Router,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    // Initialize the catalogForm with the required fields
    this.catalogForm = this.fb.group({
      name: [null, [Validators.required]], // Name field with validation
      activeDate: [null, [Validators.required]], // Active Date field with validation
    });
  }
  isAdmin(): boolean {
    return this.authService.isAdmin(); // Use this method in your template
  }
  // Function to add a catalog
  addCatalog(): void {
    if (this.catalogForm.valid) {
      this.adminService.addCatalog(this.catalogForm.value).subscribe((res) => {
        if (res.id != null) {
          // Show success message
          this.snackBar.open('Catalog Posted Successfully!', 'Close', {
            duration: 5000,
          });
          // Redirect to admin dashboard
          this.router.navigateByUrl('/admin/catalogList');
        } else {
          // Show error message if posting fails
          this.snackBar.open(res.message, 'Close', {
            duration: 5000,
            panelClass: 'error-snackbar',
          });
        }
      });
    } else {
      // Mark all fields as touched if the form is invalid to trigger validation messages
      this.catalogForm.markAllAsTouched();
    }
  }
}
