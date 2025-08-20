package mx.edu.uacm.api.medico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.edu.uacm.api.direccion.Direccion;

@Table(name = "medicos")
@Entity(name = "medico")
//genera en forma automatica los getter en tiempo de compilación
@Getter
//crea un constructor sin argumentos
@NoArgsConstructor
//genera un constructor con todos los atributos de un medico
@AllArgsConstructor
//para que el sistema identifique si dos objetos son iguales si su id es igual
@EqualsAndHashCode(of = "id")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String cedula;
    private String telefono;

    @Enumerated(EnumType.STRING)
    private Especialidad especialidad;

    //Direccion no sera una tabla
    //Con esta anotación le indicamos a spring JPA
    //que los datos de Direccion los juntamos en la tabla medico
    @Embedded
    private Direccion direccion;

    public Medico(DatosRegistroMedico datos) {
        this.id = null;
        this.nombre = datos.nombre();
        this.email = datos.email();
        this.telefono = datos.telefono();
        this.cedula = datos.cedula();
        this.especialidad = datos.especialidad();
        this.direccion = new Direccion(datos.direccion());
    }
}
