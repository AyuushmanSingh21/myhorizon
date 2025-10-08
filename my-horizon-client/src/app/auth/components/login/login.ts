import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { Router } from '@angular/router';
import { LoginService } from '../../../core/services/login-service';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { SharedService } from '../../../core/services/shared-service';

@Component({
  selector: 'app-login',
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule,
    MatSnackBarModule
  ],
  templateUrl: './login.html',
  styleUrl: './login.scss'
})
export class Login {
  encryptedData: { cipher: string; iv: string } | null = null;
  decryptedPassword = '';
  loginForm: FormGroup;
  showPassword = false;

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private sharedService: SharedService,
    private loginService: LoginService,
    private snackBar: MatSnackBar
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [
        Validators.required,
        Validators.minLength(8),
        Validators.pattern(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).+$/)
      ]]
    });
  }

  get email() {
    return this.loginForm.get('email')!;
  }

  get password() {
    return this.loginForm.get('password')!;
  }

  navigateToForgotPassword(){
    this.router.navigate(['/forgot-password']);
  }

  togglePasswordVisibility() {
    this.showPassword = !this.showPassword;
  }

  onSubmit() {
    if (this.loginForm.valid) {
      const data = {
        "grant_type": "password",
        "client_id": "app-client",
        "client_secret": "app-secret",
        "username": "rakesh@gmail.com",
        "password": "$2a$04$I9Q2sDc4QGGg5WNTLmsz0.fvGv3OjoZyj81PrSFyGOqMphqfS2qKu"
      }
      this.loginService.getToken(data).subscribe({
        next: (response) => {
          this.storeEncryptedAccessToken(response.access_token)
          this.snackBar.open('Login successful!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-success']
          });
          localStorage.setItem('userName', 'Akash Mukherjee');
          this.router.navigate(['/dashboard']);
        },
        error: (err) => {
          this.snackBar.open('Something went wrong!', 'Close', {
            duration: 5000,
            panelClass: ['snackbar-error']
          });
        }
      });
    } else {
      this.loginForm.get('email')?.markAsDirty();
      this.loginForm.get('password')?.markAsDirty();
    }

  }

  async storeEncryptedAccessToken(data: string): Promise<void> {
    const encryptedAccessToken = await this.sharedService.encrypt(data);
    localStorage.setItem('access_token', JSON.stringify(encryptedAccessToken));
  }

  async decrypt() {
    if (this.encryptedData) {
      this.decryptedPassword = await this.sharedService.decrypt(
        this.encryptedData.cipher,
        this.encryptedData.iv
      );
    }
  }
}
