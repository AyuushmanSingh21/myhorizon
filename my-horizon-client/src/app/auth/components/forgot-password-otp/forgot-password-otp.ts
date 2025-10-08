import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ReactiveFormsModule, FormGroup, FormBuilder, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSnackBarModule, MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { LoginService } from '../../../core/services/login-service';
import { SharedService } from '../../../core/services/shared-service';

@Component({
  selector: 'app-forgot-password-otp',
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule,
    MatSnackBarModule
  ],
  templateUrl: './forgot-password-otp.html',
  styleUrl: './forgot-password-otp.scss'
})
export class ForgotPasswordOtp implements OnInit {
encryptedData: { cipher: string; iv: string } | null = null;
  decryptedPassword = '';
  otpForm: FormGroup | any;
  showPassword = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private sharedService: SharedService,
    private loginService: LoginService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit(): void {
    this.otpForm = this.fb.group({
      otp: ['', [Validators.required, Validators.email]]
    });
  }

  get otp() {
    return this.otpForm.get('otp')!;
  }

  onSubmit(){
    this.navigateToCreatePassword();
  }

  navigateToCreatePassword(){
    this.router.navigate(['/create-password']);
  }
}
