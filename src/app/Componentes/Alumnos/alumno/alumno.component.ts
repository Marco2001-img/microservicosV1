import { FormsModule } from '@angular/forms';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceAlumnoService } from '../../../Services/service-alumno.service';
import { ServiceEscuelaService } from '../../../ServiceEscuela/service-escuela.service';
import { CommonModule } from '@angular/common';
import { Alumno } from '../../../Entidades/Alumno';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-alumno',
  imports: [CommonModule,FormsModule],
  templateUrl: './alumno.component.html',
  styleUrl: './alumno.component.css'
})
export class AlumnoComponent implements OnInit{

  constructor(private router: Router, private service: ServiceAlumnoService){}
  alumno: Alumno[] = [];
  idAlumnoBuscado!: number;
  mensajeErrorAlumno = '';

  ngOnInit(): void {
    this.listarAlumno();
  }

  listarAlumno(){
    this.service.listarAlumno().subscribe(data =>{
      console.log('Datos recibidos:', data);
      this.alumno = data
    }, error => {
    console.error('Error:', error);
  })
  }

    editarButon(alumno : Alumno){
      this.router.navigate(['Alumnoeditar', alumno.matricula]);
    }

    eliminarButtom(matricula : number) {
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
          this.service.eliminarAlumno(matricula).subscribe(data =>{
          Swal.fire({
            title: 'Eliminado!',
            text: JSON.stringify(data),
            icon: 'success',
          });
          this.listarAlumno();
        });
      }else if(result.isDismissed){
        Swal.fire("La eliminacion fue cancelada", " " , "info");
      }
    });
    }

      buscarAlumno() {
    this.mensajeErrorAlumno = '';
    if (!this.idAlumnoBuscado) {
      this.mensajeErrorAlumno = 'Ingresa un ID de alumno válido.';
      return;
    }
    this.service.buscarAlumno(this.idAlumnoBuscado).subscribe({
      next: (data) => {
        if (data && data.matricula) { // Ajusta idAlumno si tu modelo lo usa distinto
          this.alumno = [data];
          this.mensajeErrorAlumno = '';
        } else {
          this.alumno = [];
          this.mensajeErrorAlumno = 'El alumno no fue encontrado.';
        }
      },
      error: () => {
        this.alumno = [];
        this.mensajeErrorAlumno = 'Error al buscar el alumno. Verifica el ID.';
      }
    });
  }


    trackByDepaId(index: number, alumno: Alumno): number {
    return alumno.matricula;
  }


}
