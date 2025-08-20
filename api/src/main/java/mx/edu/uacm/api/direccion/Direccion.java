package mx.edu.uacm.api.direccion;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

//genera en forma automatica los getter en tiempo de compilación
@Getter
//crea un constructor sin argumentos
@NoArgsConstructor
//genera un constructor con todos los atributos de una dirección
@AllArgsConstructor
@Embeddable
public class Direccion {
    //Esta sera una entidad JPA

    private String calle;
    private String numero;
    private String colonia;
    private String alcaldia;
    private String codigo_postal;
    private String estado;

    public Direccion(DatosDireccion datosDireccion){
        this.calle = datosDireccion.calle();
        this.numero = datosDireccion.numero();
        this.colonia = datosDireccion.colonia();
        this.alcaldia = datosDireccion.alcaldia();
        this.codigo_postal = datosDireccion.codigo_postal();
        this.estado = datosDireccion.estado();
    }
}
