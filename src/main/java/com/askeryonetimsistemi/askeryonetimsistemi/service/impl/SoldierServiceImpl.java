package com.askeryonetimsistemi.askeryonetimsistemi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.askeryonetimsistemi.askeryonetimsistemi.dto.SoldierDTO;
import com.askeryonetimsistemi.askeryonetimsistemi.entity.Soldier;
import com.askeryonetimsistemi.askeryonetimsistemi.mapper.SoldierMapper;
import com.askeryonetimsistemi.askeryonetimsistemi.repository.SoldierRepository;
import com.askeryonetimsistemi.askeryonetimsistemi.service.SoldierService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SoldierServiceImpl implements SoldierService {
    private final SoldierRepository soldierRepository;
    private final SoldierMapper soldierMapper;

    @Override
    public SoldierDTO create(SoldierDTO soldierDTO) {
        Soldier soldier = soldierMapper.toEntity(soldierDTO);
        return soldierMapper.toDTO(soldierRepository.save(soldier));
    }

    @Override
    public SoldierDTO update(Long id, SoldierDTO soldierDTO) {
        Soldier soldier = soldierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soldier not found with id: " + id));
        soldier.setName(soldierDTO.getName());
        soldier.setRankName(soldierDTO.getRankName());
        soldier.setUnit(soldierDTO.getUnit());
        return soldierMapper.toDTO(soldierRepository.save(soldier));
    }

    @Override
    public void delete(Long id) {
        soldierRepository.deleteById(id);
    }

    @Override
    public SoldierDTO getById(Long id) {
        return soldierRepository.findById(id)
                .map(soldierMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Soldier not found with id: " + id));
    }

    @Override
    public List<SoldierDTO> getAll() {
        return soldierRepository.findAll().stream()
                .map(soldierMapper::toDTO)
                .toList();
    }
}
