package com.workintech.zoo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Koala {
    private int id;              // 1. parametre
    private String name;         // 2. parametre
    private double sleepHour;    // 3. parametre (Testte 20.0 beklenen)
    private double weight;       // 4. parametre (Testte 15.0 beklenen)
    private String gender;       // 5. parametre
}