package com.askeryonetimsistemi.askeryonetimsistemi.service;

import java.util.List;

import com.askeryonetimsistemi.askeryonetimsistemi.dto.SoldierDTO;

public interface SoldierService {
    SoldierDTO create(SoldierDTO soldierDTO);
    SoldierDTO update(Long id, SoldierDTO soldierDTO);
    void delete(Long id);
    SoldierDTO getById(Long id);
    List<SoldierDTO> getAll();
}
