package com.re.session14_bai3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Product {
    @Id
    private Long id;

    private String name;
    private int stock;

    @Version
    private int version;

}
