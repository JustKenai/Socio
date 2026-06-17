package cl.socio.webclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class NotificacionClient {

    private final WebClient webClient;

    public NotificacionClient(@Value("${notificacion-service.url}") String notificacionServidor){
        this.webClient = WebClient.builder().baseUrl(notificacionServidor).build();
    }

    public Map<String, Object> obtenerNotificaiconId(Long id){

        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Notificacion no encontrada")))
                .bodyToMono(Map.class).block();

    }
}