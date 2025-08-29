import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Materia } from '../Entidades/Materia';

@Injectable({
  providedIn: 'root',
})
export class ServiceMateriaService {
  private url = 'http://localhost:9000/M';

  constructor(private http: HttpClient) {}

  listarMateria(): Observable<Materia[]> {
    return this.http.get<Materia[]>(this.url);
  }

  guardarMateria(materia: Materia): Observable<string> {
    return this.http.post<string>(`${this.url}/guardar`, materia, {
      responseType: 'text' as 'json',
    });
  }

  editarMateria(materia: Materia): Observable<string> {
    return this.http.put<string>(`${this.url}`, materia, {
      responseType: 'text' as 'json',
    });
  }

  buscarMateria(idMateria: number): Observable<Materia> {
    return this.http.get<Materia>(`${this.url}/${idMateria}`);
  }

  eliminarMateria(idMateria: number): Observable<string> {
    return this.http.delete<string>(`${this.url}/${idMateria}`, {
      responseType: 'text' as 'json',
    });
  }
}
