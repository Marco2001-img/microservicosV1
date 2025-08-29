import { Component, OnInit } from '@angular/core';

import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ServiceMateriaService } from '../../../ServiceMateria/service-materia.service';
import { Materia } from '../../../Entidades/Materia';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-materia',
  imports: [CommonModule,FormsModule],
  templateUrl: './materia.component.html',
  styleUrl: './materia.component.css'
})
export class MateriaComponent{
        constructor(private router: Router, private service : ServiceMateriaService){}

      materia : Materia = new Materia();

        guardar(){
        this.service.guardarMateria(this.materia).subscribe(data=>{
          Swal.fire({
            icon : "success",
            title : "guardar",
            text : "se guardo",
            showConfirmButton : false,
            timer : 2500
          });
          this.router.navigate(['VerMateria']);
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
