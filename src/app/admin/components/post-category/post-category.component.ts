import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router'; 
import { AdminService } from '../../service/admin.service';
import { ReactiveFormsModule } from '@angular/forms';
@Component({
  selector: 'app-post-category',
  templateUrl: './post-category.component.html',
  styleUrls: ['./post-category.component.scss'], 
})
export class PostCategoryComponent implements OnInit {
  // Added OnInit interface
  categoryForm!: FormGroup;
  listOfCatalogs: any = [];
  constructor(
    private fb: FormBuilder,
    private adminService: AdminService,
    private snackBar: MatSnackBar,
    private router: Router 
  ) {}

  ngOnInit(): void {
   
    this.categoryForm = this.fb.group({
      catalogId: [null, [Validators.required]],
      name: [null, [Validators.required]],
      description: [null, [Validators.required]],
    });
    this.getAllCatalogs();
  }
  getAllCatalogs() {
    this.adminService.getAllCatalogs().subscribe((res) => {
      this.listOfCatalogs = res;
    });
  }

  
}
