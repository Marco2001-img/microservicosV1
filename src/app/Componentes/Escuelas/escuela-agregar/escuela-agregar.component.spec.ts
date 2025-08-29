import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EscuelaAgregarComponent } from './escuela-agregar.component';

describe('EscuelaAgregarComponent', () => {
  let component: EscuelaAgregarComponent;
  let fixture: ComponentFixture<EscuelaAgregarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EscuelaAgregarComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EscuelaAgregarComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
