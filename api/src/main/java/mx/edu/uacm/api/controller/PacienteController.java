package mx.edu.uacm.api.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import mx.edu.uacm.api.paciente.DatosRegistroPaciente;
import mx.edu.uacm.api.paciente.Paciente;
import mx.edu.uacm.api.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    @Transactional
    public void registrar(@RequestBody @Valid DatosRegistroPaciente datos) {
        repository.save(new Paciente(datos));
    }
}

