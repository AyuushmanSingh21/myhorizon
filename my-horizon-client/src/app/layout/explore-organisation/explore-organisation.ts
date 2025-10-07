import { AfterViewInit, ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router } from '@angular/router';
import { BreadcrumbService } from '../../core/services/breadcrumb-service';
import { CenterService } from '../../core/services/center-service';
import { SharedService } from '../../core/services/shared-service';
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
    MatSnackBarModule
  ],
  templateUrl: './explore-organisation.html',
  styleUrl: './explore-organisation.scss'
})
export class ExploreOrganisation implements OnInit, AfterViewInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  displayedColumns: string[] = ['organizationId', 'organizationName', 'actions'];
  centerData: any;
  dataSource = new MatTableDataSource<any>;
  isLoading: boolean = false;
  breadcrumbList: any[] = [
    { label: 'Master Data Management', url: '/master-data-management/organisation/' },
    { label: 'Explore Organisation', url: '/master-data-management/organisation/' }
  ];

  constructor(
    private router: Router,
    private cdRef: ChangeDetectorRef,
    private organisationService: OrganisationService,
    private breadcrumbService: BreadcrumbService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit() {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllCenters();
  }

  getAllCenters() {
    this.isLoading = true;
    this.organisationService.getOrganisations().subscribe({
      next: (response) => {
        this.isLoading = false;
        this.centerData = response;
        this.dataSource.data = this.centerData;
        this.cdRef.detectChanges();
      },
      error: (err) => {
        this.isLoading = false;
        this.cdRef.detectChanges();
        this.snackBar.open('Something went wrong!', 'Close', {
          duration: 5000,
          panelClass: ['snackbar-error']
        });
      }
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddCenter(type: string, data?: any) {
    if (type === 'edit') {
    this.router.navigate(['/master-data-management/organisation/manage-organisation', data.organizationId]);
    }
    else {
    this.router.navigate(['/master-data-management/organisation/manage-organisation']);
    }
  }

}