package com.normdevstorm.renting_platform.entity;

import com.normdevstorm.renting_platform.common.enums.AvailabilityStatus;
import com.normdevstorm.renting_platform.common.enums.Category;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "items")
public class Item extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
    @Enumerated(EnumType.STRING)
    private Category category;
    private String name;
    private String description;
    private double price;
    //TODO: discuss with team on the name of this var
    private double latePrice;
    private double depositAmount;
    private double amount;
    private String address;
    private int conditionRating;
    @Enumerated(EnumType.STRING)
    private AvailabilityStatus status = AvailabilityStatus.AVAILABLE;
}
