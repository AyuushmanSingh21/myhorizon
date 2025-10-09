import {
  ChangeDetectorRef,
  Component,
  inject,
  OnInit,
  ViewChild,
} from '@angular/core';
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
import { MatSnackBarModule } from '@angular/material/snack-bar';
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
    MatSnackBarModule,
  ],
  templateUrl: './centers.html',
  styleUrl: './centers.scss',
})
export class Centers implements OnInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  private router = inject(Router);
  private cdRef = inject(ChangeDetectorRef);
  private centerService = inject(CenterService);
  private breadcrumbService = inject(BreadcrumbService);

  displayedColumns: string[] = [
    'centerName',
    'cityName',
    'stateName',
    'countryName',
    'zipCode',
    'actions',
  ];
  centerData = [];
  dataSource = new MatTableDataSource();
  isLoading = false;
  breadcrumbList = [
    { label: 'Master Data Management', url: '/master-data-management/centers/' },
    { label: 'Explore Center', url: '/master-data-management/centers/' },
  ];

  ngOnInit() {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllCenters();
  }

  getAllCenters() {
    this.centerService.getCenters().subscribe({
      next: (response) => {
        this.centerData = response;
        this.dataSource.data = this.centerData;
        setTimeout(() => (this.dataSource.paginator = this.paginator), 0);
        this.cdRef.detectChanges();
      },
      error: (err) => {
        this.cdRef.detectChanges();
      },
    });
  }

  navigateToAddCenter(type: string, centerId?: string) {
    if (type === 'edit') {
      this.router.navigate(['/master-data-management/centers/manage-center', centerId]);
    } else {
      this.router.navigate(['/master-data-management/centers/manage-center']);
    }
  }
}
