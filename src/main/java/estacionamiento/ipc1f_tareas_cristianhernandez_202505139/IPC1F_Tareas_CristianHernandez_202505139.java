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
        int[] numeros = null;      // Arreglo unidimensional
        int[][] matriz = null;     // Arreglo bidimensional
        
        System.out.println("=================================================");
        System.out.println("   " + NOMBRE_PROGRAMA);
        System.out.println("=================================================\n");
        
        // Probar ingreso de matriz
        matriz = ingresarYValidarMatriz(scanner);
        
        // Probar procesamiento de matriz
        if (matriz != null) {
            procesarMatrizBidimensional(matriz);
        }
        
        scanner.close();
    }
    
    /**
     * Método para ingresar y validar una matriz (arreglo bidimensional)
     * @param scanner Objeto Scanner para entrada de datos
     * @return Matriz de números validados
     */
    public static int[][] ingresarYValidarMatriz(Scanner scanner) {
        System.out.println("\n---------- INGRESO DE MATRIZ ----------");
        
        // Validar número de filas
        int filas = 0;
        boolean filasValidas = false;
        do {
            System.out.print("¿Número de filas? (1-6): ");
            String entrada = scanner.nextLine().trim();
            
            try {
                filas = Integer.parseInt(entrada);
                if (filas >= 1 && filas <= 6) {
                    filasValidas = true;
                } else {
                    System.out.println("   >>> Error: Las filas deben ser entre 1 y 6. <<<");
                }
            } catch (NumberFormatException e) {
                System.out.println("   >>> Error: Debe ingresar un número entero válido. <<<");
            }
        } while (!filasValidas);
        
        // Validar número de columnas
        int columnas = 0;
        boolean columnasValidas = false;
        do {
            System.out.print("¿Número de columnas? (1-6): ");
            String entrada = scanner.nextLine().trim();
            
            try {
                columnas = Integer.parseInt(entrada);
                if (columnas >= 1 && columnas <= 6) {
                    columnasValidas = true;
                } else {
                    System.out.println("   >>> Error: Las columnas deben ser entre 1 y 6. <<<");
                }
            } catch (NumberFormatException e) {
                System.out.println("   >>> Error: Debe ingresar un número entero válido. <<<");
            }
        } while (!columnasValidas);
        
        int[][] matriz = new int[filas][columnas];
        
        // Llenar la matriz con números validados
        System.out.println("\nIngrese los valores de la matriz (1-50):");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("   Matriz[" + i + "][" + j + "] = ");
                int valor = validarNumero(scanner, "   Ingrese valor (1-50): ", 1, 50);
                matriz[i][j] = valor;
            }
            System.out.println();
        }
        
        System.out.println("*** Matriz de " + filas + "x" + columnas + " ingresada correctamente ***\n");
        return matriz;
    }
    
    /**
     * Procesa la matriz bidimensional y muestra su contenido y cálculos
     * @param matriz Matriz a procesar
     */
    public static void procesarMatrizBidimensional(int[][] matriz) {
        if (matriz == null || matriz.length == 0) {
            System.out.println("\n*** La matriz está vacía ***\n");
            return;
        }
        
        System.out.println("\n---------- MATRIZ BIDIMENSIONAL ----------");
        
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int sumaTotalMatriz = 0;
        int[] sumaPorFila = new int[filas];
        
        // Calcular sumas y mostrar la matriz
        System.out.println("\nContenido de la matriz:");
        System.out.print("        ");
        for (int j = 0; j < columnas; j++) {
            System.out.printf("Col %-2d ", j);
        }
        System.out.println("   Suma Fila");
        System.out.println("        " + "-".repeat(columnas * 8 + 12));
        
        for (int i = 0; i < filas; i++) {
            System.out.printf("Fila %-2d | ", i);
            int sumaFila = 0;
            for (int j = 0; j < columnas; j++) {
                System.out.printf("%-6d ", matriz[i][j]);
                sumaFila += matriz[i][j];
                sumaTotalMatriz += matriz[i][j];
            }
            sumaPorFila[i] = sumaFila;
            System.out.printf("| %-6d\n", sumaFila);
        }
        
        System.out.println("        " + "-".repeat(columnas * 8 + 12));
        
        // Mostrar sumas por columna
        System.out.print("Suma Col | ");
        for (int j = 0; j < columnas; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < filas; i++) {
                sumaColumna += matriz[i][j];
            }
            System.out.printf("%-6d ", sumaColumna);
        }
        System.out.println("|");
        
        System.out.println("\n---------- RESUMEN DE LA MATRIZ ----------");
        System.out.println("Dimensiones: " + filas + " x " + columnas);
        System.out.println("Total de elementos: " + (filas * columnas));
        System.out.println("Suma total de todos los elementos: " + sumaTotalMatriz);
        System.out.println("Suma por fila:");
        for (int i = 0; i < filas; i++) {
            System.out.println("   Fila " + i + ": " + sumaPorFila[i]);
        }
        System.out.println();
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