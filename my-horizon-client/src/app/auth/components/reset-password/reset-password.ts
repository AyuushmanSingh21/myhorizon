import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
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
  selector: 'app-reset-password',
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule,
    MatSnackBarModule
  ],
  templateUrl: './reset-password.html',
  styleUrl: './reset-password.scss'
})
export class ResetPassword {
  encryptedData: { cipher: string; iv: string } | null = null;
  decryptedPassword = '';
  passwordForm: FormGroup;
  showPassword = false;
  showReenterPassword = false;
  passwordMismatch: boolean = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private sharedService: SharedService,
    private loginService: LoginService,
    private snackBar: MatSnackBar
  ) {
    this.passwordForm = this.fb.group({
      password: ['', [
        Validators.required,
        Validators.minLength(8),
        Validators.pattern(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).+$/)
      ]],
      reenterPassword: ['', [
        Validators.required,
        Validators.minLength(8),
        Validators.pattern(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).+$/)
      ]]
    });
  }

  get password() {
    return this.passwordForm.get('password')!;
  }

  get reenterPassword() {
    return this.passwordForm.get('reenterPassword')!;
  }

  navigateToLogin() {
    this.router.navigate(['/login']);
  }

  togglePasswordVisibility() {
    this.showPassword = !this.showPassword;
  }

  toggleReenterPasswordVisibility() {
    this.showReenterPassword = !this.showReenterPassword;
  }

  onSubmit() {
    this.checkPasswordMatch()
    if (this.passwordForm.valid) {
      this.navigateToLogin();

    } else {
      this.passwordForm.get('password')?.markAsDirty();
      this.passwordForm.get('reenterPassword')?.markAsDirty();
    }

  }


  checkPasswordMatch() {
    this.passwordMismatch = this.passwordForm.get('password')?.value !== this.passwordForm.get('reenterPassword')?.value;
    console.log(this.passwordForm.get('password')?.value)
    if (this.passwordMismatch) {
      this.snackBar.open('Password mismatched', 'Close', {
        duration: 5000,
        panelClass: ['snackbar-error']
      });
    }
  }

}
