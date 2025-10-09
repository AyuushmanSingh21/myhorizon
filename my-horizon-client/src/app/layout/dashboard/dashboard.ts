import { Component, inject, OnInit } from '@angular/core';
import { BreadcrumbService } from '../../core/services/breadcrumb-service';

@Component({
  selector: 'app-dashboard',
  imports: [],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {
  private breadcrumbService = inject(BreadcrumbService);

  breadcrumbList = [
    { label: 'Dashboard', url: '/dashboard' }
  ];

  ngOnInit(): void {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
  }

}
