package com.askeryonetimsistemi.askeryonetimsistemi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.askeryonetimsistemi.askeryonetimsistemi.entity.Soldier;

public interface SoldierRepository extends JpaRepository<Soldier, Long> {
    
}
