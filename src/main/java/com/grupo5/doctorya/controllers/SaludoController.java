package com.grupo5.doctorya.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/saludo")
public class SaludoController {

    @GetMapping
    public String saludo() {
        return "Hola mundo";
    }
}
