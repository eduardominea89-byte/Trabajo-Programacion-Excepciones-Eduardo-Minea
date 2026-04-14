import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PracticaExcepciones {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("PRACTICA 1 - MANEJO DE EXCEPCIONES");
        System.out.println("========================================");

        apartado11();
        apartado12();
        apartado13();
        apartado14();
        apartado15();
        apartado16();
        apartado17();
        apartado18();

        System.out.println("\n========================================");
        System.out.println("FIN DEL PROGRAMA");
        System.out.println("========================================");
    }

    // =========================================================
    // 1.1 INTRODUCCION
    // =========================================================
    public static void apartado11() {
        System.out.println("\n----- 1.1 INTRODUCCION -----");
        System.out.println("Una excepcion es un error que ocurre durante la ejecucion del programa.");
        System.out.println("Si no se controla, el programa puede terminar bruscamente.");

        try {
            int n = Integer.parseInt("123");
            System.out.println("Conversion correcta: " + n);
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir.");
        }

        try {
            int n = Integer.parseInt("abc");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Excepcion capturada: NumberFormatException");
            System.out.println("Mensaje: " + e.getMessage());
        }
    }

    // =========================================================
    // 1.2 EXPLORANDO LA PILA DE LLAMADAS
    // =========================================================
    public static void apartado12() {
        System.out.println("\n----- 1.2 EXPLORANDO LA PILA DE LLAMADAS -----");
        System.out.println("Llamadas normales sin error:");

        metodoA();
    }

    public static void metodoA() {
        System.out.println("Entra en metodoA()");
        metodoB();
        System.out.println("Sale de metodoA()");
    }

    public static void metodoB() {
        System.out.println("Entra en metodoB()");
        metodoC();
        System.out.println("Sale de metodoB()");
    }

    public static void metodoC() {
        System.out.println("Entra en metodoC()");
        System.out.println("Sale de metodoC()");
    }

    // =========================================================
    // 1.3 EXCEPCIONES Y PILA DE LLAMADAS
    // =========================================================
    public static void apartado13() {
        System.out.println("\n----- 1.3 EXCEPCIONES Y PILA DE LLAMADAS -----");
        System.out.println("Ahora provocamos una division por cero.");

        try {
            metodoAError();
        } catch (ArithmeticException e) {
            System.out.println("Excepcion capturada en el metodo superior.");
            System.out.println("Tipo: " + e);
            System.out.println("Rastreo de pila:");
            e.printStackTrace();
        }
    }

    public static void metodoAError() {
        System.out.println("Entra en metodoAError()");
        metodoBError();
        System.out.println("Sale de metodoAError()");
    }

    public static void metodoBError() {
        System.out.println("Entra en metodoBError()");
        metodoCError();
        System.out.println("Sale de metodoBError()");
    }

    public static void metodoCError() {
        System.out.println("Entra en metodoCError()");
        int x = 1 / 0;
        System.out.println(x);
        System.out.println("Sale de metodoCError()");
    }

    // =========================================================
    // 1.4 THROWABLE, ERROR, EXCEPTION Y RUNTIMEEXCEPTION
    // =========================================================
    public static void apartado14() {
        System.out.println("\n----- 1.4 THROWABLE, ERROR, EXCEPTION Y RUNTIMEEXCEPTION -----");

        System.out.println("Ejemplo de checked exception: FileNotFoundException");
        try {
            leerArchivo("archivo_inexistente.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Excepcion checked capturada: " + e);
        }

        System.out.println("\nEjemplo de unchecked exception: NumberFormatException");
        try {
            int n = Integer.parseInt("hola");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Excepcion unchecked capturada: " + e);
        }
    }

    public static void leerArchivo(String nombre) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(nombre));
        if (sc.hasNext()) {
            System.out.println("Primer dato: " + sc.next());
        }
        sc.close();
    }

    // =========================================================
    // 1.5 OPERACIONES DE MANEJO DE EXCEPCIONES
    // throws, throw y catch
    // =========================================================
    public static void apartado15() {
        System.out.println("\n----- 1.5 OPERACIONES DE MANEJO DE EXCEPCIONES -----");

        System.out.println("Probamos un metodo con IllegalArgumentException:");
        try {
            comprobarEdad(18);
            System.out.println("Edad 18 correcta.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            comprobarEdad(-2);
            System.out.println("Edad -2 correcta.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProbamos un metodo con una excepcion propia:");
        try {
            numeroMagico(8);
        } catch (MiExcepcion e) {
            System.out.println("Excepcion propia capturada: " + e.getMessage());
        }

        try {
            numeroMagico(5);
            System.out.println("El numero 5 no produce excepcion.");
        } catch (MiExcepcion e) {
            System.out.println(e.getMessage());
        }
    }

    public static void comprobarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
    }

    public static void numeroMagico(int n) throws MiExcepcion {
        if (n == 8) {
            throw new MiExcepcion("Has introducido el numero magico 8.");
        }
    }

    // =========================================================
    // 1.6 TRY-CATCH-FINALLY
    // =========================================================
    public static void apartado16() {
        System.out.println("\n----- 1.6 TRY-CATCH-FINALLY -----");

        System.out.println("Caso 1: archivo que no existe");
        abrirArchivoConFinally("no_existe.txt");

        System.out.println("\nCaso 2: ejemplo con finally y division por cero");
        try {
            metodoFinally();
        } catch (ArithmeticException e) {
            System.out.println("La excepcion sube y se captura fuera del metodo.");
        }
    }

    public static void abrirArchivoConFinally(String nombre) {
        Scanner sc = null;

        try {
            System.out.println("Intentando abrir el archivo: " + nombre);
            sc = new Scanner(new File(nombre));
            System.out.println("Archivo abierto correctamente.");

            if (sc.hasNext()) {
                System.out.println("Primer dato: " + sc.next());
            } else {
                System.out.println("El archivo esta vacio.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
            System.out.println("Mensaje: " + e.getMessage());

        } finally {
            System.out.println("Entramos en finally.");
            if (sc != null) {
                sc.close();
                System.out.println("Scanner cerrado.");
            } else {
                System.out.println("No habia nada que cerrar.");
            }
        }

        System.out.println("El programa continua despues del try-catch-finally.");
    }

    public static void metodoFinally() {
        try {
            System.out.println("Voy a dividir entre 0...");
            int x = 1 / 0;
            System.out.println(x);
        } finally {
            System.out.println("El bloque finally se ejecuta siempre.");
        }
    }

    // =========================================================
    // 1.7 CLASES DE EXCEPCION USADAS COMUNMENTE
    // =========================================================
    public static void apartado17() {
        System.out.println("\n----- 1.7 CLASES DE EXCEPCION USADAS COMUNMENTE -----");

        // ArrayIndexOutOfBoundsException
        try {
            int[] v = new int[3];
            System.out.println(v[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Capturada ArrayIndexOutOfBoundsException");
        }

        // NullPointerException
        try {
            String[] cadenas = new String[2];
            System.out.println(cadenas[0].length());
        } catch (NullPointerException e) {
            System.out.println("Capturada NullPointerException");
        }

        // NumberFormatException
        try {
            int n = Integer.parseInt("abc");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Capturada NumberFormatException");
        }

        // ClassCastException
        try {
            Object o = new Object();
            Integer i = (Integer) o;
            System.out.println(i);
        } catch (ClassCastException e) {
            System.out.println("Capturada ClassCastException");
        }

        // IllegalArgumentException
        try {
            raizCuadrada(-9);
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada IllegalArgumentException: " + e.getMessage());
        }

        // IllegalStateException
        try {
            Bombilla b = new Bombilla();
            b.encender();
            b.encender();
        } catch (IllegalStateException e) {
            System.out.println("Capturada IllegalStateException: " + e.getMessage());
        }
    }

    public static double raizCuadrada(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("No se puede hacer la raiz cuadrada de un numero negativo.");
        }
        return Math.sqrt(x);
    }

    // =========================================================
    // 1.8 CREANDO NUESTRAS PROPIAS CLASES DE EXCEPCIONES
    // =========================================================
    public static void apartado18() {
        System.out.println("\n----- 1.8 CREANDO NUESTRAS PROPIAS CLASES DE EXCEPCIONES -----");

        try {
            saludarNumero(4);
            saludarNumero(8);
            System.out.println("Esta linea no se ejecuta si aparece la excepcion.");
        } catch (MiExcepcion e) {
            System.out.println("Se ha capturado la excepcion propia.");
            System.out.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saludarNumero(int n) throws MiExcepcion {
        if (n == 8) {
            throw new MiExcepcion("El numero 8 activa nuestra excepcion personalizada.");
        }
        System.out.println("Hola, el numero es " + n);
    }

    // =========================================================
    // CLASE AUXILIAR PARA IllegalStateException
    // =========================================================
    static class Bombilla {
        private boolean encendida;

        public Bombilla() {
            encendida = false;
        }

        public void encender() {
            if (encendida) {
                throw new IllegalStateException("La bombilla ya estaba encendida.");
            }
            encendida = true;
            System.out.println("Bombilla encendida.");
        }
    }

    // =========================================================
    // EXCEPCION PROPIA
    // =========================================================
    static class MiExcepcion extends Exception {
        public MiExcepcion(String mensaje) {
            super(mensaje);
        }
    }
}
