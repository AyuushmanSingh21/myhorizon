import { OnInit, AfterViewInit, Component, ViewChild, ChangeDetectorRef, inject } from '@angular/core';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { Router } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { SkillService } from '../../core/services/skill-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../core/services/breadcrumb-service';
import { CommonModule } from '@angular/common';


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
  private cdRef = inject(ChangeDetectorRef);
  private skillService = inject(SkillService);
  private breadcrumbService = inject(BreadcrumbService);
  private router = inject(Router);

  breadcrumbList = [
    { label: 'Master Data Management', url: '/master-data-management/skills/' },
    { label: 'Explore Skills', url: '/master-data-management/skills/' }
  ];

  displayedColumns: string[] = ['sno', 'skill_code', 'skill_type', 'skill_name', 'actions'];
  dataSource = new MatTableDataSource;
  isLoading = false;

  ngOnInit(): void {
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
    this.getAllSkills()
  }


  getAllSkills() {
    this.skillService.getAllSkillsList().subscribe((response) => {
      this.dataSource.data = response || [];
      this.cdRef.detectChanges();
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
  }

  navigateToAddSkill() {
    this.router.navigate(['/master-data-management/skills/manage-skill']);
  }
}