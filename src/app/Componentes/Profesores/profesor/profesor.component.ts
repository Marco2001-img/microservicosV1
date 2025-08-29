import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceProfesorService } from '../../../ServiceProfesor/service-profesor.service';
import { Profesor } from '../../../Entidades/Profesor';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-profesor',
  imports: [CommonModule,FormsModule],
  templateUrl: './profesor.component.html',
  styleUrl: './profesor.component.css'
})
export class ProfesorComponent {
  constructor(private router: Router, private service: ServiceProfesorService,private http: HttpClient){}
  profesor: Profesor[] = [];
  idProfesorBuscado!: number;
  mensajeErrorProfesor = '';

  ngOnInit(): void {
    this.listarProfesor();

  }

  listarProfesor(){
    this.service.listarProfesor().subscribe(data =>{
      console.log('Datos recibidos:', data);
      this.profesor = data
    }, error => {
    console.error('Error:', error);
  })
  }

    editarButon(profesor : Profesor){
      this.router.navigate(['editarProfesor', profesor.idProfesor]);
    }

    eliminarButtom(idProfesor : number) {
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
          this.service.eliminarProfesor(idProfesor).subscribe(data =>{
          Swal.fire({
            title: 'Eliminado!',
            text: JSON.stringify(data),
            icon: 'success',
          });
          this.listarProfesor();
        });
      }else if(result.isDismissed){
        Swal.fire("La eliminacion fue cancelada", " " , "info");
      }
    });
    }



buscarProfesor() {
    this.mensajeErrorProfesor = '';
  if (!this.idProfesorBuscado) {
    this.mensajeErrorProfesor = 'Ingresa un ID de profesor válido.';
    return;
  }

  this.http.get<any>(`http://localhost:9000/P/${this.idProfesorBuscado}`)
    .subscribe({
      next: (data) => {
         console.log('Respuesta del backend:', data)
        if (data && data.idProfesor) {
          this.profesor = [data];
          this.mensajeErrorProfesor = '';
        } else {
          this.profesor = [];
          this.mensajeErrorProfesor = 'El profesor no fue encontrado.';
        }
      },
      error: () => {
        this.profesor = [];
        this.mensajeErrorProfesor = 'Error al buscar el profesor. Verifica el ID.';
      }
    });
}


  trackByDepaId(index: number, item: any) {
    return item.idProfesor;
  }

}
