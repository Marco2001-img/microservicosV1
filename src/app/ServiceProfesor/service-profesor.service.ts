import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Profesor } from '../Entidades/Profesor';

@Injectable({
  providedIn: 'root'
})
export class ServiceProfesorService {
  private url = 'http://localhost:9000/P';

  constructor(private http: HttpClient) {}

    listarProfesor(): Observable<Profesor[]> {
      return this.http.get<Profesor[]>(this.url);
    }

    guardarProfesor(profesor: Profesor): Observable<string> {
      return this.http.post<string>(this.url, profesor, {
        responseType: 'text' as 'json',
      });
    }

    editarProfesor(profesor: Profesor): Observable<string> {
      return this.http.put<string>(`${this.url}`, profesor, {
        responseType: 'text' as 'json',
      });
    }

    buscarProfesor(idProfesor: number): Observable<Profesor> {
      return this.http.get<Profesor>(`${this.url}/${idProfesor}`);
    }

    eliminarProfesor(idProfesor: number): Observable<string> {
      return this.http.delete<string>(`${this.url}/${idProfesor}`, {
        responseType: 'text' as 'json',
      });
    }


}
