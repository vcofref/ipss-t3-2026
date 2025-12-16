package cl.ipss.demo_api.controllers;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.ipss.demo_api.models.Videojuego;
import cl.ipss.demo_api.responses.VideojuegoResponse;
import cl.ipss.demo_api.responses.VideojuegosResponse;
import cl.ipss.demo_api.services.VideojuegoService;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api")
@Tag(name="Video Juegos", description = "Crud de video juegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    @PostMapping(value="crear", produces = "application/json")
    public ResponseEntity<Object> creareVideojuego(@RequestBody Videojuego videojuego){

        if(videojuego.getTitle().equals("")){
            throw new RuntimeException("El titulo es requerido");
        }

        videojuego.setActive(true);
        videojuego.setCreated_at(new Date());

        videojuegoService.crear(videojuego);

        VideojuegoResponse videojuegoResponse = new VideojuegoResponse();
        videojuegoResponse.setStatus(200);
        videojuegoResponse.setMessage("Video Juego agregado correctamente");
        videojuegoResponse.setData(videojuego);

        return ResponseEntity.ok()
        .body(videojuegoResponse);

    }

    @GetMapping(value="listar", produces = "application/json")
    public ResponseEntity<Object> getVideoJuegos(){

        VideojuegosResponse videojuegosResponse = new VideojuegosResponse();
        videojuegosResponse.setStatus(200);
        videojuegosResponse.setMessage("Video Juego agregado correctamente");
        videojuegosResponse.setData(videojuegoService.listarTodos());

        return ResponseEntity.ok()
        .body(videojuegosResponse);
    }

    //Actualizar
    @PutMapping(value="actualizar/{id}", produces = "application/json")
    public ResponseEntity<Object> updateVideoJuego(@PathVariable String id, @RequestBody Videojuego videojuegoRequest){

        Videojuego videojuego = new Videojuego();
        videojuego = videojuegoService.buscar(id);

        //enviar mensaje de error
        if(videojuego == null || !videojuego.isActive()){
            VideojuegoResponse response = new VideojuegoResponse();
            response.setStatus(400);
            response.setMessage("El videoJuego No existe");
            return ResponseEntity.badRequest().body(response);
        }
        
        videojuego.setTitle(videojuegoRequest.getTitle());
        videojuego.setFabricante(videojuegoRequest.getFabricante());
        videojuego.setUpdated_at(new Date());
        videojuegoService.crear(videojuego);

        VideojuegoResponse videojuegoResponse = new VideojuegoResponse();
        videojuegoResponse.setStatus(200);
        videojuegoResponse.setMessage("Video Juego actualizado correctamente");
        videojuegoResponse.setData(videojuego);

        return ResponseEntity.ok().body(videojuegoResponse);
    }


    //Eliminar - Lógico     
    @DeleteMapping(value="eliminar/{id}", produces = "application/json")
    public ResponseEntity<Object> deleteVideoJuego(@PathVariable String id){
        VideojuegoResponse videojuegoResponse = new VideojuegoResponse();
        videojuegoResponse.setStatus(202);
        videojuegoResponse.setMessage("Video Juego eliminado correctamente");

        videojuegoService.eliminar(id);

        return ResponseEntity.accepted()
        .body(videojuegoResponse);
    }
    
}
