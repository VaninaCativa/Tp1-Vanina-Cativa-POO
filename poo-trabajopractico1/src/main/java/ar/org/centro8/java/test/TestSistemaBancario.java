package ar.org.centro8.java.test;

import ar.org.centro8.cliente.ClienteEmpresa;
import ar.org.centro8.cliente.ClienteIndividual;
import ar.org.centro8.cuenta.CajaDeAhorro;
import ar.org.centro8.cuenta.Cheque;
import ar.org.centro8.cuenta.CuentaConvertivilidad;
import ar.org.centro8.cuenta.CuentaCorriente;

public class TestSistemaBancario {
public static void main(String[] args) {
    System.out.println("*** Test de Sistema Bancario ***");

    System.out.println("Test cliente individual");
ClienteIndividual clienteIndividual1 =new ClienteIndividual(22, "Tilo", "wolf", "2094494");
// construccion de objeto de la clase ClienteIndividual
System.out.println(clienteIndividual1);

ClienteIndividual clienteIndividual2=new ClienteIndividual(4, "Till", "lidemmann", "21000455");
System.out.println(clienteIndividual2);

System.out.println("*************************");

System.out.println("Test Cliente Empresa");
ClienteEmpresa clienteEmpresa1=new ClienteEmpresa(9, "20040984846", "Rammstein");
//Construccion de objeto de la clase ClienteEmpresa
System.out.println(clienteEmpresa1);
ClienteEmpresa clienteEmpresa2 =new ClienteEmpresa(7, "3704878488", "Pantera");
System.out.println(clienteEmpresa2);

System.out.println("*************************");

System.out.println("Test de Cuentas");

System.out.println("Caja de ahorro");
CajaDeAhorro cajaDeAhorro1=new CajaDeAhorro(8, clienteEmpresa2, 1500, 10, 1500);
//construccion de objeto de la clase caja de ahorro
cajaDeAhorro1.depositarEfectivo(894587);
System.out.println("interes ganados");
System.out.println("Su saldo con los interes ganado es :"+ cajaDeAhorro1.getCobrarInteres());
System.out.println(cajaDeAhorro1.getSaldo());
cajaDeAhorro1.extraerEfectivo(1999);
System.out.println(cajaDeAhorro1.getSaldo());

CajaDeAhorro cajaDeAhorro2=new CajaDeAhorro(5, clienteEmpresa2, 7857, 10, 7858745);
System.out.println(cajaDeAhorro2.getSaldo());
cajaDeAhorro2.depositarEfectivo(8945879);
System.out.println(cajaDeAhorro2.getSaldo());
cajaDeAhorro2.extraerEfectivo(1999);
System.out.println(cajaDeAhorro2.getSaldo());


System.out.println("test cuenta corriente");
CuentaCorriente cuentaCorriente1=new CuentaCorriente(5, clienteEmpresa2, 15000);
System.out.println(cuentaCorriente1);
cuentaCorriente1.depositarEfectivo(894587);
System.out.println(cuentaCorriente1.getSaldo());
cuentaCorriente1.extraerEfectivo(1999);
System.out.println(cuentaCorriente1.getSaldo());
CuentaCorriente cuentaCorriente2= new CuentaCorriente(2, clienteEmpresa2, 15000);
System.out.println(cuentaCorriente2.getSaldo());

Cheque cheque1=new Cheque("Banco Galicia", "2-10-2025", 100000);
System.out.println(cheque1);
Cheque cheque2=new Cheque("Banco Santander", "20-10-25", 150000);
System.out.println(cheque2);

cuentaCorriente1.depositarCheque(2000, 45566369);
System.out.println(cuentaCorriente1.getSaldo());
System.out.println(cuentaCorriente1.getMontoChequeDepositado());

System.out.println("test cuenta convertibilidad");
CuentaConvertivilidad cuentaConvertivilidad1=new CuentaConvertivilidad(7, clienteEmpresa2, 1000000);
cuentaConvertivilidad1.depositarDolar(30000);
System.out.println(cuentaConvertivilidad1.getSaldo());
cuentaConvertivilidad1.extraerDolar(1500);
System.out.println(cuentaConvertivilidad1.getSaldo());
System.out.println(cuentaConvertivilidad1.getConvertirDolarApeso());
System.out.println(cuentaConvertivilidad1.getConvertirPesoadolar());
}

    
}