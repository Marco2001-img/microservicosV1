import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceEscuelaService } from '../../../ServiceEscuela/service-escuela.service';
import { Escuela } from '../../../Entidades/Escuela';
import Swal from 'sweetalert2';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-escuela',
  imports: [CommonModule,FormsModule],
  templateUrl: './escuela.component.html',
  styleUrl: './escuela.component.css'
})
export class EscuelaComponent implements OnInit{
  constructor(private router: Router, private service: ServiceEscuelaService,private http: HttpClient){}
  escuela: Escuela[] = [];

  //buscador escuela
  materias: any[] = [];
  idEscuelaBuscada!: number;
  mensajeError = '';
  profesores: any[] = [];
  mensajeErrorMaterias = '';
  mensajeErrorProfesores = '';

  ngOnInit(): void {
    this.listarEscuela();
  }

  listarEscuela(){
    this.service.listarEscuela().subscribe(data =>{
      console.log('Datos recibidos:', data);
      this.escuela = data
    }, error => {
    console.error('Error:', error);
  })
  }

  editarButon(escuela : Escuela){
    this.router.navigate(['editarEscuela', escuela.idEscuela]);
  }

  eliminarButtom(idDepartamento : number) {
    Swal.fire({
      title: 'Seguro que quiere eliminar el registro?',
      text: "Este movimiento no se puede revertir!",
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminalo!',
    }).then((result) => {
      if (result.isConfirmed) {
        this.service.eliminarEscuela(idDepartamento).subscribe(data =>{
        Swal.fire({
          title: 'Eliminado!',
          text: JSON.stringify(data),
          icon: 'success',
        });
        this.listarEscuela();
      });
    }else if(result.isDismissed){
      Swal.fire("La eliminacion fue cancelada", " " , "info");
    }
  });
  }

  trackByDepaId(index: number, escuela: Escuela): number {
  return escuela.idEscuela;
}



  buscarDatos() {
    if (!this.idEscuelaBuscada) {
      this.mensajeErrorMaterias = 'Debes ingresar un ID de escuela válido.';
      this.mensajeErrorProfesores = 'Debes ingresar un ID de escuela válido.';
      this.materias = [];
      this.profesores = [];
      return;
    }

    this.mensajeErrorMaterias = '';
    this.mensajeErrorProfesores = '';
    this.materias = [];
    this.profesores = [];

    // Consultar materias
    this.http.get<any[]>(`http://localhost:9000/E/materias/${this.idEscuelaBuscada}`)
      .subscribe({
        next: (data) => {
          if (Array.isArray(data)) {
            this.materias = data;
          } else {
            this.materias = [];
            this.mensajeErrorMaterias = data;
          }
        },
        error: () => {
          this.mensajeErrorMaterias = 'Error al buscar materias. Verifica el ID.';
        }
      });

    // Consultar profesores
    this.http.get<any[]>(`http://localhost:9000/E/profesores/${this.idEscuelaBuscada}`)
      .subscribe({
        next: (data) => {
          if (Array.isArray(data)) {
            this.profesores = data;
          } else {
            this.profesores = [];
            this.mensajeErrorProfesores = data;
          }
        },
        error: () => {
          this.mensajeErrorProfesores = 'Error al buscar profesores. Verifica el ID.';
        }
      });
  }

}
