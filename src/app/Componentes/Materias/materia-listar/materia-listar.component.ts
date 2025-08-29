import { Component, OnInit } from '@angular/core';
import { ServiceMateriaService } from '../../../ServiceMateria/service-materia.service';
import { Router } from '@angular/router';
import { Materia } from '../../../Entidades/Materia';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-materia-listar',
  imports: [CommonModule,FormsModule],
  templateUrl: './materia-listar.component.html',
  styleUrl: './materia-listar.component.css'
})
export class MateriaListarComponent implements OnInit{
  constructor(private router: Router, private service: ServiceMateriaService){}
  materia: Materia[] = [];
  idMateriaBuscada!: number;
  mensajeErrorMateria = '';

  ngOnInit(): void {
    this.listarMateria();
  }

  listarMateria(){
    this.service.listarMateria().subscribe(data =>{
      console.log('Datos recibidos:', data);
      this.materia = data
    }, error => {
    console.error('Error:', error);
  })
  }


  buscarMateria() {
    this.mensajeErrorMateria = '';
    if (!this.idMateriaBuscada) {
      this.mensajeErrorMateria = 'Ingresa un ID de materia válido.';
      return;
    }

    this.service.buscarMateria(this.idMateriaBuscada).subscribe({
      next: (data) => {
        if (data && data.idMateria) {
          this.materia = [data];  // Ponemos el resultado en array para mostrar en la tabla
          this.mensajeErrorMateria = '';
        } else {
          this.materia = [];
          this.mensajeErrorMateria = 'La materia no fue encontrada.';
        }
      },
      error: () => {
        this.materia = [];
        this.mensajeErrorMateria = 'Error al buscar la materia. Verifica el ID.';
      }
    });
  }

    editarButon(materia : Materia){
      this.router.navigate(['editarMateria', materia.idMateria]);
    }

    eliminarButtom(idMateria : number) {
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
          this.service.eliminarMateria(idMateria).subscribe(data =>{
          Swal.fire({
            title: 'Eliminado!',
            text: JSON.stringify(data),
            icon: 'success',
          });
          this.listarMateria();
        });
      }else if(result.isDismissed){
        Swal.fire("La eliminacion fue cancelada", " " , "info");
      }
    });
    }

    trackByDepaId(index: number, materia: Materia): number {
    return materia.idMateria;
  }
}
