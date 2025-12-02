package com.planitsquare.holidayservice.controller;
import com.planitsquare.holidayservice.domain.Holiday;
import com.planitsquare.holidayservice.dto.HolidayResponse;
import com.planitsquare.holidayservice.service.HolidayService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController
@RequestMapping("/api/holidays")
@RequiredArgsConstructor
public class HolidayController {
    private final HolidayService holidayService;
    @PostMapping("/load-initial")
    public void loadInitial() {
        holidayService.loadInitialData();
    }
    @PostMapping("/refresh")
    public void refresh(@RequestParam int year,
                        @RequestParam String countryCode) {
        holidayService.upsertYearCountry(year, countryCode);
    }
    @DeleteMapping
    public void delete(@RequestParam int year,
                       @RequestParam String countryCode) {
        holidayService.deleteYearCountry(year, countryCode);
    }
    @GetMapping
    public Page<HolidayResponse> search(@RequestParam int year,
                                        @RequestParam String countryCode,
                                        @RequestParam(required = false) String from,
                                        @RequestParam(required = false) String to,
                                        @RequestParam(required = false) String type,
                                        @RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "20") int size) {

        LocalDate fromDate = from != null ? LocalDate.parse(from) : null;
        LocalDate toDate = to != null ? LocalDate.parse(to) : null;

        Page<Holiday> result = holidayService.search(
                year,
                countryCode,
                fromDate,
                toDate,
                type,
                PageRequest.of(page, size)
        );

        return result.map(HolidayResponse::from);
    }
}