package ar.org.centro8.cuenta;

import ar.org.centro8.cliente.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@ToString
public class CuentaCorriente extends Cuenta {private float montoChequeDepositado;
public CuentaCorriente(int numeroCuenta, Cliente clienteAsociado, float saldo) {
        super(numeroCuenta, clienteAsociado, saldo);
        
    }

@Override
public void depositarEfectivo(float monto) { //vuela
    
    super.depositarEfectivo(monto);
}

@Override
public void extraerEfectivo(float monto) { //se convierte en extraerEfectivo

    super.extraerEfectivo(monto);
    float montoAutorizado=30000;
    if (montoAutorizado>monto) {
    System.out.println("es el limite de sobregiro que el banco le permite");
    }
}
public void depositarCheque( float montoCheque,float montoChequeDepositado){
    this.montoChequeDepositado+=montoCheque;
}
    
}
