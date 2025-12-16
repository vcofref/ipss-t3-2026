package cl.ipss.demo_api.services;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.ipss.demo_api.models.Videojuego;
import cl.ipss.demo_api.repositories.VideojuegoRepository;

@Service
public class VideojuegoService {

    @Autowired
    public VideojuegoRepository videojuegoRepository;

    //Crear
    public Videojuego crear(Videojuego videojuego){
        return videojuegoRepository.save(videojuego);
    }

    //Listar
    public List<Videojuego> listarTodos(){
        //return videojuegoRepository.findAll();
        return videojuegoRepository.findByActiveTrue();
    }

    //Buscar
    public Videojuego buscar(String id) {
        return videojuegoRepository.findById(id).orElse(null);
    }

    //Eliminar
    public void eliminar(String id){
        //videojuegoRepository.deleteById(id);
        videojuegoRepository.findById(id).ifPresentOrElse(videojuego -> {
            videojuego.setActive(false); // marcar como inactivo
            videojuego.setDeleted_at(new Date()); // fecha actual
            videojuegoRepository.save(videojuego); // persistir cambios
        }, () -> {
            throw new RuntimeException("Videojuego no encontrado con id: " + id);
        });
    }

}
