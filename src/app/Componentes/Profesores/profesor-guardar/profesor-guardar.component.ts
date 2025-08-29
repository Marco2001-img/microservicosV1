import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceProfesorService } from '../../../ServiceProfesor/service-profesor.service';
import { Profesor } from '../../../Entidades/Profesor';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-profesor-guardar',
  imports: [CommonModule,FormsModule],
  templateUrl: './profesor-guardar.component.html',
  styleUrl: './profesor-guardar.component.css'
})
export class ProfesorGuardarComponent {
          constructor(private router: Router, private service : ServiceProfesorService){}

      profesor : Profesor = new Profesor();

        guardar(){
        this.service.guardarProfesor(this.profesor).subscribe(data=>{
          Swal.fire({
            icon : "success",
            title : "guardar",
            text : "se guardo",
            showConfirmButton : false,
            timer : 2500
          });
          this.router.navigate(['Verprofesor']);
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
