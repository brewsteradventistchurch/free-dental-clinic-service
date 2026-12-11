package com.sda.dentalclinic.configuration.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("clinic_configuration")
public class ClinicConfiguration {

    /**
     * There is currently one clinic configuration document.
     * Using a fixed ID makes this explicit and prevents multiple
     * configuration documents from accidentally being created.
     */
    @Id
    @Builder.Default
    private String id = "clinic";

    @Version
    private Long version;

    @Builder.Default
    private List<ClinicService> services = new ArrayList<>();

    @Builder.Default
    private List<Provider> providers = new ArrayList<>();

    @Builder.Default
    private List<ServiceArea> serviceAreas = new ArrayList<>();

    @Builder.Default
    private List<BookingStatus> bookingStatuses = new ArrayList<>();

    @Builder.Default
    private List<RequestSource> requestSources = new ArrayList<>();

    @Builder.Default
    private List<Language> languages = new ArrayList<>();

    @Builder.Default
    private List<USState> states = new ArrayList<>();

    private USState defaultState;

    @Builder.Default
    private List<FollowUp> communityFollowUps = new ArrayList<>();

    @LastModifiedDate
    private Instant updatedAt;
}