package mx.edu.uacm.api.controller;

import jakarta.validation.Valid;
import mx.edu.uacm.api.medico.DatosRegistroMedico;
import mx.edu.uacm.api.medico.Medico;
import mx.edu.uacm.api.medico.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    //recordemos que MedicoRepository es solo una interfaz
    //agregemos la anotación para spring pueda crear una instancia
    //de un objeto que hererde de esa interfaz
    @Autowired
    private MedicoRepository repository;

    //esta anotacion permite modificar datos en la BD
    // abrir y cerrar las transacciones hacia y desde la BD automaticamente
    @Transactional
    @PostMapping
    //@Valid le pide a sping que mire las validaciones de los campos de DatosRegistroMedico
    public void registrar(@RequestBody @Valid DatosRegistroMedico datos){
        //System.out.println("datos recibidos: " +datos);
        //la conversion de DatosRegistroMedico la hace el constructor
        //de Medico(DatosRegistroMedico datos)
        repository.save(new Medico(datos));
    }
}
