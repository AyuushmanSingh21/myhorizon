import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddOrganisation } from './add-organisation';

describe('AddOrganisation', () => {
  let component: AddOrganisation;
  let fixture: ComponentFixture<AddOrganisation>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddOrganisation]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddOrganisation);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
