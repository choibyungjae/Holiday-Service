package com.planitsquare.holidayservice.service;

import com.planitsquare.holidayservice.domain.Holiday;
import com.planitsquare.holidayservice.dto.NagerPublicHolidayResponse;
import com.planitsquare.holidayservice.repository.HolidayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HolidayService {

    private final HolidayRepository holidayRepository;
    private final NagerDateClient nagerDateClient;

    @Transactional
    public void loadInitialData() {
        var countries = nagerDateClient.getAvailableCountries();
        for (int year = 2020; year <= 2025; year++) {
            for (var country : countries) {
                upsertYearCountry(year, country.getCountryCode());
            }
        }
    }

    @Transactional
    public void upsertYearCountry(int year, String countryCode) {
        holidayRepository.deleteByYearAndCountryCode(year, countryCode);

        List<NagerPublicHolidayResponse> external = nagerDateClient.getPublicHolidays(year, countryCode);

        List<Holiday> entities = external.stream()
                .map(res -> Holiday.builder()
                        .countryCode(res.getCountryCode())
                        .year(year)
                        .date(res.getDate())
                        .localName(res.getLocalName())
                        .name(res.getName())
                        .type(res.getType())
                        .global(res.isGlobal())
                        .build())
                .toList();

        holidayRepository.saveAll(entities);
    }

    @Transactional
    public void deleteYearCountry(int year, String countryCode) {
        holidayRepository.deleteByYearAndCountryCode(year, countryCode);
    }

    @Transactional(readOnly = true)
    public Page<Holiday> search(Integer year,
                                String countryCode,
                                LocalDate from,
                                LocalDate to,
                                String type,
                                Pageable pageable) {

        Page<Holiday> base = holidayRepository.findByYearAndCountryCode(year, countryCode, pageable);

        List<Holiday> filtered = base.getContent().stream()
                .filter(h -> from == null || !h.getDate().isBefore(from))
                .filter(h -> to == null || !h.getDate().isAfter(to))
                .filter(h -> type == null || type.equalsIgnoreCase(h.getType()))
                .toList();

        return new PageImpl<>(filtered, pageable, filtered.size());

    }
}
