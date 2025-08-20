package mx.edu.uacm.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Para que Spring reconozca la clase como un Controller, debe anotarse con @Controller o @RestController.
@RestController
//este es el mapeamento que utilizaremos en la URL localhost
@RequestMapping("/hello")
public class HelloController {

    //Dentro de esta clase HelloController estaran los métodos que estarám escuchando un verbo http: get, post, put, delet etc

    //este metodo responde al verbo get efectuado en /hello
    @GetMapping
    public String hello(){
        //dentro del metodo devolvemos un String
        return "Hello Word!!";
    }
}
