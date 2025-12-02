package com.planitsquare.holidayservice.scheduler;

import com.planitsquare.holidayservice.service.HolidayService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class HolidaySyncScheduler {

    private final HolidayService holidayService;

    @Scheduled(cron = "0 0 1 2 1 *", zone = "Asia/Seoul")
    public void syncHolidays() {
        log.info("Running yearly holiday sync...");
        for (int year = 2024; year <= 2025; year++) {
            holidayService.upsertYearCountry(year, "KR");
        }
    }
}