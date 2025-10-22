package ar.org.centro8.cliente;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
@Setter

/*
 * una clase abstracta no se puede crear objetos, este tipo de clase
 * sirve como molde o plantillas para otra
 */
public abstract class Cliente {

    private int numeroCliente;
    {   /*Private nivel de acceso restringido, solo accesible a través de la clase que
         la esta definiendo.
        Utilizada para declarar miembros que solo deben ser utilizados por la misma
        clase
        */ 

        this.numeroCliente = numeroCliente;
    }

}
