package ar.org.centro8.cliente;




import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class ClienteEmpresa extends Cliente {
    private String nombreFantasia;
    private String cuit;
 
   
    public ClienteEmpresa(int numeroCliente, String cuit, String nombreFantasia) {
        super(numeroCliente);// constructor de la clase padre
        this.nombreFantasia = nombreFantasia;
        this.cuit = cuit;

        if (cuit.equals("%%%%%%%%%%%%")) {
            System.out.println("usted puede acceder a cuenta empresa");
        }else {
            System.out.println("usted no puede accceder a la cuenta empresa");
          }  
    }
    
 

}