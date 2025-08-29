import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceEscuelaService } from '../../../ServiceEscuela/service-escuela.service';
import { Escuela } from '../../../Entidades/Escuela';
import Swal from 'sweetalert2';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-escuela-agregar',
  imports: [CommonModule,FormsModule],
  templateUrl: './escuela-agregar.component.html',
  styleUrl: './escuela-agregar.component.css'
})
export class EscuelaAgregarComponent {
    constructor(private router: Router, private service : ServiceEscuelaService){}

  escuela : Escuela = new Escuela();

    guardar(){
    this.service.guardarEscuela(this.escuela).subscribe(data=>{
      Swal.fire({
        icon : "success",
        title : "guardar",
        text : "se guardo",
        showConfirmButton : false,
        timer : 2500
      });
      this.router.navigate(['VerEscuela']);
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
