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

    // GET: Retrieves a mission by ID
    @GetMapping("/{id}")
    public MissionsModel getMissionById(@PathVariable Long id) {
        return missionsService.getMissionById(id);
    }

    // POST: Creates a new mission
    @PostMapping("/create")
    public MissionsModel createMission(@RequestBody MissionsModel missionsModel) {
        return missionsService.createMission(missionsModel);
    }

    // PUT: Updates an existing mission
    @PutMapping("/update/{id}")
    public MissionsModel updateMission(
            @PathVariable Long id,
            @RequestBody MissionsModel updatedMission) {
        return missionsService.updateMissionById(id, updatedMission);
    }

    // DELETE: Deletes an existing mission
    @DeleteMapping("/delete/{id}")
    public void deleteMission(@PathVariable Long id) {
        missionsService.deleteMissionById(id);
    }
}
