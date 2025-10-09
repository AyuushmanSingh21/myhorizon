import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, HostListener, inject, OnInit } from '@angular/core';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatToolbarModule } from '@angular/material/toolbar';
import { Router, RouterModule, RouterOutlet } from '@angular/router';
import { Breadcrumb } from '../shared/components/breadcrumb/breadcrumb';
import { BreadcrumbService } from '../core/services/breadcrumb-service';

@Component({
  selector: 'app-layout',
  imports: [
    CommonModule,
    RouterOutlet,
    RouterModule,
    MatSidenavModule,
    MatToolbarModule,
    MatListModule,
    MatExpansionModule,
    MatIconModule,
    Breadcrumb
  ],
  templateUrl: './layout.html',
  styleUrl: './layout.scss'
})
export class Layout implements OnInit {
  private router = inject(Router);
  private breadcrumbService = inject(BreadcrumbService);
  private cdRef = inject(ChangeDetectorRef);
  
  userName: string | null = localStorage.getItem('userName');
  isExpanded = false;
  breadcrumbs: Breadcrumb[] = [];
  screenWidth: number | null = null;
  screenHeight: number | null = null;
  screenName = 'laptop';

  @HostListener('window:resize')
  onResize(): void {
    this.updateScreenSize();
  }

  updateScreenSize(): void {
    this.screenWidth = window.innerWidth;
    this.screenHeight = window.innerHeight;
    if (this.screenWidth < 425) {
      this.screenName = 'mobile';
    }
    else if (this.screenWidth < 600) {
      this.screenName = 'tablet';
    }
    else {
      this.screenName = 'laptop';
    }
  }

  logout() {
    localStorage.removeItem('access_token');
    localStorage.removeItem('userName');
    this.router.navigate(['/login']);
  }

  toggleSidenav() {
    this.isExpanded = !this.isExpanded;
  }

  closeSidenav() {
    this.isExpanded = false;
  }

  ngOnInit(): void {
    this.breadcrumbService.breadcrumbs$.subscribe(bc => {
      this.breadcrumbs = bc;
      this.cdRef.detectChanges();
    });
    this.userName = localStorage.getItem('userName');
    this.updateScreenSize();
  }

}
