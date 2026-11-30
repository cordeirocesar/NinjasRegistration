package com.cesarcordeiro.NinjasRegistration.missions;

import org.springframework.stereotype.Service;

import java.util.List;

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
}
