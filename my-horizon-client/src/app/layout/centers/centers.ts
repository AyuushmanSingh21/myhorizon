import { AfterViewInit, ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router } from '@angular/router';
import { CenterService } from '../../services/center-service';
@Component({
  selector: 'app-centers',
  imports: [
    MatTableModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatPaginatorModule
  ],
  templateUrl: './centers.html',
  styleUrl: './centers.scss'
})

export class Centers implements OnInit, AfterViewInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  displayedColumns: string[] = ['centerCode', 'centerName', 'stateName', 'countryName', 'zipCode', 'actions'];
  centerData: any;
  dataSource = new MatTableDataSource<any>;

  constructor(
    private router: Router,
    private centerService: CenterService,
    private cdRef: ChangeDetectorRef
  ) { }

  ngOnInit() {
    this.centerService.getCenters().subscribe((response: any) => {
      console.log(response);
      this.centerData = response;
      this.dataSource.data = this.centerData;
      // this.cdRef.detectChanges();
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddCenter() {
    this.router.navigate(['/master-data-management/centers/add-center']);
  }

}