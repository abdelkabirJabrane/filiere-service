package ma.enset.filiere_service.controller;

import ma.enset.filiere_service.entities.Filiere;
import ma.enset.filiere_service.repository.FiliereRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/v1/filieres")
public class FiliereController {

    private final FiliereRepository repository;

    public FiliereController(FiliereRepository repository) {
        this.repository = repository;
    }

    // GET accessible aux ROLE_USER et ROLE_ADMIN
    @GetMapping
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<Filiere> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Filiere getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    // POST réservé aux ROLE_ADMIN
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Filiere save(@RequestBody Filiere filiere) {
        return repository.save(filiere);
    }
}
