package org.example.service;

import org.example.model.LosJojos;
import org.example.model.Saga;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String POSTGRES_BASE_URL = "http://localhost:8081/postgres/sagas";
    private static final String MONGONATOR_BASE_URL = "http://localhost:8080/mongonator";


    public List<Saga> buscarSagas() {
        try {
            String url = POSTGRES_BASE_URL;
            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public boolean borrarSaga(Long id) {
        try {
            String url = POSTGRES_BASE_URL + "/" + id;
            ResponseEntity<Void> response = restTemplate.exchange(
                    url, HttpMethod.DELETE, null, Void.class
            );
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return false;
        }
    }

    public Saga crearSaga(Saga saga) {
        try {
            String url = POSTGRES_BASE_URL;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Saga> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro xenerico: " + e.getMessage());
            return null;
        }
    }

    public Saga SagaPorID(Long id) {
        try {
            String url = POSTGRES_BASE_URL + "/" + id;
            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return null;
        }
    }

    public Saga SagaPorTitulo(String titulo) {
        try {
            String url = POSTGRES_BASE_URL + "/titulo/" + titulo;
            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            List<Saga> s = response.getBody();
            return (s != null && !s.isEmpty()) ? s.get(0) : null;
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return null;
        }
    }

    public Saga guardarSagaEnMongo(Saga saga) {
        try {
            String url = MONGONATOR_BASE_URL + "/sagas";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Saga> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro guardando en Mongo: " + e.getMessage());
            return null;
        }
    }

    public List<Saga> guardarSagasEnMongo(List<Saga> sagas) {
        try {
            String url = MONGONATOR_BASE_URL + "/sagas/all";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<List<Saga>> request = new HttpEntity<>(sagas, headers);

            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.POST, request,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro guardando sagas en Mongo: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public LosJojos guardarLosJojosEnMongo(LosJojos losJojos) {
        try {
            String url = MONGONATOR_BASE_URL + "/losjojos";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<LosJojos> request = new HttpEntity<>(losJojos, headers);

            ResponseEntity<LosJojos> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, LosJojos.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro guardando LosJojos: " + e.getMessage());
            return null;
        }
    }

    public void exportarJsonMongo() {
        try {
            String url = MONGONATOR_BASE_URL + "/exportar";
            restTemplate.getForObject(url, String.class);
            System.out.println("Exportación JSON solicitada");
        } catch (HttpClientErrorException e) {
            System.out.println("Erro exportando JSON: " + e.getMessage());
        }
    }

    public void borrarTodoMongo() {
        try {
            String url = MONGONATOR_BASE_URL + "/sagas";
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            System.out.println("Datos borrados de Mongo");
        } catch (HttpClientErrorException e) {
            System.out.println("Erro borrando datos de Mongo: " + e.getMessage());
        }
    }
}