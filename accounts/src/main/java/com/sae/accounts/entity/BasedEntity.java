package com.sae.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.annotation.LastModifiedBy;

import java.time.LocalDateTime;


@MappedSuperclass
@Getter @Setter @ToString
public class BasedEntity {
    @Column(updatable = false)
    private LocalDateTime created_at;

    @Column(updatable = false)
    private String created_by;

    @LastModifiedBy
    @Column(insertable = false)
    private LocalDateTime updated_at;

    @LastModifiedBy
    @Column(insertable = false)
    private LocalDateTime updated_by;

}
