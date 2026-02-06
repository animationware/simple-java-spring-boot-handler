package com.mro.labprobes.controller; // Main controller package location
import com.mro.labprobes.entity.User; //We need to use the user entity to work.
import com.mro.labprobes.repository.UserRepository; //UserRepository is the interface created to define what is needed to do.
import org.springframework.http.HttpStatus; // It contains all codes HTTP responses and transform it into understandable data responses 
import org.springframework.web.bind.annotation.*; //It imports all the annotations needed for REST APIs
import java.util.List;
import org.springframework.web.server.ResponseStatusException;

@RestController // It specifies that this class is the REST Controller 
@RequestMapping("/api/handler") // Base route for all endpoints in this controller
public class UserController {

    private final UserRepository repo; 
    // Declares the dependency on UserRepository.
    // "final" ensures the reference cannot be changed after construction.
    // Spring injects the repository using Dependency Injection.

    public UserController(UserRepository repo) { // The Dependency Injection is initialized automatically when class y loaded.
        // Constructor-based dependency injection.
        // Spring Boot automatically provides an implementation of UserRepository
        // and passes it here when creating the controller bean.
        this.repo = repo;
    }

    // ================================
    // INSERT
    // ================================
    // This section handles creation of new users in the database.

    @PostMapping("/users")
    // Maps HTTP POST requests to "/api/handler/users".
    // POST is the correct HTTP verb for creating new resources.

    @ResponseStatus(HttpStatus.CREATED)
    // Forces the HTTP response status to be 201 (Created).
    // This is a REST best practice when a resource is successfully created.

    public User create(@RequestBody User user) { // @RequestBody The body request HTTP should to transform into Java Object using Jackson.
        // @RequestBody tells Spring to:
        // 1. Read the incoming JSON request body
        // 2. Convert it into a User object using Jackson
        // 3. Validate the structure before calling this method

        // repo.save(user):
        // - If user.id == null → Hibernate performs an INSERT
        // - The entity is persisted into PostgreSQL
        // - The generated ID is automatically populated
        // - The managed entity is returned

        return repo.save(user);
        // The returned User object is serialized back to JSON
        // and sent in the HTTP response body.
    }
    
    @GetMapping("/users")
    public List<User> findAll() {
        return repo.findAll();
    }

    @GetMapping("/users/{id}")
    public User findById(@PathVariable Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found"
            ));
    }

    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 → borrado correcto, sin body
    public void delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {  // verifica si existe
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        repo.deleteById(id);  // borra el usuario
    }
  
}
