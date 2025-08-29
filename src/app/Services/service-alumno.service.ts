import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Alumno } from '../Entidades/Alumno';

@Injectable({
  providedIn: 'root'
})
export class ServiceAlumnoService {
  private url = 'http://localhost:9000/A';

  constructor(private http : HttpClient) { }

    listarAlumno(): Observable<Alumno[]> {
      return this.http.get<Alumno[]>(this.url);
    }

    guardarAlumno(alumno: Alumno): Observable<string> {
      return this.http.post<string>(this.url, alumno, { responseType: 'text' as 'json' });
    }

    editarAlumno(alumno: Alumno){
      return this.http.put<String>(this.url, alumno, {responseType : "text" as "json"});
    }

    buscarAlumno(matricula : number) : Observable<Alumno>{
      return this.http.get<Alumno>(`${this.url}/${matricula}`);
    }

    eliminarAlumno(matricula : number) : Observable<String>{
      return this.http.delete(`${this.url}/${matricula}`, {responseType: "text"});
    }

}
