package com.sae.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;


@MappedSuperclass
@Getter @Setter @ToString
public class BasedEntity {
    @Column(updatable = false)
    private LocalDateTime created_at;

    @Column(insertable = false)
    private LocalDateTime created_by;

    @Column(insertable = false)
    private LocalDateTime updated_at;

    @Column(insertable = false)
    private LocalDateTime updated_by;
}
