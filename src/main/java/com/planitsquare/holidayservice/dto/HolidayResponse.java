package com.planitsquare.holidayservice.dto;

import com.planitsquare.holidayservice.domain.Holiday;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class HolidayResponse {

    private String countryCode;
    private Integer year;
    private LocalDate date;
    private String localName;
    private String name;
    private String type;

    public static HolidayResponse from(Holiday entity) {
        return HolidayResponse.builder()
                .countryCode(entity.getCountryCode())
                .year(entity.getYear())
                .date(entity.getDate())
                .localName(entity.getLocalName())
                .name(entity.getName())
                .type(entity.getType())
                .build();
    }
}