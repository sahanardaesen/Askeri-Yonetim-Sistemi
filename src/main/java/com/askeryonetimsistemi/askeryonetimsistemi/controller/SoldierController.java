package com.askeryonetimsistemi.askeryonetimsistemi.controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.askeryonetimsistemi.askeryonetimsistemi.dto.SoldierDTO;
import com.askeryonetimsistemi.askeryonetimsistemi.service.SoldierService;

@RestController
@RequestMapping("/api/soldiers")
@RequiredArgsConstructor
public class SoldierController {
    private final SoldierService soldierService;

    @PostMapping
    public ResponseEntity<SoldierDTO> create(@RequestBody SoldierDTO dto){
        SoldierDTO createdSoldier = soldierService.create(dto);
        return ResponseEntity.ok(createdSoldier);
    }

    @GetMapping
    public ResponseEntity<List<SoldierDTO>> getAll(){
        return ResponseEntity.ok(soldierService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoldierDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(soldierService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoldierDTO> update(@PathVariable Long id, @RequestBody SoldierDTO dto){
        SoldierDTO updatedSoldier = soldierService.update(id, dto);
        return ResponseEntity.ok(updatedSoldier);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        soldierService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
