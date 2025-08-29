import { Component } from '@angular/core';
import { ServiceAlumnoService } from '../../../Services/service-alumno.service';
import { ActivatedRoute, Router } from '@angular/router';
import { Alumno } from '../../../Entidades/Alumno';
import Swal from 'sweetalert2';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-alumno-editar',
  imports: [FormsModule,CommonModule],
  templateUrl: './alumno-editar.component.html',
  styleUrl: './alumno-editar.component.css'
})
export class AlumnoEditarComponent {
          constructor(private router : Router, private service : ServiceAlumnoService,
    private route : ActivatedRoute
  ){}

  alumno : Alumno = new Alumno();

  ngOnInit(): void {
    const matricula = this.route.snapshot.paramMap.get('matricula');
    console.log('ID recibido desde ruta:', matricula)
    if(matricula){
      this.buscar(Number(matricula));
    }
  }

  buscar(matricula : number){
    console.log('Buscando escuela con ID:', matricula); // <-- LOG 2
    this.service.buscarAlumno(matricula).subscribe(data =>{
      this.alumno = data;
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
    console.log('Datos que se enviarán al backend:', this.alumno)
    this.service.editarAlumno(this.alumno).subscribe(data=>{
       console.log('Respuesta del backend:', data);
      Swal.fire({
        title : "Editar",
        icon : "success",
        text : JSON.stringify(data),
        showConfirmButton: false,
        timer: 1500
      });
      this.router.navigate(['AlumnosListar']);
    }, error => {
    console.error('Error al editar la escuela:', error); // <-- LOG 6
    Swal.fire('Error', 'No se pudo editar la escuela', 'error');
  });

  }

}
