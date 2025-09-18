import { OnInit,AfterViewInit, Component, ViewChild, ChangeDetectorRef } from '@angular/core';
import {MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import {MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatDialog } from '@angular/material/dialog';
import { Router } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { HttpClient } from '@angular/common/http';
import { SkillService } from '../../services/skill-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../services/breadcrumb-service';
import { CommonModule } from '@angular/common';
import { SharedService } from '../../services/shared-service';


@Component({
  selector: 'app-exploreskill',
  imports: [
    CommonModule,
    MatTableModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatPaginatorModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './exploreskill.html',
  styleUrl: './exploreskill.scss'
})
export class Exploreskill implements OnInit, AfterViewInit {
  
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  displayedColumns: string[] = ['sno', 'skill_code', 'skill_type', 'skill_name', 'actions'];
  dataSource = new MatTableDataSource<any>([]);  
  isLoading: boolean =false;
  skillData : any;
  breadcrumbList: any[] = [
    { label: 'Master Data Management', url: 'master-data-management/skills' },
    { label: 'Explore Skills', url: 'master-data-management/skills' }
  ];
  constructor(private cdRef: ChangeDetectorRef,
              private skillService: SkillService,
              private breadcrumbService: BreadcrumbService,
              private sharedService: SharedService,
              private router: Router){}

  ngOnInit(): void {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllSkills()
  }


    getAllSkills() {
    this.isLoading = true;
      this.skillService.getAllSkillsList().subscribe((response: any) => {
      this.isLoading = false;
      this.skillData = response;
      this.dataSource.data = this.skillData;
      this.cdRef.detectChanges();
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddSkill(){
    this.router.navigate(['/master-data-management/skills/add-skill']);
  }
}