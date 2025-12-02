package com.planitsquare.holidayservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class NagerPublicHolidayResponse {

    private LocalDate date;
    private String localName;
    private String name;
    private String countryCode;
    private boolean fixed;
    private boolean global;
    private String[] counties;
    private Integer launchYear;
    private String type;
}
