import { Component, Inject, PLATFORM_ID } from '@angular/core';
import { UserStorageService } from './services/storage/user-storage.service';
import { Router } from '@angular/router';
import { isPlatformBrowser } from '@angular/common';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss'] // note: correct 'styleUrl' to 'styleUrls'
})
export class AppComponent {
  title = 'Catalog-Management-System-Frontend';
  isUserLoggedIn: boolean = false;
  isAdminLoggedIn: boolean = false;

  constructor(private router: Router, @Inject(PLATFORM_ID) private platformId: Object, ) { }

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      // Safe to access localStorage here
      this.isUserLoggedIn = UserStorageService.isUserLoggedIn();
      this.isAdminLoggedIn = UserStorageService.isAdminLoggedIn();

      this.router.events.subscribe(event => {
        this.isUserLoggedIn = UserStorageService.isUserLoggedIn();
        this.isAdminLoggedIn = UserStorageService.isAdminLoggedIn();
      });
    }
  }

  logout() {
    if (isPlatformBrowser(this.platformId)) {
      UserStorageService.signOut();
      this.router.navigateByUrl('login');
    }
  }
}
