package ar.org.centro8.cuenta;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
/*
 * Getter  y Setter métods que permiten modificar atributos privados de una clase
 * controlada,promueve el principio de ocultamiento Actua como una interfaz para
 * leer y modificar atributos , sin exponerlos
 */
@ToString
/*
 * genera la sobreescritur del metodo toString()
 */

public class Cheque {
    private String bancoEmisor;
    private String fechaPago;
    private float montoCheque;

    public Cheque(String bancoEmisor, String fechaPago, float montoCheque) {
        this.bancoEmisor = bancoEmisor;
        this.fechaPago = fechaPago;
        this.montoCheque = montoCheque;
    }

}
