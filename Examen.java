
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
public class Examen{
	//atributos de la calse
	private  Alumno[] alumnos;
	private int notaAprobacion;
	//constructor de la clase
	public Examen(int cantAlumnos, int notaAprobacion) {
        this.alumnos = new Alumno[cantAlumnos];
        this.notaAprobacion = notaAprobacion;
		
	}
	//Getters 
	public Alumno[] getAlumnos() {
        return alumnos;
    }

    public int getNotaAprobacion() {
        return notaAprobacion;
    }
	//Metodos
    public void agregarAlumno(Alumno alumno, int posicion) { //agrega el alumno creado en el main en la posicion indicada
       
        if (posicion >= 0 && posicion < this.alumnos.length) { // condicion para agregar al alumno
            this.alumnos[posicion] = alumno;
        }
    }
	
	public void mostrarDatos() {
		System.out.println("\n---- DATOS PERSONALES Y ACADEMICOS ----\n");
		for(Alumno alumno: this.alumnos){ // recorremos el array de alumno
			
				System.out.println("Alumno: " + alumno.getNombre());//imprimimos el nombre del alumno
				System.out.println("Legajo: " + alumno.getLegajo()+"\n");//imprimimos el legajo
				
				
				String[] materias = alumno.getMaterias();// llamamos al metodo getMaterias para guardarlo en la variable materias asi lo utilizamos en el for para recorrelo como parametro
	            int[] notas = alumno.getNotas();// llamamos al metodo getNotas para guardarlo en la variable notas asi lo utilizamos en el for 
	            
	           
	            for(int x=0; x < materias.length; x++) { // recorremos el array materias
	            	String materia = materias[x];
	                int nota = notas[x];
	                
	                String estado; // creamos la variable para guardar el resultado de aprobado o no
	                
	                if (nota >= this.notaAprobacion) {// comparamos la nota cn la nota de aprobacion para saber si esta aprobado o no
	                    estado = "APROBADA";
	                    System.out.println(materia + ": " + estado);
	                } else {						  // en caso de no cumplirse el if pasamos al else
	                    estado = "REPROBADA";
	                    System.out.println(materia + ": " + estado);
	                    
	                }
	            }
			}
			System.out.println("\n---------------------\n");
		}
	
	
	public void mostrarPromedio() {
		System.out.println("\n--- PROMEDIOS GENERALES POR ALUMNO ---\n");
		for(Alumno a : alumnos) {//recorremos el array 
			
			double promedio = a.calcularPromedio();//llamamos al metodo calcular promedio
			System.out.println("- " + a.getNombre() + ". Promedio Total: " +  promedio + "\n");
				
			}System.out.println("\n---------------------\n");
		}
	
	public void mostrarMateriasSuperioresAlPromedio() {
	    System.out.println("\n--- MATERIAS CON NOTA SUPERIOR AL PROMEDIO DEL ALUMNO ---");

	
	    for (Alumno alumno : this.alumnos) {// recorremos el array
	    
	    	double promedioAlumno = alumno.calcularPromedio();// llamamos al metodo calcular promedio
	        	   
	    	System.out.println("\nAlumno: " + alumno.getNombre());//mostramos el resultado por pantalla
	        System.out.println("Materias Superiores al promedio:" + promedioAlumno);
	               
	        String[] materias = alumno.getMaterias();// llamamos al metodo getMaterias para guardarlo en la variable materias asi lo utilizamos en el for para recorrelo como parametro
	        int[] notas = alumno.getNotas();// llamamos al metodo getNotas para guardarlo en la variable notas asi lo utilizamos en el for 
	               
	               
	            for (int x = 0; x < materias.length; x++) { // recorremos el array de materias para conocer las notas en ñas diferentes posiciones del mismo
	              int notaActual = notas[x]; // guardamos el valor de notas en la variable nota actual
	              String materiaActual = materias[x];// guardamos el valor de materias en la varaiblae materia actual
	                
	                 if (notaActual > promedioAlumno) {// comparamos la nota actual cn el promedio
	                       System.out.println(materiaActual + ". Nota: " +  notaActual);// mostramos por pantalla las materias con las notas mayores al promedio general del alumno
	                   }
	               }
	}
	    System.out.println(" ");
  }
}

	
		


