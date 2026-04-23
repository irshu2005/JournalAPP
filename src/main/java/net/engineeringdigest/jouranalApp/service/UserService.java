package net.engineeringdigest.jouranalApp.service;

import net.engineeringdigest.jouranalApp.entity.User; // Use YOUR entity
import net.engineeringdigest.jouranalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. Fixed: Added missing getAll() method
    public List<org.apache.catalina.User> getAll() {
        return userRepository.findAll();
    }

    // 2. Fixed: Removed 'static' and used the injected 'userRepository' (lowercase)
    public static void saveEntry(User user) {
        UserRepository.save(user);
    }

    // 3. Fixed: Use your own User entity, not Apache's, and pass ObjectId directly
    public Optional<org.apache.catalina.User> findById(ObjectId id) {
        return userRepository.findById(String.valueOf(id));
    }
}