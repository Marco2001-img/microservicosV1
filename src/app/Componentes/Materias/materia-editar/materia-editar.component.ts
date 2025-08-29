import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceMateriaService } from '../../../ServiceMateria/service-materia.service';
import { Materia } from '../../../Entidades/Materia';
import Swal from 'sweetalert2';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-materia-editar',
  imports: [FormsModule,CommonModule],
  templateUrl: './materia-editar.component.html',
  styleUrl: './materia-editar.component.css'
})
export class MateriaEditarComponent {
              constructor(private router : Router, private service : ServiceMateriaService,
    private route : ActivatedRoute
  ){}

  materia : Materia = new Materia();

  ngOnInit(): void {
    const idMateria = this.route.snapshot.paramMap.get('idMateria');
    console.log('ID recibido desde ruta:', idMateria)
    if(idMateria){
      this.buscar(Number(idMateria));
    }
  }

  buscar(idMateria : number){
    console.log('Buscando escuela con ID:', idMateria); // <-- LOG 2
    this.service.buscarMateria(idMateria).subscribe(data =>{
      this.materia = data;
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
    console.log('Datos que se enviarán al backend:', this.materia)
    this.service.editarMateria(this.materia).subscribe(data=>{
       console.log('Respuesta del backend:', data);
      Swal.fire({
        title : "Editar",
        icon : "success",
        text : JSON.stringify(data),
        showConfirmButton: false,
        timer: 1500
      });
      this.router.navigate(['VerMateria']);
    }, error => {
    console.error('Error al editar la escuela:', error); // <-- LOG 6
    Swal.fire('Error', 'No se pudo editar la escuela', 'error');
  });

  }

}
