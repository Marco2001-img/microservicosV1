import { Component } from '@angular/core';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ServiceAlumnoService } from '../../../Services/service-alumno.service';
import { Alumno } from '../../../Entidades/Alumno';

@Component({
  selector: 'app-alumno-guardar',
  imports: [CommonModule,FormsModule],
  templateUrl: './alumno-guardar.component.html',
  styleUrl: './alumno-guardar.component.css'
})
export class AlumnoGuardarComponent {
      constructor(private router: Router, private service : ServiceAlumnoService){}

      alumno : Alumno = new Alumno();

        guardar(){
        this.service.guardarAlumno(this.alumno).subscribe(data=>{
          Swal.fire({
            icon : "success",
            title : "guardar",
            text : "se guardo",
            showConfirmButton : false,
            timer : 2500
          });
          this.router.navigate(['AlumnosListar']);
        },
          error => {
          console.error('Ocurrió un error al guardar la escuela:', error);
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: 'No se pudo guardar la escuela',
          });
        }
      );

      }
}
