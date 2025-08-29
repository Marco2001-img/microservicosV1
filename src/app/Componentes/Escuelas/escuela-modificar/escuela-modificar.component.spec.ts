import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EscuelaModificarComponent } from './escuela-modificar.component';

describe('EscuelaModificarComponent', () => {
  let component: EscuelaModificarComponent;
  let fixture: ComponentFixture<EscuelaModificarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EscuelaModificarComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EscuelaModificarComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
