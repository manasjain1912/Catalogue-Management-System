import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AdminService } from '../../service/admin.service';
import { AuthService } from '../../../services/auth/auth.service';

@Component({
  selector: 'app-catalog-list',
  templateUrl: './catalog-list.component.html',
  styleUrls: ['./catalog-list.component.scss'],
})
export class CatalogListComponent {
  catalogs: any[] = [];
  searchCatalogForm!: FormGroup;

  // To hold the list of catalogs

  constructor(
    private fb: FormBuilder,
    private adminService: AdminService,
    private authService: AuthService
  ) {}

  ngOnInit() {
    // Initialize form group for searching catalogs by name
    this.getAllCatalogs();
    this.searchCatalogForm = this.fb.group({
      title: [null, [Validators.required]],
    });
  }

  getAllCatalogs() {
    this.catalogs = [];
    this.adminService.getAllCatalogs().subscribe((res) => {
      res.forEach((element) => {
        this.catalogs.push(element);
      });
      console.log(this.catalogs);
    });
  }

  submitForm() {
    this.catalogs = [];
    const title = this.searchCatalogForm.get('title')!.value;
    this.adminService.getAllCatalogsByName(title).subscribe((res) => {
      res.forEach((element) => {
        this.catalogs.push(element);
      });
      console.log(this.catalogs);
    });
  }

  // Method to delete a catalog by ID via AdminService
  deleteCatalog(catalogId: number): void {
    this.adminService.deleteCatalog(catalogId).subscribe(
      () => {
        // Refresh the catalog list after deletion
        this.getAllCatalogs();
      },
      (error) => {
        console.error('Error deleting catalog:', error);
      }
    );
  }
  isAdmin(): boolean {
    return this.authService.isAdmin();
  }
  // Minimum length validation for the search field
  isMinLength(): boolean {
    const value = this.searchCatalogForm.get('title')?.value;
    return value && value.length >= 3;
  }
}
