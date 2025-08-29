import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MateriaListarComponent } from './materia-listar.component';

describe('MateriaListarComponent', () => {
  let component: MateriaListarComponent;
  let fixture: ComponentFixture<MateriaListarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MateriaListarComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MateriaListarComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
