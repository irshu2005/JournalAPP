package net.engineeringdigest.jouranalApp.repository;

import net.engineeringdigest.jouranalApp.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<org.apache.catalina.User, String>{
    static void save(User user) {
    }
}
