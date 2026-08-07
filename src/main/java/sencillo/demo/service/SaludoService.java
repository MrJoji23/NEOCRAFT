package sencillo.demo.service;

import org.springframework.stereotype.Service;

import sencillo.demo.model.Saludo;

@Service
public class SaludoService {

    public Saludo obtenerSaludo() {
        return new Saludo("Hola, este es un JSON de ejemplo",
                "YIAM P");
    }

}
