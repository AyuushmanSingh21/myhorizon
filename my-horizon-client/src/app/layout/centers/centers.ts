import { AfterViewInit, ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router } from '@angular/router';
import { CenterService } from '../../services/center-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../services/breadcrumb-service';
import { CommonModule } from '@angular/common';
import { SharedService } from '../../services/shared-service';
@Component({
  selector: 'app-centers',
  imports: [
    CommonModule,
    MatTableModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatPaginatorModule,
    MatProgressSpinnerModule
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
    private sharedService: SharedService
  ) { }

  ngOnInit() {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllCenters();
  }

  getAllCenters() {
    this.isLoading = true;
    this.centerService.getCenters().subscribe((response: any) => {
      this.isLoading = false;
      this.centerData = response;
      this.dataSource.data = this.centerData;
      this.cdRef.detectChanges();
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddCenter(type: string, editData?: any) {
    if (type === 'edit') {
      this.sharedService.centerEditData(editData);
    }
    else{
      this.sharedService.centerEditData(undefined);
    }
    this.router.navigate(['/master-data-management/centers/manage-center']);
  }

}