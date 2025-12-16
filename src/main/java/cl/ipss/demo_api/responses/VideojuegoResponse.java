package cl.ipss.demo_api.responses;

import cl.ipss.demo_api.models.Videojuego;
import lombok.Data;

@Data
public class VideojuegoResponse {
    private int status;
    private String message;
    private Videojuego data;
}
