package cl.ipss.demo_api.repositories;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import cl.ipss.demo_api.models.User;

public interface UserRepository extends MongoRepository<User, String>{
    Optional<User> findByUsername(String username);

}
