package Gui;
import java.util.Scanner;

import Control.Control;

public class Vista {
    private Scanner sc;
    Control control = new Control();
    public void menuPrincipal(){
        sc = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("""
                    Escoja la opcion que necesita:
                    1. Ingresar un curso 
                    2. Eliminar un curso
                    3. Mostar los cursos
                    4. Salir
                    """);
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    
                    System.out.println("Ingrese el codigo del estudiante");
                    String codigoEst = sc.nextLine();
                    System.out.println("Ingrese el nombre del curso ");
                    String nombreCurso = sc.nextLine();
                    control.agregarCursos(codigoEst,nombreCurso);
                    
                    
                    break;
                case 2:
                    try {
                        System.out.println("Ingrese el codigo del estudiante al que le eliminara del curso");
                        String codigoEstEliminar = sc.nextLine();
                        System.out.println("Ingrese el nombre del curso a eliminar");
                        String cursoEliminar = sc.nextLine();
                        control.eliminarCurso(codigoEstEliminar,cursoEliminar);
                    } catch (Exception e) {
                        System.out.println("Ingrese una opcion valida, es probable que esa persona o ese curso no exista");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el codigo del estudiante:");
                    String codigoEstu = sc.nextLine();
                    System.out.println("Los cursos de " + codigoEstu + " son: \n"+ control.mostrarCursos(codigoEstu));
                    break;
                case 4:
                    System.out.println("Gracias por usar el porgrama");
                default:
                    break;
            }
        }
        
    }
}
