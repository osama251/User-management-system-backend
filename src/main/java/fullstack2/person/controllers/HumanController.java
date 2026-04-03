package fullstack2.person.controllers;

import fullstack2.person.models.Human;
import fullstack2.person.repositories.HumanRepository;
import fullstack2.person.services.HumanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/humans")
@RequiredArgsConstructor
@CrossOrigin(origins = "https://person-frontend.kindbush-2797cb8e.spaincentral.azurecontainerapps.io")
public class HumanController {
    private final HumanService humanService;

    @GetMapping("/findAll")
    public List<Human> findAll() {
        return humanService.findAll();
    }

    @GetMapping("/by-name")
    public ResponseEntity<Human> findByName(@RequestParam String name) {
        Human human = humanService.findByName(name);
        return ResponseEntity.ok(human);
    }

    @PostMapping("/create")
    public ResponseEntity<Human> create(@RequestBody Human human) {
        Human saved = humanService.create(human);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}
