package cuentas; 
// (1) La clase forma parte del paquete cuentas.

/**
 * ED04 - Refactorización clase Deposito
 * Clase principal que ejecuta operaciones sobre una cuenta bancaria.
 * @author Joan Sebastià Salas Suau
 */
public class Deposito {

    public static void main(String[] args) {

        // 2) Se cambia el nombre de la variable miCuenta por cuenta1
        CCuenta cuenta1;
        double saldoActual;

        cuenta1 = new CCuenta(
                "Antonio López",
                "1000-2365-85-1230456789",
                2500,
                0.02
        );

        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        // (3) Se introduce el método operativa_cuenta que engloba
        // las sentencias que operan con el objeto cuenta1
        operativa_cuenta(cuenta1, 2300f);
        operativa_cuenta(cuenta1, 695f);

        System.out.println("Saldo final: " + cuenta1.estado());
    }

    /**
     * Método que centraliza las operaciones sobre la cuenta.
     * @param cuenta objeto cuenta sobre el que se opera
     * @param cantidad cantidad de dinero (float)  <-- (5)
     */
    
    // Método que engloba las operaciones del main sobre cuenta1
    // Se añade el nuevo parámetro cantidad de tipo float
    public static void operativa_cuenta(CCuenta cuenta, float cantidad) {

        try {
            System.out.println("Intentando retirar: " + cantidad);
            cuenta.retirar(cantidad);

            System.out.println("Intentando ingresar: " + cantidad);
            cuenta.ingresar(cantidad);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
