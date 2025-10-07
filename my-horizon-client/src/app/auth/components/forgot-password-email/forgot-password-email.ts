import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { LoginService } from '../../../core/services/login-service';
import { SharedService } from '../../../core/services/shared-service';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';

@Component({
  selector: 'app-forgot-password-email',
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule,
    MatSnackBarModule
  ],
  templateUrl: './forgot-password-email.html',
  styleUrl: './forgot-password-email.scss'
})
export class ForgotPasswordEmail implements OnInit {
  encryptedData: { cipher: string; iv: string } | null = null;
  decryptedPassword = '';
  emailForm: FormGroup | any;
  showPassword = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private sharedService: SharedService,
    private loginService: LoginService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit(): void {
    this.emailForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]]
    });
  }

  get email() {
    return this.emailForm.get('email')!;
  }

  onSubmit(){
    this.navigateToOtp();
  }

  navigateToOtp(){
    this.router.navigate(['/otp']);
  }
}
