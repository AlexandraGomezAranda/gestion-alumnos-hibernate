package vista;

import java.util.Scanner;
import modelo.Alumno;
import control.AlumnoDAO;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AlumnoDAO dao = new AlumnoDAO();

        System.out.println("--- GESTIÓN DE ALUMNOS (ALTA) ---");
        
        System.out.print("Introduce nombre: ");
        String nombre = sc.nextLine();
        
        System.out.print("Introduce apellidos: ");
        String apellidos = sc.nextLine();
        
        System.out.print("Introduce curso: ");
        String curso = sc.nextLine();
        
        System.out.print("Introduce edad: ");
        int edad = Integer.parseInt(sc.nextLine());
        
        System.out.print("Número de asignaturas matriculadas: ");
        int numAsig = Integer.parseInt(sc.nextLine());

        // Creamos el objeto con los datos
        Alumno alu = new Alumno(nombre, apellidos, curso, edad, numAsig);
        
        // Llamamos al método del DAO para guardar
        dao.guardarAlumno(alu);

        System.out.println("Proceso finalizado.");
        sc.close();
        
        // Cerramos la factoría de sesiones al terminar
        System.exit(0); 
    }
}