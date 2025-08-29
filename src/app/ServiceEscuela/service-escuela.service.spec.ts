import { TestBed } from '@angular/core/testing';

import { ServiceEscuelaService } from './service-escuela.service';

describe('ServiceEscuelaService', () => {
  let service: ServiceEscuelaService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ServiceEscuelaService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
