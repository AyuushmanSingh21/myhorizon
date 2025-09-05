import { CommonModule } from '@angular/common';
import { Component, HostListener, OnInit } from '@angular/core';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatToolbarModule } from '@angular/material/toolbar';
import { ActivatedRoute, NavigationEnd, Router, RouterModule, RouterOutlet } from '@angular/router';
import { filter } from 'rxjs/operators';
import { Breadcrumb } from './breadcrumb/breadcrumb';
import { BreakpointObserver, Breakpoints } from '@angular/cdk/layout';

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
  userName: any;
  isExpanded = false;
  breadcrumbs: any[] = [];
  screenWidth: any;
  screenHeight: any;
  screenName: string = 'laptop';

  constructor(
    private router: Router,
    private route: ActivatedRoute
  ) { }


  @HostListener('window:resize', ['$event'])
  onResize(event: Event): void {
    this.updateScreenSize();
  }

  updateScreenSize(): void {
    this.screenWidth = window.innerWidth;
    this.screenHeight = window.innerHeight;
    if(this.screenWidth < 425){
      this.screenName = 'mobile';
    }
    else if(this.screenWidth < 600){
      this.screenName = 'tablet';
    }
    else{
      this.screenName = 'laptop';
    }
  }


  logout() {
    localStorage.removeItem('access_token');
    this.router.navigate(['/login']);
  }

  toggleSidenav() {
    this.isExpanded = !this.isExpanded;
  }

  closeSidenav() {
    this.isExpanded = false;
  }

  ngOnInit(): void {
    this.userName = localStorage.getItem('userName');
    this.updateScreenSize();
    this.populateBreadcrumb();
  }

  populateBreadcrumb(){
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe(() => {
      this.breadcrumbs = this.buildBreadcrumb(this.route.root);
    });
  }

  private buildBreadcrumb(route: ActivatedRoute, url: string = '', breadcrumbs: any[] = []): any[] {
    const children: ActivatedRoute[] = route.children;

    if (children.length === 0) {
      return breadcrumbs;
    }

    for (const child of children) {
      const routeURL: string = child.snapshot.url.map(segment => segment.path).join('/');
      if (routeURL !== '') {
        url += `/${routeURL}`;
        breadcrumbs.push({
          label: this.formatLabel(routeURL),
          url: url
        });
      }
      return this.buildBreadcrumb(child, url, breadcrumbs);
    }
    return breadcrumbs;
  }

  private formatLabel(label: string): string {
    return label.replace(/-/g, ' ').replace(/\b\w/g, char => char.toUpperCase());
  }

}
