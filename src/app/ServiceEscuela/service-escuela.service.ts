import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Escuela } from '../Entidades/Escuela';

@Injectable({
  providedIn: 'root'
})
export class ServiceEscuelaService {
  private url = 'http://localhost:9000/E';

  constructor(private http: HttpClient) { }

  listarEscuela(): Observable<Escuela[]> {
    return this.http.get<Escuela[]>(this.url);
  }

  guardarEscuela(escuela: Escuela): Observable<string> {
    return this.http.post<string>(this.url, escuela, { responseType: 'text' as 'json' });
  }

  editarEscuela(escuela: Escuela){
    return this.http.put<String>(this.url, escuela, {responseType : "text" as "json"});
  }

  buscarEscuela(idEscuela : number) : Observable<Escuela>{
    return this.http.get<Escuela>(`${this.url}/${idEscuela}`);
  }

  eliminarEscuela(idEscuela : number) : Observable<String>{
    return this.http.delete(`${this.url}/${idEscuela}`, {responseType: "text"});
  }

}
