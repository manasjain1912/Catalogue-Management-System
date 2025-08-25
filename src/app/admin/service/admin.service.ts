import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { UserStorageService } from '../../services/storage/user-storage.service';
import { Category } from '../components/post-product/category.enums';
const BASIC_URL = 'http://localhost:8080/';
@Injectable({
  providedIn: 'root',
})
export class AdminService {
  constructor(private http: HttpClient) {}

  addCatalog(catalogDto: any): Observable<any> {
    return this.http.post(BASIC_URL + 'api/admin/catalog', catalogDto, {
      headers: this.createAuthorizationHeader(),
    });
  }

  getAllCategories(): Observable<Category[]> {
    return this.http.get<Category[]>(`${BASIC_URL}api/admin/categories`, {
      headers: this.createAuthorizationHeader(),
    });
  }
  getAllCatalogs(): Observable<any> {
    return this.http.get(BASIC_URL + 'api/admin/catalogs', {
      headers: this.createAuthorizationHeader(),
    });
  }

  addProduct(productDto: any): Observable<any> {
    return this.http.post(BASIC_URL + 'api/admin/product', productDto, {
      headers: this.createAuthorizationHeader(),
    });
  }

  getAllProducts(): Observable<any> {
    return this.http.get(BASIC_URL + 'api/admin/products', {
      headers: this.createAuthorizationHeader(),
    });
  }

  getAllProductsByName(name: any): Observable<any> {
    return this.http.get(BASIC_URL + `api/admin/search/${name}`, {
      headers: this.createAuthorizationHeader(),
    });
  }

  deleteProduct(productId: any): Observable<any> {
    return this.http.delete(BASIC_URL + `api/admin/product/${productId}`, {
      headers: this.createAuthorizationHeader(),
    });
  }

  deleteCatalog(catalogId: any): Observable<any> {
    return this.http.delete(BASIC_URL + `api/admin/catalog/${catalogId}`, {
      headers: this.createAuthorizationHeader(),
    });
  }
  private createAuthorizationHeader(): HttpHeaders {
    return new HttpHeaders().set(
      'Authorization',
      'Bearer ' + UserStorageService.getToken()
    );
  }
  getAllCatalogsByName(name: any): Observable<any> {
    return this.http.get(BASIC_URL + `api/admin/search/catalog/${name}`, {
      headers: this.createAuthorizationHeader(),
    });
  }
  getProductsByCatalogId(catalogId: number): Observable<any> {
    return this.http.get(
      BASIC_URL + `api/admin/catalog/${catalogId}/products`,
      {}
    );
  }
  editProduct(productId: number, productDto: any): Observable<any> {
    return this.http.put(BASIC_URL + `api/admin/${productId}`, productDto, {
      headers: this.createAuthorizationHeader(),
    });
  }
}
