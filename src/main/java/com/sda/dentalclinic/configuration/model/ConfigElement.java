package com.sda.dentalclinic.configuration.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public abstract class ConfigElement {

    private String id;

    private String name;

    private boolean active;

    private int displayOrder;
}