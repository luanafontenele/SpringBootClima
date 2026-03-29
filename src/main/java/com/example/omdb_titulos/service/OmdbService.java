package com.example.omdb_titulos.service;

import com.example.omdb_titulos.model.ClimaDados;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OmdbService {

    @Value("${clima.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper ;

    public OmdbService(){
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    public ClimaDados searchForWeather(double latitude, double longitude) {
        String url = apiUrl + "&latitude=" + latitude + "&longitude=" + longitude;
        try {
            String json = restTemplate.getForObject(url, String.class);
            return objectMapper.readValue(json, ClimaDados.class);
        } catch (Exception e) {
            ClimaDados erro = new ClimaDados();
            System.err.println("Error for searching the Api: " + e.getMessage());
            return erro;
        }
    }
}
