package sencillo.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sencillo.demo.model.Saludo;
import sencillo.demo.service.SaludoService;

@RestController
@RequestMapping("/api/saludo")
public class SaludoController {

    private final SaludoService saludoService;

    public SaludoController(SaludoService saludoService) {
        this.saludoService = saludoService;
    }

    @GetMapping
    public Saludo saludo() {
        return saludoService.obtenerSaludo();
    }

}
