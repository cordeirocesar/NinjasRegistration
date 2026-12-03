package com.cesarcordeiro.NinjasRegistration.ninjas;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NinjaService {

    private final NinjaRepository ninjaRepository;
    private final NinjaMapper ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    // Create a new ninja
    public NinjaDTO createNinja(NinjaDTO ninjaDTO) {
        NinjaModel ninja = ninjaMapper.map(ninjaDTO);
        ninja = ninjaRepository.save(ninja);
        return ninjaMapper.map(ninja);
    }

    // List all the ninjas
    public List<NinjaDTO> getAllNinjas() {
        List<NinjaModel> ninjas = ninjaRepository.findAll();

        return ninjas.stream()
                .map(ninjaMapper::map)
                .collect(Collectors.toList());
    }

    // List a ninja by ID
    public NinjaDTO getAllById(Long id) {
        Optional<NinjaModel> ninjaById = ninjaRepository.findById(id);
        return ninjaById.map(ninjaMapper::map).orElse(null);
    }

    // Update Ninja
    public NinjaDTO updateNinjaById(Long id, NinjaDTO ninjaDTO) {
        Optional<NinjaModel> existingNinja = ninjaRepository.findById(id);

        if (existingNinja.isPresent()) {
            NinjaModel updatedNinja = ninjaMapper.map(ninjaDTO);
            updatedNinja.setId(id);

            NinjaModel ninja = ninjaRepository.save(updatedNinja);
            return ninjaMapper.map(ninja);
        }

        return null;
    }

    // Delete Ninja
    public void deleteNinjaById(Long id) {
        ninjaRepository.deleteById(id);
    }
}




