import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddCenter } from './add-center';

describe('AddCenter', () => {
  let component: AddCenter;
  let fixture: ComponentFixture<AddCenter>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddCenter]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddCenter);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
