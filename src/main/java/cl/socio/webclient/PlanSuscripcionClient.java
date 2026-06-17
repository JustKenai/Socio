package cl.socio.webclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class PlanSuscripcionClient {

    private WebClient webClient;

    public PlanSuscripcionClient(@Value("${planSuscripcion-service.url}") String planSuscripcionServidor){
        this.webClient = WebClient.builder().baseUrl(planSuscripcionServidor).build();
    }

    public Map<String, Object> obtenerPlanSuscripcionId(Long id){

        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Plan no encontrado")))
                .bodyToMono(Map.class).block();

    }
}