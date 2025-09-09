import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, NavigationEnd, Router, RouterLink } from '@angular/router';
import { filter } from 'rxjs/operators';

interface BreadCrumb {
  label: string;
  url: string;
}

@Component({
  selector: 'app-breadcrumb',
  imports: [RouterLink, CommonModule],
  templateUrl: './breadcrumb.html',
  styleUrl: './breadcrumb.scss'
})

export class Breadcrumb implements OnInit {
  breadcrumbs: BreadCrumb[] = [];

  constructor(private router: Router, private route: ActivatedRoute) { }

  ngOnInit(): void {
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe(() => {
      this.breadcrumbs = this.buildBreadcrumb(this.route.root);
    });
    this.breadcrumbs = this.buildBreadcrumb(this.route.root);
  }

  private buildBreadcrumb(route: ActivatedRoute, url: string = '', breadcrumbs: BreadCrumb[] = []): BreadCrumb[] {
    const children: ActivatedRoute[] = route.children;
    if (children.length === 0) {
      return breadcrumbs;
    }

    for (const child of children) {
      let routes = child.snapshot.url.map(segment => segment.path);
      const breadcrumbs = routes.map((route, index) => {
        return {
          label: route
            .replace(/-/g, ' ')
            .replace(/\b\w/g, char => char.toUpperCase()), // Capitalize words
          url: route,
          last: index === routes.length - 1
        };
      });
      return this.buildBreadcrumb(child, url, breadcrumbs);
    }

    return breadcrumbs;
  }
}
