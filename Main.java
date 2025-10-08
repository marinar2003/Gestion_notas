import java.util.Scanner;
/***
 * Desarrollar un sistema de gestion de notas academicas, el mismo esta compuesto por las siguientes clases:
> Alumno: (10%)
  * legajo
  * nombre
  * String[] materias
  * int[] notas
(la cantidad de materias debe estar definida en el constructor de la clase)

> Examen: (10%)
  * Alumno[] alumnos 
  * int notaAprobacion
(la cantidad de alumnos y la nota minima de aprobacion deben estar definidas en el constructor de la clase)

A desarrollar:
1) Se requiere que el sistema permita la carga de los datos de los alumnos junto con su nota (estos datos deben parametrizarse en la main,
   no es necesario usar Scanner para la carga por teclado)  (20%)
2) Mostrar un listado con todos los datos de los alumnos cargados y al lado de cada materia un texto que indique 
   si la materia esta APROBADA o REPROBADA si la califiacion que tiene es menor a la nota de aprobacion requerida (15%)
3) Calcular y mostar los promedios totales obtenidos por cada alumno (15%)
4) Calcular y mostrar el nombre del alumno y las materias que tengan una nota superior al promedio general del alumno (15%)
5) Implementar un menú de opciones para ejecutar los pasos anteriores (15%)

 */

public class Main {

	
	public static void main(String[] args) {
		//Creacion del objeto examen
		Examen examen = new Examen(3,6); // el objeto tiene 3 alumnos y se aprueba con una nota superior o igual a 7
		
		
		//Creacion del alumno 1
		Alumno alumno = new Alumno(4,"Marina",3);
		alumno.cargarMateriaYnotas(0, "Programacion", 7); //Llamamos al metodo cargar materia y notas
		alumno.cargarMateriaYnotas(1,"Ingles", 6);
		alumno.cargarMateriaYnotas(2, "Matematicas", 8);
		examen.agregarAlumno(alumno,0);//Cargamos los datos del alumno al array
		
		
		
		//Creacion del alumno 2
		Alumno alumno2 = new Alumno(23,"Paula",2);
		alumno2.cargarMateriaYnotas(0, "Geografia", 4);//Llamamos al metodo cargar materia y notas
		alumno2.cargarMateriaYnotas(1, "Computacion", 10);
		examen.agregarAlumno(alumno2,1);//Cargamos los datos del alumno al array
		
		
		//Creacion del alumno 3
		Alumno alumno3 = new Alumno(16,"Sabrina",4);
		alumno3.cargarMateriaYnotas(0,"Educacion Fisica", 8);
		alumno3.cargarMateriaYnotas(1, "Sistemas operativos", 7);
		alumno3.cargarMateriaYnotas(2,"Matematicas", 5);
		alumno3.cargarMateriaYnotas(3,"Ingles", 6);
		examen.agregarAlumno(alumno3,2);//Cargamos los datos del alumno al array
		
		
		Scanner teclado = new Scanner(System.in);// creacion del objeto Scanner
		
		int opcion = -1;
		//Bucle do while para implementar in switch para el menu del ejercicio
		do {
			System.out.println("\n--- SISTEMA DE GESTIÓN DE NOTAS ---");
	        System.out.println("1. Mostrar listado de notas y estado (Aprobado/Reprobado)");
	        System.out.println("2. Calcular y mostrar promedios totales por alumno");
	        System.out.println("3. Mostrar materias con nota superior al promedio del alumno");
	        System.out.println("0. Salir del programa");
	        System.out.print("Ingrese su opción: ");
	       
	        opcion = teclado.nextInt();
	        teclado.nextLine(); // Limpia la nueva línea del buffer
	        
	        switch (opcion) {
            case 1:
                examen.mostrarDatos(); // Llama al método del Punto mostrar datos
                break;
            case 2:
                examen.mostrarPromedio(); // Llama al método mostrar promedio
                break;
            case 3:
                examen.mostrarMateriasSuperioresAlPromedio(); // Llama al método mostrar materia superior al promedio
                break;
            case 0:
                System.out.println("Saliendo del sistema. ¡Hasta luego!");
                break;
            default:
                System.out.println("Opción no reconocida. Por favor, ingrese un número entre 0 y 3.");
                break;
	        }
        } while (opcion != 0); //condicion para salir del bucle
	}
  }

	



