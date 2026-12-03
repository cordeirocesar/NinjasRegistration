package com.cesarcordeiro.NinjasRegistration.ninjas;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

    private final NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/helloworld")
    public String helloworld() {
        return "Hello World";
    }

    // Add Ninja (Create)
    @PostMapping("/create")
    public ResponseEntity<String> createNinja(@RequestBody NinjaDTO ninja) {
        NinjaDTO newNinja = ninjaService.createNinja(ninja);
        return ResponseEntity.status(HttpStatus.CREATED).body("Ninja successfully created: " + newNinja.getName());

    }

    // Get All Ninjas (Read)
    @GetMapping("/list")
    public ResponseEntity<List<NinjaDTO>> getAllNinjas() {
        List<NinjaDTO> ninjas = ninjaService.getAllNinjas();
        return ResponseEntity.ok(ninjas);
    }

    // Get Ninja by ID (Read)
    @GetMapping("/list/{id}")
    public ResponseEntity<?> getAllById(@PathVariable Long id) {
        NinjaDTO ninja = ninjaService.getAllById(id);

        if (ninja != null) {
            return ResponseEntity.ok(ninja);
        } else  {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ninja " + id + " not found");
        }
    }

    // Update Ninja Information (Update)
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNinjaById(@PathVariable Long id, @RequestBody NinjaDTO updatedNinja) {
        NinjaDTO ninja = ninjaService.updateNinjaById(id, updatedNinja);
        if(ninja != null) {
            return ResponseEntity.ok(ninja);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ninja " + id + " not found");
        }
    }

    // Delete Ninja (Delete)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteNinjaById(@PathVariable Long id) {

        if (ninjaService.getAllById(id) != null) {
            ninjaService.deleteNinjaById(id);
            return ResponseEntity.ok("Ninja with ID " + id + " deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ninja with ID " + id + " not found");
        }
    }


}
