package ru.sergey_white.vacation_pay_calculator.service;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.sergey_white.vacation_pay_calculator.repository.HolidaysRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;


@Service
@RequiredArgsConstructor
public class VacationPayCalculatorService {

    private final HolidaysRepo localHolidaysRepo;

    @Value("${average-days-in-month}")
    private String avgDaysInMonth;

    public BigDecimal calculate(BigDecimal avgSalary, int countDays) {
        BigDecimal avgDaysInMouth = new BigDecimal(avgDaysInMonth);
        BigDecimal salaryPerDay = avgSalary.divide(avgDaysInMouth, 2, RoundingMode.HALF_UP);
        return salaryPerDay.multiply(BigDecimal.valueOf(countDays));
    }

    public BigDecimal calculateWithDateStartHoliday(BigDecimal avgSalary, int countDays, LocalDate startHoliday) {
        int countPayDays = localHolidaysRepo.countPayDay(startHoliday,countDays);
        return calculate(avgSalary, countPayDays);
    }

}
