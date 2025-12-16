package cl.ipss.demo_api.responses;

import java.util.List;

import cl.ipss.demo_api.models.Videojuego;
import lombok.Data;

@Data
public class VideojuegosResponse {
    private int status;
    private String message;
    private List<Videojuego> data;
}
