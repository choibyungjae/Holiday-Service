package com.planitsquare.holidayservice.repository;

import com.planitsquare.holidayservice.domain.Holiday;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HolidayRepository extends JpaRepository<Holiday, Long> {

    Page<Holiday> findByYearAndCountryCode(int year, String countryCode, Pageable pageable);

    void deleteByYearAndCountryCode(int year, String countryCode);

    boolean existsByYearAndCountryCode(int year, String countryCode);
}
