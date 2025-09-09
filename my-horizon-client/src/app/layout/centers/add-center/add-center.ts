import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';

@Component({
  selector: 'app-add-center',
  imports: [
    CommonModule,
    MatFormFieldModule,
    MatSelectModule,
    ReactiveFormsModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule
  ],
  templateUrl: './add-center.html',
  styleUrl: './add-center.scss'
})
export class AddCenter {

  centerForm: FormGroup;
  cities = ['Kolkata', 'Mumbai', 'Delhi', 'Bangalore'];
  state = 'West Bengal';
  country = 'India';

  constructor(private fb: FormBuilder, private router: Router) {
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
      state: [{ value: this.state, disabled: true }],
      country: [{ value: this.country, disabled: true }]
    });
  }

  onSubmit() {
    if (this.centerForm.valid) {
      console.log('Form Data:', this.centerForm.getRawValue());
    } else {
      console.log('Form is invalid');
    }
  }

  navigateToCenter(){
    this.router.navigate(['/centers']);
  }
}
