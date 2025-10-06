import { Component, OnInit } from '@angular/core';
import { BreadcrumbService } from '../../services/breadcrumb-service';

@Component({
  selector: 'app-dashboard',
  imports: [],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {
  breadcrumbList: any[] = [
    { label: 'Dashboard', url: '/dashboard' }
  ];

  constructor(
    private breadcrumbService: BreadcrumbService,
  ) { }

  ngOnInit(): void {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
  }

}
