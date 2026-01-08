package com.middleware.shramik.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User extends BaseEntity{

    private String firstName;
    private String lastName;

    @Column(unique = true,length = 10)
    private String mobileNumber;

    @Column(unique = true,length = 10)
    private String whatsappNumber;

    @Column(unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private Boolean otpVerified=Boolean.FALSE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;

    private Boolean active = Boolean.TRUE;

}
