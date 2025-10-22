package ar.org.centro8.cuenta;

import ar.org.centro8.cliente.Cliente;
import ar.org.centro8.cliente.ClienteEmpresa;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter

public class CuentaConvertivilidad extends CuentaCorriente {
  private double saldoDolar;
  private double tasaConversion;

  public CuentaConvertivilidad(int numeroCuenta, Cliente clienteAsociado, float saldo) {
    super(numeroCuenta, clienteAsociado, saldo);
    this.saldoDolar = saldoDolar;

  }

  public void setCliente(ClienteEmpresa clienteEmpresa) {
    if (clienteEmpresa instanceof ClienteEmpresa) {
      super.setCliente(clienteEmpresa);
    } else {
      System.out.println("Error, solo los cliente empresa pueden acceder");
    }
  }

  public void depositarDolar(float montoDolar) {
    this.saldoDolar = montoDolar;

  }

  public void extraerDolar(float montoDolar) {
    if (this.saldoDolar - montoDolar < 0) {
      System.out.println("usted no puede retirar dolares  no dispone de saldo");

    } else
      saldoDolar -= montoDolar;
  }

  public double getConvertirPesoadolar() {
    float tasaConversion = 1420;
    
    return saldoDolar= saldo / tasaConversion;
  }

  public double getConvertirDolarApeso( ) {
    float tasaConversion = 1420;
   //metodo que retorna el resultado de la conversion dolar a peso
    return saldo =  saldoDolar * tasaConversion;

  }

}
