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
        int[] numeros = null; // Arreglo unidimensional
        
        System.out.println("=================================================");
        System.out.println("   " + NOMBRE_PROGRAMA);
        System.out.println("=================================================\n");
        
        // Ingresar números en el arreglo
        numeros = ingresarYValidarNumeros(scanner);
        
        // Procesar el arreglo y mostrar estadísticas
        if (numeros != null) {
            procesarArregloUnidimensional(numeros);
        }
        
        scanner.close();
    }
    
    /**
     * Método para ingresar y validar números para el arreglo unidimensional
     * @param scanner Objeto Scanner para entrada de datos
     * @return Arreglo de números validados
     */
    public static int[] ingresarYValidarNumeros(Scanner scanner) {
        System.out.println("\n---------- INGRESO DE NÚMEROS ----------");
        
        // Validar tamaño del arreglo
        int tamaño = 0;
        boolean tamañoValido = false;
        do {
            System.out.print("¿Cuántos números desea ingresar? (1-20): ");
            String entrada = scanner.nextLine().trim();
            
            try {
                tamaño = Integer.parseInt(entrada);
                if (tamaño >= 1 && tamaño <= 20) {
                    tamañoValido = true;
                } else {
                    System.out.println("   >>> Error: El tamaño debe ser entre 1 y 20. <<<");
                }
            } catch (NumberFormatException e) {
                System.out.println("   >>> Error: Debe ingresar un número entero válido. <<<");
            }
        } while (!tamañoValido);
        
        int[] numeros = new int[tamaño];
        contadorNumeros = 0;
        sumaTotal = 0.0;
        
        // Ingresar cada número con validación
        for (int i = 0; i < tamaño; i++) {
            System.out.println("\nNúmero " + (i + 1) + " de " + tamaño + ":");
            int numero = validarNumero(scanner, "   Ingrese un número (1-100): ", 1, 100);
            numeros[i] = numero;
            contadorNumeros++;
            sumaTotal += numero;
        }
        
        System.out.println("\n*** " + tamaño + " números ingresados correctamente ***\n");
        return numeros;
    }
    
    /**
     * Procesa el arreglo unidimensional y muestra sus estadísticas
     * @param arreglo Arreglo de números a procesar
     */
    public static void procesarArregloUnidimensional(int[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            System.out.println("\n*** El arreglo está vacío ***\n");
            return;
        }
        
        System.out.println("\n---------- ESTADÍSTICAS DEL ARREGLO 1D ----------");
        
        // Calcular máximo, mínimo y promedio
        int maximo = arreglo[0];
        int minimo = arreglo[0];
        double suma = 0;
        
        for (int i = 0; i < arreglo.length; i++) {
            suma += arreglo[i];
            if (arreglo[i] > maximo) {
                maximo = arreglo[i];
            }
            if (arreglo[i] < minimo) {
                minimo = arreglo[i];
            }
        }
        
        double promedio = suma / arreglo.length;
        
        // Mostrar resultados
        System.out.println("Números ingresados: " + arreglo.length);
        System.out.println("Valor máximo: " + maximo);
        System.out.println("Valor mínimo: " + minimo);
        System.out.println("Suma total: " + (int)suma);
        System.out.printf("Promedio: %.2f\n", promedio);
        
        // Mostrar el arreglo completo
        System.out.println("\nContenido del arreglo:");
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]\n");
    }
    
    // ========== MÉTODOS DE VALIDACIÓN ==========
    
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
    
    public static char validarChar(Scanner scanner, String mensaje) {
        char opcion;
        boolean valido = false;
        
        do {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            
            if (entrada.length() == 1) {
                opcion = entrada.charAt(0);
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
        
        return '0';
    }
}