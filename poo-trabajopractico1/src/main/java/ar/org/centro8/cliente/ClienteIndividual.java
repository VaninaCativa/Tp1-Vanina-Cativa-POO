package ar.org.centro8.cliente;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//Lombok es una librería de java que reduce  código repetitivo al generar automáticamente.

@Setter
// Setter genera los métodos setter en la clase

@Getter
// Getter genera métodos getter en la clase
@ToString
// ToString genera metodos ToString en la clase

// Class plantilla , molde donde se definen los atributos y métodos que tendran
// los objetos
public class ClienteIndividual extends Cliente {
        private String nombre;
        private String apellido;
        private String dni;

        // Atributos son las variables que indican características.
        public ClienteIndividual(int numeroCliente, String nombre, String apellido, String dni) {
                super(numeroCliente);// constructor de la clase padre
                this.nombre = nombre;
                this.apellido = apellido;
                this.dni = dni;
                // sobrecarga de contructores

                // Atributos son las variables que indican características.
        }
}
