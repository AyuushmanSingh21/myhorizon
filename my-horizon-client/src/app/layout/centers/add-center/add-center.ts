import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { ActivatedRoute, Router } from '@angular/router';
import { CenterService } from '../../../core/services/center-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../../core/services/breadcrumb-service';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';

@Component({
  selector: 'app-add-center',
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
  ],
  templateUrl: './add-center.html',
  styleUrl: './add-center.scss',
})
export class AddCenter implements OnInit {
  private centerService = inject(CenterService);
  private breadcrumbService = inject(BreadcrumbService);
  private fb = inject(FormBuilder);
  private router = inject(Router);
  private cdRef = inject(ChangeDetectorRef);
  private snackBar = inject(MatSnackBar);
  private route = inject(ActivatedRoute);

  centerForm!: FormGroup;
  cities = [];
  breadcrumbList = [
    { label: 'Master Data Management', url: '/master-data-management/centers/' },
    { label: 'Explore Center', url: '/master-data-management/centers/' },
  ];
  editData: { centerName: string; centerId: string, zipCode: string, cityName: string, stateName: string, countryName: string } = { centerName: '', centerId: '', zipCode: '', cityName: '', stateName: '', countryName: '' };
  centerId: string | null;

  constructor() {
    this.centerId = this.route.snapshot.paramMap.get('id');
  }

  ngOnInit() {
    this.buildAddCenterForm();
    this.getEditData();
    this.createBreadcrumb();
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
  }

  createBreadcrumb() {
    if (this.centerId) {
      this.breadcrumbList.push({
        label: 'Update Center',
        url: '/master-data-management/centers/manage-center',
      });
    } else {
      this.breadcrumbList.push({
        label: 'Add Center',
        url: '/master-data-management/centers/manage-center',
      });
    }
  }

  buildAddCenterForm() {
    this.centerForm = this.fb.group({
      zipCode: ['', [Validators.required, Validators.pattern(/^\d{6}$/)]],
      centerName: ['', [Validators.required, Validators.pattern(/^[a-zA-Z0-9\-/&(), ]+$/)]],
      cityName: ['', Validators.required],
      stateName: [{ value: '', disabled: true }],
      countryName: [{ value: '', disabled: true }],
    });
  }

  getEditData() {
    if (this.centerId) {
      this.centerService.getCenterDataById(this.centerId).subscribe({
        next: (response) => {
          this.editData = response;
          this.pinCodeApiCall(response.zipCode);
          this.snackBar.open('Center fetched successfully!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-success'],
          });
        },
        error: (err) => {
          this.snackBar.open('Something went wrong!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-error']
          });
        }
      });
    }
  }

  onSubmit() {
    if (this.centerForm.valid) {
      if (!this.centerId) {
        this.centerService.addCenterData(this.centerForm.getRawValue()).subscribe({
          next: (response) => {
            this.navigateToCenter();
            this.snackBar.open('Center added successfully!', 'Close', {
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
      } else {
        const centerNameObj = {
          centerName: this.centerForm.getRawValue().centerName,
        };
        this.centerService.editCenterData(centerNameObj, this.editData.centerId).subscribe({
          next: (response) => {
            this.navigateToCenter();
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
    this.router.navigate(['/master-data-management/centers']);
  }

  pincodeDetails(value: string) {
    const input = value;
    if (/^\d{6}$/.test(input)) {
      this.pinCodeApiCall(input);
    }
  }

  pinCodeApiCall(data: string) {
    this.centerService.getPinCodeDetails(data).subscribe((response) => {
      const pincodeResponse = response[0];
      this.cdRef.detectChanges();
      if (pincodeResponse.Status === 'Success') {
        this.cities = pincodeResponse.PostOffice.map((office: { Name: string }) => office.Name);
        console.log(pincodeResponse);
        if (!this.centerId) {
          this.centerForm.patchValue({
            stateName: pincodeResponse.PostOffice[0].State,
            countryName: pincodeResponse.PostOffice[0].Country,
          });
        }
        if (this.centerId) {
          this.centerForm.patchValue({
            zipCode: this.editData.zipCode,
            centerName: this.editData.centerName,
            cityName: this.editData.cityName,
            stateName: this.editData.stateName,
            countryName: this.editData.countryName,
          });
          this.centerForm.get('cityName')?.disable();
          this.centerForm.get('zipCode')?.disable();
        }
      }
    });
  }
}
