package com.sda.dentalclinic.configuration.service;

import com.sda.dentalclinic.configuration.model.*;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ClinicConfigurationService {

    Mono<ClinicConfiguration> getConfiguration();

    Mono<ClinicConfiguration> updateServices(
            List<ClinicService> services);

    Mono<ClinicConfiguration> updateProviders(
            List<Provider> providers);

    Mono<ClinicConfiguration> updateServiceAreas(
            List<ServiceArea> serviceAreas);

    Mono<ClinicConfiguration> updateBookingStatuses(
            List<BookingStatus> bookingStatuses);

    Mono<ClinicConfiguration> updateRequestSources(
            List<RequestSource> requestSources);

    Mono<ClinicConfiguration> updatePreferredLanguages(
            List<Language> preferredLanguages);

    Mono<ClinicConfiguration> updateStates(
            List<USState> states,
            USState defaultState
    );

    Mono<ClinicConfiguration> updateCommunityFollowUps(
            List<FollowUp> communityFollowUps);
}