package com.sda.dentalclinic.configuration.dto;

import com.sda.dentalclinic.configuration.model.*;

import java.time.Instant;
import java.util.List;

public record ClinicConfigurationResponse(
        String id,
        List<ClinicService> services,
        List<Provider> providers,
        List<ServiceArea> serviceAreas,
        List<BookingStatus> bookingStatuses,
        List<RequestSource> requestSources,
        List<Language> preferredLanguages,
        List<USState> states,
        USState defaultState,
        List<FollowUp> communityFollowUps,
        Instant updatedAt
) {

    public static ClinicConfigurationResponse from(
            ClinicConfiguration configuration) {

        return new ClinicConfigurationResponse(
                configuration.getId(),
                configuration.getServices(),
                configuration.getProviders(),
                configuration.getServiceAreas(),
                configuration.getBookingStatuses(),
                configuration.getRequestSources(),
                configuration.getLanguages(),
                configuration.getStates(),
                configuration.getDefaultState(),
                configuration.getCommunityFollowUps(),
                configuration.getUpdatedAt()
        );
    }
}