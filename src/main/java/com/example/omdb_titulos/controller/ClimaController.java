package com.example.omdb_titulos.controller;

import com.example.omdb_titulos.model.ClimaDados;
import com.example.omdb_titulos.service.OmdbService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClimaController {

    private final OmdbService omdbService;

    public ClimaController(OmdbService omdbService) {
        this.omdbService = omdbService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/buscar")
    public String searchForWeather(@RequestParam("latitude") double latitude, @RequestParam("longitude") double longitude, Model model) {
        ClimaDados resultado = omdbService.searchForWeather(latitude, longitude);
        model.addAttribute("weather", resultado);
        return "resultado";
    }
}
