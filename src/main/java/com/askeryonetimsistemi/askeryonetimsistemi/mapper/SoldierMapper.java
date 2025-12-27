package com.askeryonetimsistemi.askeryonetimsistemi.mapper;

import com.askeryonetimsistemi.askeryonetimsistemi.dto.SoldierDTO;
import com.askeryonetimsistemi.askeryonetimsistemi.entity.Soldier;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SoldierMapper {
    SoldierMapper INSTANCE = Mappers.getMapper(SoldierMapper.class);

    SoldierDTO toDTO(Soldier soldier);
    Soldier toEntity(SoldierDTO soldierDTO);
}
