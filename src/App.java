import java.util.Scanner;

public class App {

        static String nombre="N/A";
        static int nota1,nota2,nota3;
        static double promedio;
    public static void main(String[] args) throws Exception {
        
    /* 
    Crear un programa en consola que simule un sistema 
    muy básico para gestionar la información de un solo 
    estudiante a la vez, utilizando funciones para organizar 
    las diferentes tareas.
    */    
    
    Scanner input= new Scanner (System.in);
    
    int opcion;
    do{
    
    System.out.println("""

        Bienvenido a nuestro sistema de informacion
        
        --- Sistema de Registro de Estudiantes ---

        1. Registrar datos de un estudiante
        2. Mostrar datos del estudiante actual
        3. Calcular promedio de notas del estudiante actual
        0. Salir
        Ingrese su opcion:
        """);
        
        opcion=input.nextInt();

        switch (opcion) {
            case 1:
                registrarEstudiante(input);
                break;
            case 2:
                mostrarInfoEstudiante(nombre,nota1,nota2,nota3);
                break;
            case 3:
                calcularPromedioEstudiante(nombre, promedio);
                break;
            case 0:
                
                break;
            default:
            System.out.println("Opcion invalida");
                break;
        }

    }while(opcion!=0);
    System.out.println("Saliendo del programa...");  

    input.close();
    }

    private static void calcularPromedioEstudiante(String nombre, double promedio) {
        promedio=(nota1+nota2+nota3)/3.0;

        if (promedio<3) {
            System.out.println("Lo lamento, reprobaste.");
            System.out.printf("Tu promedio fue de : %.2f",promedio);
        } else {
            System.out.printf("Felicidades %s",nombre+" aprobaste la materia!");
            System.out.printf("Tu promedio fue de : %.2f",promedio);
        }
    }

    private static void mostrarInfoEstudiante(String nombre, int nota1, int nota2, int nota3) {
        System.out.println("== Datos del estudiante == ");
        System.out.printf("Nombre: %s\n", nombre);
        System.out.printf("Nota 1: %d\n", nota1);
        System.out.printf("Nota 2: %d\n", nota2);
        System.out.printf("Nota 3: %d\n", nota3);
    }


    private static void registrarEstudiante(Scanner input) {

        System.out.println("Bienvenido, digita tu nombre por favor");
        nombre=input.next();

        System.out.println("A continuacion, digite sus 3 notas");
        do{
        System.out.print("Primera nota: ");
        nota1=input.nextInt();
        if(nota1<0||nota1>5){
            System.out.println("Nota invalida. Debe estar entre 0 y 5.");
            }
        }while(nota1<0||nota1>5);
        input.nextLine();

        do{
        System.out.print("Segunda nota: ");
        nota2=input.nextInt();
        if(nota2<0||nota2>5){
            System.out.println("Nota invalida. Debe estar entre 0 y 5.");
            }
        }while(nota2<0||nota2>5);
        input.nextLine();

        do{
        System.out.print("Tercera nota: ");
        nota3=input.nextInt();
            if(nota3<0||nota3>5){
            System.out.println("Nota invalida. Debe estar entre 0 y 5.");
        }
        }while(nota3<0||nota3>5);
        input.nextLine();

    }

    
}
