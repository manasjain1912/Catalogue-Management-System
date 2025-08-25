import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { UserComponent } from './user.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { CatalogListComponent } from './components/catalog-list/catalog-list.component';
const routes: Routes = [
  { path: '', component: UserComponent },
  { path: 'dashboard', component: DashboardComponent },
  {path: 'catalogList', component:CatalogListComponent},
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class UserRoutingModule { }
