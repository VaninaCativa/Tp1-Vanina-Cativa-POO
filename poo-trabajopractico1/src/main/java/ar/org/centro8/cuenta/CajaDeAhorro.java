package ar.org.centro8.cuenta;

import ar.org.centro8.cliente.Cliente;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class CajaDeAhorro extends Cuenta {
// Public modificador mas sencillo , todos las clases tienen acceso
    private double tasaInteres;

    public CajaDeAhorro(int numeroCuenta, Cliente clienteAsociado, float saldo, double tasaInteres, float monto) {
        super(numeroCuenta, clienteAsociado, saldo);
        this.tasaInteres = tasaInteres;

    }

    @Override // esto vuela y crea un metodo llamado cobrarInteres
    public void depositarEfectivo(float monto) {

        super.depositarEfectivo(monto);

    }

    @Override
    public void extraerEfectivo(float monto) {
        // Métodos bloque de código definen el comportamiento del objeto
        super.extraerEfectivo(monto);
        if (this.saldo - monto < 0) {
            System.out.println("usted no puede retirar efectivo no dispone de saldo");
            this.saldo -= monto;
        }

    }

    public double getCobrarInteres() {
        double cobrarInteres = saldo * tasaInteres;
        return cobrarInteres;

    }
}