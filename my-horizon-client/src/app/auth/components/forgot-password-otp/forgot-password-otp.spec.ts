import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ForgotPasswordOtp } from './forgot-password-otp';

describe('ForgotPasswordOtp', () => {
  let component: ForgotPasswordOtp;
  let fixture: ComponentFixture<ForgotPasswordOtp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ForgotPasswordOtp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ForgotPasswordOtp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
