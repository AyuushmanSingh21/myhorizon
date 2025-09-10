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
    MatProgressSpinnerModule
  ],
  templateUrl: './add-center.html',
  styleUrl: './add-center.scss'
})
export class AddCenter implements OnInit{

  centerForm: FormGroup | any;
  cities = [];
  isLoading: boolean = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private centerService: CenterService,
    private cdRef: ChangeDetectorRef
  ) {}

  ngOnInit(){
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
      state: [{ value: '', disabled: true }],
      country: [{ value: '', disabled: true }]
    });
  }

  onSubmit() {
    if (this.centerForm.valid) {
      console.log('Form Data:', this.centerForm.getRawValue());
      this.centerService.addCenterData(this.centerForm.getRawValue()).subscribe((response: any) => {

      })
    } else {
      console.log('Form is invalid');
    }
  }

  navigateToCenter() {
    this.router.navigate(['/centers']);
  }

  pincodeDetails(event: any) {
    const input = event.target.value;
    console.log(this.centerForm.get('zipCode')?.valid)
    if (/^\d{6}$/.test(input)) {
      
      
      this.isLoading = true;
      this.centerService.getPinCodeDetails(input).subscribe((response: any) => {
        this.isLoading = false;
        let pincodeResponse = response[0]
      this.cdRef.detectChanges();
        if(pincodeResponse.Status === 'Success'){
          this.cities = pincodeResponse.PostOffice.map((office: any) => office.Name);
          this.centerForm.patchValue({
            state: pincodeResponse.PostOffice[0].State,
            country: pincodeResponse.PostOffice[0].Country
          });
        }
      })
    }
  }
}
