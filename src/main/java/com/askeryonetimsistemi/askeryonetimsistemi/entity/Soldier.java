package com.askeryonetimsistemi.askeryonetimsistemi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "soldiers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Soldier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name = "rank_name")
    private String rankName;
    private String unit;
}
