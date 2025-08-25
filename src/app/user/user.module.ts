import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { UserRoutingModule } from './user-routing.module';
import { UserComponent } from './user.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { DemoAngularModule } from '../DemoAngularMaterialModule';
import { CatalogListComponent } from './components/catalog-list/catalog-list.component';


@NgModule({
  declarations: [
    UserComponent,
    DashboardComponent,
    CatalogListComponent
  ],
  imports: [
    CommonModule,
    UserRoutingModule,
    FormsModule,
    ReactiveFormsModule,
    HttpClientModule,
    DemoAngularModule,

  ]
})
export class UserModule { }
