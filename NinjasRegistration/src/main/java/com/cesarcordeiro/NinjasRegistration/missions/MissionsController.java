package com.cesarcordeiro.NinjasRegistration.missions;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/missions")
public class MissionsController {

    private MissionsService missionsService;


    public MissionsController(MissionsService missionsService) {
        this.missionsService = missionsService;
    }

    // GET: Retrieves data (list or search missions)
    @GetMapping("/list")
    public List<MissionsModel> listMissions() {
        return missionsService.getAllMissions();
    }

    // POST: Creates a new mission
    @PostMapping("/create")
    public String createMission() {
        return "Mission created successfully!";
    }

    // PUT: Updates an existing mission
    @PutMapping("/update")
    public String updateMission() {
        return "Mission updated successfully!";
    }

    // DELETE: Deletes an existing mission
    @DeleteMapping("/delete")
    public String deleteMission() {
        return "Mission deleted successfully!";
    }
}
