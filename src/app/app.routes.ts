import { Routes } from '@angular/router';
import { AlumnoComponent } from './Componentes/Alumnos/alumno/alumno.component';
import { AlumnoGuardarComponent } from './Componentes/Alumnos/alumno-guardar/alumno-guardar.component';
import { AlumnoEditarComponent } from './Componentes/Alumnos/alumno-editar/alumno-editar.component';
import { ProfesorComponent } from './Componentes/Profesores/profesor/profesor.component';
import { ProfesorGuardarComponent } from './Componentes/Profesores/profesor-guardar/profesor-guardar.component';
import { ProfesorEditarComponent } from './Componentes/Profesores/profesor-editar/profesor-editar.component';
import { MateriaComponent } from './Componentes/Materias/materia/materia.component';
import { MateriaListarComponent } from './Componentes/Materias/materia-listar/materia-listar.component';
import { MateriaEditarComponent } from './Componentes/Materias/materia-editar/materia-editar.component';
import { EscuelaComponent } from './Componentes/Escuelas/escuela/escuela.component';
import { EscuelaModificarComponent } from './Componentes/Escuelas/escuela-modificar/escuela-modificar.component';
import { EscuelaAgregarComponent } from './Componentes/Escuelas/escuela-agregar/escuela-agregar.component';

export const routes: Routes = [
  //Alumnos
  {path:'AlumnosListar', component:AlumnoComponent},
  {path: 'Alumnosguarda', component: AlumnoGuardarComponent},
  {path: 'Alumnoeditar/:matricula', component: AlumnoEditarComponent},
  //Profesor
  { path: 'Verprofesor', component: ProfesorComponent },
  { path: 'guardarProfesor', component: ProfesorGuardarComponent },
  { path: 'editarProfesor/:idProfesor', component: ProfesorEditarComponent },
  //Materia
  { path: 'agregarMateria', component: MateriaComponent },
  { path: 'VerMateria', component: MateriaListarComponent },
  { path: 'editarMateria/:idMateria', component:MateriaEditarComponent },
  //Escuela
  { path:'listarEscuela', component: EscuelaComponent },
  { path: 'editarEscuela/:idEscuela', component: EscuelaModificarComponent },
  { path:'guardarEscuela', component: EscuelaAgregarComponent }
];
