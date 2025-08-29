import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceEscuelaService } from '../../../ServiceEscuela/service-escuela.service';
import { Escuela } from '../../../Entidades/Escuela';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-escuela-modificar',
  imports: [CommonModule,FormsModule],
  templateUrl: './escuela-modificar.component.html',
  styleUrl: './escuela-modificar.component.css'
})
export class EscuelaModificarComponent implements OnInit{
      constructor(private router : Router, private service : ServiceEscuelaService,
    private route : ActivatedRoute
  ){}

  escuela : Escuela = new Escuela();

  ngOnInit(): void {
    const idEscuela = this.route.snapshot.paramMap.get('idEscuela');
    console.log('ID recibido desde ruta:', idEscuela)
    if(idEscuela){
      this.buscar(Number(idEscuela));
    }
  }

  buscar(idEscuela : number){
    console.log('Buscando escuela con ID:', idEscuela); // <-- LOG 2
    this.service.buscarEscuela(idEscuela).subscribe(data =>{
      this.escuela = data;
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
    console.log('Datos que se enviarán al backend:', this.escuela)
    this.service.editarEscuela(this.escuela).subscribe(data=>{
       console.log('Respuesta del backend:', data);
      Swal.fire({
        title : "Editar",
        icon : "success",
        text : JSON.stringify(data),
        showConfirmButton: false,
        timer: 1500
      });
      this.router.navigate(['listarEscuela']);
    }, error => {
    console.error('Error al editar la escuela:', error); // <-- LOG 6
    Swal.fire('Error', 'No se pudo editar la escuela', 'error');
  });

  }

}
