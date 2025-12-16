package cl.ipss.demo_api.repositories;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import cl.ipss.demo_api.models.Videojuego;

public interface VideojuegoRepository extends MongoRepository<Videojuego, String>{
    
    List<Videojuego> findByActiveTrue();
}
