package com.middleware.shramik.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "locations")
@Data
public class Location extends BaseEntity{

    private String addressLine;
    private String locality;
    private String city;
    private String state;
    private String pinCode;
    private Double latitude;
    private Double longitude;

}
