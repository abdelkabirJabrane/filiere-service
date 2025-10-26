package ma.enset.filiere_service.controller;


import ma.enset.filiere_service.entities.Filiere;
import ma.enset.filiere_service.repository.FiliereRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/filieres")
public class FiliereController {
    private final FiliereRepository repository;

    public FiliereController(FiliereRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Filiere> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Filiere getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    @PostMapping
    public Filiere save(@RequestBody Filiere filiere) {
        return repository.save(filiere);
    }
}

