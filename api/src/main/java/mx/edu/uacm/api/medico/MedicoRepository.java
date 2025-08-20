package mx.edu.uacm.api.medico;

import org.springframework.data.jpa.repository.JpaRepository;

//Extiende a JpaRepository para indicarle a JPA cual es el tipo de dato
// que se guardaría en BD y el también el tipo de dato del Id
//Con solo esta linea de código ya tenemos construido un CRUD
// completo para médicos
public interface MedicoRepository extends JpaRepository<Medico, Long> {
}
