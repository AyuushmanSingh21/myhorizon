import {
  AfterViewInit,
  ChangeDetectorRef,
  Component,
  inject,
  OnInit,
  ViewChild,
} from '@angular/core';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router } from '@angular/router';
import { BreadcrumbService } from '../../core/services/breadcrumb-service';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { OrganisationService } from '../../core/services/organisation-service';

@Component({
  selector: 'app-explore-organisation',
  imports: [
    CommonModule,
    MatTableModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatPaginatorModule,
    MatProgressSpinnerModule,
    MatSnackBarModule,
  ],
  templateUrl: './explore-organisation.html',
  styleUrl: './explore-organisation.scss',
})
export class ExploreOrganisation implements OnInit, AfterViewInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  private router = inject(Router);
  private cdRef = inject(ChangeDetectorRef);
  private organisationService = inject(OrganisationService);
  private breadcrumbService = inject(BreadcrumbService);
  private snackBar = inject(MatSnackBar);

  displayedColumns: string[] = ['organizationId', 'organizationName', 'actions'];
  centerData = [];
  dataSource = new MatTableDataSource();
  breadcrumbList = [
    { label: 'Master Data Management', url: '/master-data-management/organisation/' },
    { label: 'Explore Organisation', url: '/master-data-management/organisation/' },
  ];

  ngOnInit() {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllCenters();
  }

  getAllCenters() {
    this.organisationService.getOrganisations().subscribe({
      next: (response) => {
        this.centerData = response;
        this.dataSource.data = this.centerData;
        this.cdRef.detectChanges();
      },

      error: (err) => {
        this.cdRef.detectChanges();
      },
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddCenter(type: string, data: { organizationId: string }) {
    if (type === 'edit') {
      this.router.navigate([
        '/master-data-management/organisation/manage-organisation',
        data.organizationId,
      ]);
    } else {
      this.router.navigate(['/master-data-management/organisation/manage-organisation']);
    }
  }
}
