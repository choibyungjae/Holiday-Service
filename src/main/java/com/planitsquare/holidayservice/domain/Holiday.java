package com.planitsquare.holidayservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "holiday",
        indexes = {
                @Index(
                        name = "idx_holiday_country_year",
                        columnList = "country_code, holiday_year"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Holiday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String countryCode;

    @Column(name = "holiday_year")
    private Integer year;

    private LocalDate date;

    private String localName;

    private String name;

    private String type;

    private Boolean global;

    private String region;
}
