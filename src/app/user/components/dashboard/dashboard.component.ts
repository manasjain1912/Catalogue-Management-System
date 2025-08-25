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
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss',
})
export class DashboardComponent {
  products: any[] = [];
  searchProductForm!: FormGroup;
  constructor(
    private userService: UserService,
    private fb: FormBuilder,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit() {
    this.getAllProducts();
    this.searchProductForm = this.fb.group({
      title: [null, [Validators.required]],
    });
  }
  getAllProducts() {
    this.products = [];

    this.userService.getAllProducts().subscribe((res) => {
      res.forEach((element) => {
        this.products.push(element);
      });
      console.log(this.products);
    });
  }

  submitForm() {
    this.products = [];
    const title = this.searchProductForm.get('title')!.value;
    this.userService.getAllProductsByName(title).subscribe((res) => {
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
}
