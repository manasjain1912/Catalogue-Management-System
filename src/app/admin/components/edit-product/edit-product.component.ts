import { Component, Inject } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AdminService } from '../../service/admin.service';
import { Category } from '../post-product/category.enums';

@Component({
  selector: 'app-edit-product',
  templateUrl: './edit-product.component.html',
  styleUrls: ['./edit-product.component.scss'],
})
export class EditProductComponent {
  editProductForm!: FormGroup;
  listOfCatalogs: any = [];
  categoryList: string[] = Object.values(Category);
  constructor(
    private fb: FormBuilder,
    private dialogRef: MatDialogRef<EditProductComponent>,
    private adminService: AdminService,
    @Inject(MAT_DIALOG_DATA) public data: any // Injecting data passed from DashboardComponent
  ) {}

  ngOnInit(): void {
    // Initialize the form with product data
    this.editProductForm = this.fb.group({
      catalogId: [this.data.product.catalogId, [Validators.required]],
      name: [this.data.product.name, [Validators.required]],
      price: [
        this.data.product.price,
        [Validators.required, Validators.min(0)],
      ],
      category: [this.data.product.category, [Validators.required]],
      description: [this.data.product.description],
    });
    this.getAllCatalogs();
  }
  getAllCatalogs() {
    this.adminService.getAllCatalogs().subscribe((res) => {
      this.listOfCatalogs = res;
    });
  }

  // Submit updated product details
  submitForm() {
    if (this.editProductForm.valid) {
      this.dialogRef.close(this.editProductForm.value); // Pass the updated form values back
    }
  }

  // Close the dialog without saving
  closeDialog(): void {
    this.dialogRef.close();
  }
}
