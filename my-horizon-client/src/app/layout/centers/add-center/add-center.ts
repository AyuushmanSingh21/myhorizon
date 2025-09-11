import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, NgZone, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';
import { CenterService } from '../../../services/center-service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { BreadcrumbService } from '../../../services/breadcrumb-service';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { SharedService } from '../../../services/shared-service';
import { take } from 'rxjs';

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
    MatSnackBarModule
  ],
  templateUrl: './add-center.html',
  styleUrl: './add-center.scss'
})
export class AddCenter implements OnInit {

  centerForm: FormGroup | any;
  cities = [];
  isLoading: boolean = false;
  breadcrumbList: any[] = [
    { label: 'Master Data Management', url: '/master-data-management/centers/' },
    { label: 'Explore Center', url: '/master-data-management/centers/' }
  ];
  editData: any;

  constructor(
    private centerService: CenterService,
    private breadcrumbService: BreadcrumbService,
    private sharedService: SharedService,
    private fb: FormBuilder,
    private router: Router,
    private cdRef: ChangeDetectorRef,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit() {
    this.buildAddCenterForm();
    this.getEditData();
    this.createBreadcrumb();
    this.breadcrumbService.setBreadcrumbs(this.breadcrumbList);
  }

  createBreadcrumb() {
    if (this.editData) {
      this.centerForm.get('cityName')?.disable();
      this.centerForm.get('zipCode')?.disable();
      this.breadcrumbList.push({ label: 'Update Center', url: '/master-data-management/centers/manage-center' });
    }
    else {
      this.centerForm.get('cityName')?.enable();
      this.centerForm.get('zipCode')?.enable();
      this.breadcrumbList.push({ label: 'Add Center', url: '/master-data-management/centers/manage-center' });
    }
  }

  buildAddCenterForm() {
    this.centerForm = this.fb.group({
      zipCode: [
        '',
        [
          Validators.required,
          Validators.pattern(/^\d{6}$/)
        ]
      ],
      centerName: ['', Validators.required],
      cityName: ['', Validators.required],
      stateName: [{ value: '', disabled: true }],
      countryName: [{ value: '', disabled: true }]
    });
  }

  getEditData() {
    this.sharedService.editCenterData.pipe(take(1)).subscribe(data => {
      if (data) {
        this.editData = data;
        console.log(this.editData)
        this.centerForm.patchValue({
          zipCode: data.zipCode,
          centerName: data.centerName,
          cityName: data.cityName,
          stateName: data.stateName,
          countryName: data.countryName
        });

        this.pinCodeApiCall(data.zipCode)
      }
    });

  }

  onSubmit() {
    console.log(this.centerForm.value)
    if (this.centerForm.valid && !this.editData) {
      this.centerService.addCenterData(this.centerForm.getRawValue()).subscribe({
        next: (response) => {
          this.snackBar.open('Center added successfully!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-success']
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
    else {
      const centerNameObj = {
        "centerName": this.centerForm.getRawValue().centerName
      }
      this.centerService.editCenterData(centerNameObj, this.editData.centerId).subscribe({
        next: (response) => {
          this.snackBar.open('Center added successfully!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-success']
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

  navigateToCenter() {
    this.router.navigate(['/master-data-management/centers']);
  }

  pincodeDetails(event: any) {
    const input = event.target.value;
    if (/^\d{6}$/.test(input)) {
      this.pinCodeApiCall(input);
    }
  }

  pinCodeApiCall(input: any) {
    this.isLoading = true;
    this.centerService.getPinCodeDetails(input).subscribe((response: any) => {
      this.isLoading = false;
      let pincodeResponse = response[0]
      this.cdRef.detectChanges();
      if (pincodeResponse.Status === 'Success') {
        this.cities = pincodeResponse.PostOffice.map((office: any) => office.Name);
        this.centerForm.patchValue({
          stateName: pincodeResponse.PostOffice[0].State,
          countryName: pincodeResponse.PostOffice[0].Country
        });
      }
    })
  }
}
