package com.cesarcordeiro.NinjasRegistration.missions;

import org.springframework.stereotype.Service;

@Service
public class MissionsService {

    private MissionsRepository missionsRepository;

    public MissionsService(MissionsRepository missionsRepository) {
        this.missionsRepository = missionsRepository;
    }

    public MissionsModel createMission(MissionsModel missionsModel) {
        return missionsRepository.save(missionsModel);
    }
}
