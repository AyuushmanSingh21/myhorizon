import { AfterViewInit, ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router } from '@angular/router';
import { CenterService } from '../../core/services/center-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../core/services/breadcrumb-service';
import { CommonModule } from '@angular/common';
import { SharedService } from '../../core/services/shared-service';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
@Component({
  selector: 'app-centers',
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
  templateUrl: './centers.html',
  styleUrl: './centers.scss'
})

export class Centers implements OnInit, AfterViewInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  displayedColumns: string[] = ['centerName', 'cityName', 'stateName', 'countryName', 'zipCode', 'actions'];
  centerData: any;
  dataSource = new MatTableDataSource<any>;
  isLoading: boolean = false;
  breadcrumbList: any[] = [
    { label: 'Master Data Management', url: '/master-data-management/centers/' },
    { label: 'Explore Center', url: '/master-data-management/centers/' }
  ];

  constructor(
    private router: Router,
    private cdRef: ChangeDetectorRef,
    private centerService: CenterService,
    private breadcrumbService: BreadcrumbService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit() {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllCenters();
  }

  getAllCenters() {
    this.isLoading = true;
    this.centerService.getCenters().subscribe({
      next: (response) => {
        this.isLoading = false;
        this.centerData = response;
        this.dataSource.data = this.centerData;
        setTimeout(() => this.dataSource.paginator = this.paginator, 0);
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
    // this.dataSource = new MatTableDataSource<any>(this.centerData);
    // this.dataSource.paginator = this.paginator;
  }

  navigateToAddCenter(type: string, centerId?: any) {
    if (type === 'edit') {
      this.router.navigate(['/master-data-management/centers/manage-center', centerId]);
    }
    else {
      this.router.navigate(['/master-data-management/centers/manage-center']);
    }
  }

}