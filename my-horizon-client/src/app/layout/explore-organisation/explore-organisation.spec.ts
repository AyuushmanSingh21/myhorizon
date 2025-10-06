import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ExploreOrganisation } from './explore-organisation';

describe('ExploreOrganisation', () => {
  let component: ExploreOrganisation;
  let fixture: ComponentFixture<ExploreOrganisation>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ExploreOrganisation]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ExploreOrganisation);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
