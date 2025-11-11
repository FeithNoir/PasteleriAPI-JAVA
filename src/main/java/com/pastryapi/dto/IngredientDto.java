package com.pastryapi.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class IngredientDto {
    private UUID guid;
    private String name;
    private String brand;
    private double price;
    private boolean status;
    private String observations;
}
