package com.sda.dentalclinic.configuration.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Provider extends ConfigElement{

    /**
     * Services this provider is qualified/configured to perform.
     */
    @Builder.Default
    private List<String> serviceIds = new ArrayList<>();
}
