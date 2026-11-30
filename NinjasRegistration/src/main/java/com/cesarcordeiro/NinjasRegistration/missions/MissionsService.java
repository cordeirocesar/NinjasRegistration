package com.cesarcordeiro.NinjasRegistration.missions;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MissionsService {

    private MissionsRepository missionsRepository;

    public MissionsService(MissionsRepository missionsRepository) {
        this.missionsRepository = missionsRepository;
    }

    public MissionsModel createMission(MissionsModel missionsModel) {
        return missionsRepository.save(missionsModel);
    }

    // List all missions
    public List<MissionsModel> getAllMissions() {
        return missionsRepository.findAll();
    }

    // Get mission by ID
    public MissionsModel getMissionById(Long id) {
        Optional<MissionsModel> missionById =
                missionsRepository.findById(id);

        return missionById.orElse(null);
    }

    // Update mission
    public MissionsModel updateMissionById(Long id, MissionsModel updatedMission) {
        if (missionsRepository.existsById(id)) {
            updatedMission.setId(id);
            return missionsRepository.save(updatedMission);
        }
        return null;
    }

    // Delete mission
    public void deleteMissionById(Long id) {
        missionsRepository.deleteById(id);
    }

}
