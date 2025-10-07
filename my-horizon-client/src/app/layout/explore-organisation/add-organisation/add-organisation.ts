import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule, FormsModule } from '@angular/forms';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { take } from 'rxjs';
import { BreadcrumbService } from '../../../core/services/breadcrumb-service';
import { CenterService } from '../../../core/services/center-service';
import { SharedService } from '../../../core/services/shared-service';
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
  orgForm: FormGroup | any;
  cities = [];
  isLoading: boolean = false;
  breadcrumbList: any[] = [
    { label: 'Master Data Management', url: '/master-data-management/organisation/' },
    { label: 'Explore Organisation', url: '/master-data-management/organisation/' }
  ];
  editData: any;
  orgId: any;

  constructor(
    private breadcrumbService: BreadcrumbService,
    private sharedService: SharedService,
    private organisationService: OrganisationService,
    private fb: FormBuilder,
    private router: Router,
    private cdRef: ChangeDetectorRef,
    private snackBar: MatSnackBar,
    private route: ActivatedRoute
  ) { }

  ngOnInit() {
    this.orgId = this.route.snapshot.paramMap.get('id')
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
          this.snackBar.open('Organisation fetched successfully!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-success']
          });
        },
        error: (err) => {
          this.snackBar.open(err.error.message, 'Close', {
            duration: 5000,
            panelClass: ['snackbar-error']
          });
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
            this.snackBar.open('Organisation added successfully!', 'Close', {
              duration: 5000,
              panelClass: ['snackbar-success']
            });
          },
          error: (err) => {
            console.log(err)
            this.snackBar.open(err.error.message, 'Close', {
              duration: 5000,
              panelClass: ['snackbar-error']
            });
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
            this.snackBar.open('Organisation added successfully!', 'Close', {
              duration: 5000,
              panelClass: ['snackbar-success']
            });
          },
          error: (err) => {
            this.snackBar.open(err.error.message, 'Close', {
              duration: 5000,
              panelClass: ['snackbar-error']
            });
          }
        });
      }
    }
  }

  navigateToCenter() {
    this.router.navigate(['/master-data-management/organisation']);
  }

}

