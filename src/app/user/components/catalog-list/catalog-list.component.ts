import { Component } from '@angular/core';
import {
  FormGroup,
  FormBuilder,
  Validators,
  ReactiveFormsModule,
} from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-catalog-list',
  templateUrl: './catalog-list.component.html',
  styleUrl: './catalog-list.component.scss',
})
export class CatalogListComponent {
  catalogs: any[] = [];
  searchCatalogForm!: FormGroup;
  // To hold the list of catalogs

  constructor(
    private fb: FormBuilder,
    private userService: UserService
  ) // private snackBar: MatSnackBar,
  {}

  ngOnInit() {
    // Initialize form group for searching catalogs by name
    this.getAllCatalogs();
    this.searchCatalogForm = this.fb.group({
      title: [null, [Validators.required]],
    });
  }

  getAllCatalogs() {
    this.catalogs = [];
    this.userService.getAllCatalogs().subscribe((res) => {
      res.forEach((element) => {
        this.catalogs.push(element);
      });
      console.log(this.catalogs);
    });
  }

  submitForm() {
    this.catalogs = [];
    const title = this.searchCatalogForm.get('title')!.value;
    this.userService.getAllCatalogsByName(title).subscribe((res) => {
      res.forEach((element) => {
    

        this.catalogs.push(element);
      });
      console.log(this.catalogs);
    });
  }

  // Minimum length validation for the search field
  isMinLength(): boolean {
    const value = this.searchCatalogForm.get('title')?.value;
    return value && value.length >= 3;
  }
}
