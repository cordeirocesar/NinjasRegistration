package com.cesarcordeiro.NinjasRegistration.ninjas;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NinjaService {

    private NinjaRepository ninjaRepository;
    private NinjaMapper ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    //Create a new ninja
    public NinjaDTO createNinja(NinjaDTO ninjaDTO) {
        NinjaModel ninja = ninjaMapper.map(ninjaDTO);
        ninja = ninjaRepository.save(ninja);
        return ninjaMapper.map(ninja);

    }

    // List all the ninjas
    public List<NinjaModel> getAllNinjas() {
        return ninjaRepository.findAll();
    }

    //List all the ninjas by ID
    public NinjaModel getAllById(Long id) {
        Optional<NinjaModel> ninjaById = ninjaRepository.findById(id);
        return ninjaById.orElse(null);
    }

    //Update Ninja
    public NinjaModel updateNinjaById(Long id, NinjaModel updatedNinja) {
        if (ninjaRepository.existsById(id)) {
            updatedNinja.setId(id);
            return ninjaRepository.save(updatedNinja);
        }
        return null;
    }

    //Delete Ninja necessary to be VOID method
    public void deleteNinjaById(Long id) {
         ninjaRepository.deleteById(id);
    }


}
