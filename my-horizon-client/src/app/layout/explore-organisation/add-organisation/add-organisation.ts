import { Component, inject, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule, FormsModule } from '@angular/forms';
import { MatSnackBarModule } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { BreadcrumbService } from '../../../core/services/breadcrumb-service';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSelectModule } from '@angular/material/select';
import { OrganisationService } from '../../../core/services/organisation-service';

@Component({
  selector: 'app-add-organisation',
  imports: [
    CommonModule,
    MatFormFieldModule,
    MatSelectModule,
    ReactiveFormsModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule,
    MatProgressSpinnerModule,
    MatSnackBarModule,
    FormsModule
  ],
  templateUrl: './add-organisation.html',
  styleUrl: './add-organisation.scss'
})
export class AddOrganisation implements OnInit {
  private breadcrumbService = inject(BreadcrumbService);
  private organisationService = inject(OrganisationService);
  private fb = inject(FormBuilder);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  orgForm!: FormGroup;
  cities = [];
  breadcrumbList = [
    { label: 'Master Data Management', url: '/master-data-management/organisation/' },
    { label: 'Explore Organisation', url: '/master-data-management/organisation/' }
  ];
  orgId: string | null;

  constructor() {
    this.orgId = this.route.snapshot.paramMap.get('id');
  }


  ngOnInit() {
    this.buildAddOrgForm();
    this.getEditData();
    this.createBreadcrumb();
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
  }

  createBreadcrumb() {
    if (this.orgId) {
      this.breadcrumbList.push({ label: 'Update Organisation', url: '/master-data-management/organisation/manage-organisation' });
    }
    else {
      this.breadcrumbList.push({ label: 'Add Organisation', url: '/master-data-management/organisation/manage-organisation' });
    }
  }

  buildAddOrgForm() {
    this.orgForm = this.fb.group({
      organizationId: [''],
      organizationName: ['', Validators.required]
    });
  }

  getEditData() {
    if (this.orgId) {
      this.organisationService.getOrganisationDataById(this.orgId).subscribe({
        next: (response) => {
          this.orgForm.patchValue({
            organizationId: response.organizationId,
            organizationName: response.organizationName,
          });
        },
        error: (err) => {
        }
      });
    }
  }

  onSubmit() {
    if (this.orgForm.valid) {
      if (!this.orgId) {
        this.organisationService.addOrganisationData(this.orgForm.getRawValue()).subscribe({
          next: (response) => {
            this.navigateToCenter();
          },
          error: (err) => {
          }
        });
      }
      else {
        const organisationNameObj = {
          "organizationName": this.orgForm.getRawValue().organizationName
        }
        this.organisationService.editOrganisationData(organisationNameObj, this.orgId).subscribe({
          next: (response) => {
            this.navigateToCenter();
          },
          error: (err) => {
          }
        });
      }
    }
  }

  navigateToCenter() {
    this.router.navigate(['/master-data-management/organisation']);
  }

}

