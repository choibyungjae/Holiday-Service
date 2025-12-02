package com.planitsquare.holidayservice.service;

import com.planitsquare.holidayservice.dto.NagerCountryResponse;
import com.planitsquare.holidayservice.dto.NagerPublicHolidayResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import lombok.extern.slf4j.Slf4j;


import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class NagerDateClient {

    private final WebClient nagerWebClient;

    public List<NagerCountryResponse> getAvailableCountries() {
        return nagerWebClient.get()
                .uri("/AvailableCountries")
                .retrieve()
                .bodyToFlux(NagerCountryResponse.class)
                .collectList()
                .block();
    }

    public List<NagerPublicHolidayResponse> getPublicHolidays(int year, String countryCode) {
        try {
            return nagerWebClient.get()
                    .uri("/PublicHolidays/{year}/{countryCode}", year, countryCode)
                    .retrieve()
                    .bodyToFlux(NagerPublicHolidayResponse.class)
                    .collectList()
                    .block();
        } catch (WebClientResponseException e) {
            log.error("Nager API error. year={}, countryCode={}, status={}",
                    year, countryCode, e.getStatusCode(), e);

            return List.of();
        }
    }
}