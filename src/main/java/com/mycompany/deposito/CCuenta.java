package cuentas;
// (1) La clase pertenece al paquete cuentas.

/**
 * Clase que representa una cuenta bancaria.
 * Permite consultar saldo, ingresar y retirar dinero.
 * @author Joan Sebastià Salas Suau
 */
public class CCuenta {

    // (4) Encapsulación de atributos (private)
    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInteres;

    public CCuenta() {
    }

    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    public double estado() {
        return saldo;
    }

    public void ingresar(double cantidad) throws Exception {

        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");

        saldo += cantidad;
    }

    public void retirar(double cantidad) throws Exception {

        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");

        if (saldo < cantidad)
            throw new Exception("No hay suficiente saldo");

        saldo -= cantidad;
    }

    // Getters (refuerzan la encapsulación - apartado 4)

    public String getNombre() {
        return nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}
