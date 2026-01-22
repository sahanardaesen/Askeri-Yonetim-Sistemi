package com.askeryonetimsistemi.askeryonetimsistemi.mapper;

import com.askeryonetimsistemi.askeryonetimsistemi.dto.SoldierDTO;
import com.askeryonetimsistemi.askeryonetimsistemi.entity.Soldier;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SoldierMapper {
    SoldierDTO toDTO(Soldier soldier);
    Soldier toEntity(SoldierDTO soldierDTO);
}
