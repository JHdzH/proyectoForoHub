package mx.edu.uacm.api.medico;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import mx.edu.uacm.api.direccion.DatosDireccion;

public record DatosRegistroMedico(
        //@NotBlank valida que no sea null o vacio en Strings
        @NotBlank String nombre,
        //@Email valida @ . lo relacionado a un formato de correo
        @NotBlank @Email String email,
        @NotBlank @Pattern(regexp = "\\d{10}") String telefono,
        @NotBlank @Pattern(regexp = "\\d{7,12}") String cedula,
        @NotNull Especialidad especialidad,
        //@Valid avisa a spring que debe validar los atributos de DatosDireccion
        @NotNull @Valid DatosDireccion direccion
) {}
