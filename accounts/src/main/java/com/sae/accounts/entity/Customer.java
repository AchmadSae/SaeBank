package com.sae.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter @Setter @ToString
public class Customer extends BasedEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customer_id;

    private String name;

    private String email;

    @Column(name = "mobile_number")
    private String mobileNumber;
}
