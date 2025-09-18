import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Exploreskill } from './exploreskill';

describe('Exploreskill', () => {
  let component: Exploreskill;
  let fixture: ComponentFixture<Exploreskill>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Exploreskill]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Exploreskill);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
