import { TestBed } from '@angular/core/testing';

import { ServiceProfesorService } from './service-profesor.service';

describe('ServiceProfesorService', () => {
  let service: ServiceProfesorService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ServiceProfesorService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
