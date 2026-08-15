package estacionamiento.ipc1f_tareas_cristianhernandez_202505139;

/**
 * Tarea 2 - Fundamentos de Java
 * Universidad San Carlos de Guatemala
 * Facultad de Ingeniería - Ingeniería en Ciencias y Sistemas
 * 
 * @author Cristian Hernandez
 * @version 1.0
 * @date 01/08/2026
 */

import java.util.Scanner;

public class IPC1F_Tareas_CristianHernandez_202505139 {
    
    // Declaración de variables con diferentes tipos de datos
    private static int contadorNumeros = 0;        // int - cuenta los números ingresados
    private static double sumaTotal = 0.0;         // double - acumula la suma total
    private static char opcionMenu = ' ';          // char - almacena la opción del menú
    private static boolean datosIngresados = false; // boolean - verifica si hay datos
    private static final String NOMBRE_PROGRAMA = "Sistema de Análisis de Datos"; // String
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=================================================");
        System.out.println("   " + NOMBRE_PROGRAMA);
        System.out.println("=================================================\n");
        
        // Prueba de validación de números
        System.out.println("*** Prueba de validación de números ***");
        int numeroPrueba = validarNumero(scanner, "Ingrese un número (1-100): ", 1, 100);
        System.out.println("Número válido ingresado: " + numeroPrueba);
        
        // Prueba de validación de caracteres
        char letraPrueba = validarChar(scanner, "Ingrese una opción (1-5): ");
        System.out.println("Carácter válido ingresado: " + letraPrueba);
        
        scanner.close();
    }
    
    /**
     * Valida que el número ingresado sea entero y esté dentro del rango especificado
     * @param scanner Objeto Scanner para entrada de datos
     * @param mensaje Mensaje a mostrar al usuario
     * @param minimo Valor mínimo permitido
     * @param maximo Valor máximo permitido
     * @return Número validado
     */
    public static int validarNumero(Scanner scanner, String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean valido = false;
        
        do {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            
            try {
                numero = Integer.parseInt(entrada);
                if (numero >= minimo && numero <= maximo) {
                    valido = true;
                } else {
                    System.out.println("   >>> Error: El número debe estar entre " + minimo + " y " + maximo + ". <<<");
                }
            } catch (NumberFormatException e) {
                System.out.println("   >>> Error: Debe ingresar un número entero válido. <<<");
            }
        } while (!valido);
        
        return numero;
    }
    
    /**
     * Valida que el carácter ingresado sea una opción válida
     * @param scanner Objeto Scanner para entrada de datos
     * @param mensaje Mensaje a mostrar al usuario
     * @return Carácter validado
     */
    public static char validarChar(Scanner scanner, String mensaje) {
        char opcion;
        boolean valido = false;
        
        do {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            
            if (entrada.length() == 1) {
                opcion = entrada.charAt(0);
                // Validar que sea una opción del 1 al 5
                if (opcion >= '1' && opcion <= '5') {
                    valido = true;
                    return opcion;
                } else {
                    System.out.println("   >>> Error: Opción no válida. Use 1-5. <<<");
                }
            } else {
                System.out.println("   >>> Error: Debe ingresar un solo carácter. <<<");
            }
        } while (!valido);
        
        return '0'; // Nunca se alcanza
    }
}