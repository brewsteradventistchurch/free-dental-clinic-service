package com.sda.dentalclinic.configuration.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class ClinicService extends ConfigElement{

    /**
     * Default appointment duration in minutes.
     * The scheduler may eventually allow an administrator
     * to override this per appointment when appropriate.
     */
    private int defaultDurationMinutes;
}