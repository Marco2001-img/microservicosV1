import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceProfesorService } from '../../../ServiceProfesor/service-profesor.service';
import { Profesor } from '../../../Entidades/Profesor';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-profesor-editar',
  imports: [CommonModule,FormsModule],
  templateUrl: './profesor-editar.component.html',
  styleUrl: './profesor-editar.component.css'
})
export class ProfesorEditarComponent {
              constructor(private router : Router, private service : ServiceProfesorService,
    private route : ActivatedRoute
  ){}

  profesor : Profesor = new Profesor();

  ngOnInit(): void {
    const idProfesor = this.route.snapshot.paramMap.get('idProfesor');
    console.log('ID recibido desde ruta:', idProfesor)
    if(idProfesor){
      this.buscar(Number(idProfesor));
    }
  }

  buscar(idProfesor : number){
    console.log('Buscando escuela con ID:', idProfesor); // <-- LOG 2
    this.service.buscarProfesor(idProfesor).subscribe(data =>{
      this.profesor = data;
      console.log('Datos de escuela encontrados:', data)
      Swal.fire({
        title : "Editar",
        icon : "success",
        text : "Informacion cargada",
        showConfirmButton: false,
        timer: 1500
      })
    })
  }

  editar(){
    console.log('Datos que se enviarán al backend:', this.profesor)
    this.service.editarProfesor(this.profesor).subscribe(data=>{
      console.log('Respuesta del backend:', data);
      Swal.fire({
        title : "Editar",
        icon : "success",
        text : JSON.stringify(data),
        showConfirmButton: false,
        timer: 1500
      });
      this.router.navigate(['Verprofesor']);
    }, error => {
    console.error('Error al editar la escuela:', error); // <-- LOG 6
    Swal.fire('Error', 'No se pudo editar la escuela', 'error');
  });

  }

}
