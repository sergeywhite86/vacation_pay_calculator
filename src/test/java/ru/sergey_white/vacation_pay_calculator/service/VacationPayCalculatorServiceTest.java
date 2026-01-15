package ru.sergey_white.vacation_pay_calculator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import ru.sergey_white.vacation_pay_calculator.repository.HolidaysRepo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VacationPayCalculatorServiceTest {

    @Mock
    private HolidaysRepo localHolidaysRepo;

    private VacationPayCalculatorService service;

    @BeforeEach
    void setUp() {
        service = new VacationPayCalculatorService(localHolidaysRepo);
        ReflectionTestUtils.setField(service, "avgDaysInMonth", "29.4");
    }

    @Test
    @DisplayName("Базовый расчет отпускных")
    void calculate_BasicCalculation_ShouldReturnCorrectAmount() {
        BigDecimal avgSalary = new BigDecimal("100000");
        int countDays = 14;

        BigDecimal result = service.calculate(avgSalary, countDays);

        BigDecimal expected = new BigDecimal("100000")
                .divide(new BigDecimal("29.4"), 2, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("14"));

        assertEquals(expected, result);
        assertEquals(2, result.scale());
    }

    @Test
    @DisplayName("Расчет с нулевой зарплатой")
    void calculate_WithZeroSalary_ShouldReturnZero() {
        BigDecimal avgSalary = BigDecimal.ZERO;
        int countDays = 14;

        BigDecimal result = service.calculate(avgSalary, countDays);

        assertEquals(BigDecimal.ZERO.setScale(2), result);
    }

    @Test
    @DisplayName("Расчет с нулевым количеством дней")
    void calculate_WithZeroDays_ShouldReturnZero() {
        BigDecimal avgSalary = new BigDecimal("100000");
        int countDays = 0;

        BigDecimal result = service.calculate(avgSalary, countDays);

        assertEquals(BigDecimal.ZERO.setScale(2), result);
    }

    @Test
    @DisplayName("Расчет с большой зарплатой (1 млн)")
    void calculate_WithLargeSalary_ShouldHandleCorrectly() {
        BigDecimal avgSalary = new BigDecimal("1000000");
        int countDays = 30;

        BigDecimal result = service.calculate(avgSalary, countDays);

        BigDecimal expected = new BigDecimal("1000000")
                .divide(new BigDecimal("29.4"), 2, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("30"));

        assertEquals(expected, result);
        assertTrue(result.compareTo(new BigDecimal("1000000")) > 0);
    }

    @Test
    @DisplayName("Расчет с датой начала: без праздников в периоде")
    void calculateWithDateStartHoliday_NoHolidays_ShouldReturnFullAmount() {
        BigDecimal avgSalary = new BigDecimal("100000");
        int countDays = 14;
        LocalDate startDate = LocalDate.of(2026, 6, 1);

        when(localHolidaysRepo.countPayDay(startDate, countDays)).thenReturn(14);

        BigDecimal result = service.calculateWithDateStartHoliday(avgSalary, countDays, startDate);

        BigDecimal expected = service.calculate(avgSalary, 14);
        assertEquals(expected, result);

        verify(localHolidaysRepo, times(1)).countPayDay(startDate, countDays);
    }

    @Test
    @DisplayName("Расчет с датой начала: с праздниками в периоде")
    void calculateWithDateStartHoliday_WithHolidays_ShouldReturnReducedAmount() {
        BigDecimal avgSalary = new BigDecimal("100000");
        int countDays = 14;
        LocalDate startDate = LocalDate.of(2026, 1, 1);

        when(localHolidaysRepo.countPayDay(startDate, countDays)).thenReturn(5);

        BigDecimal result = service.calculateWithDateStartHoliday(avgSalary, countDays, startDate);

        BigDecimal expected = service.calculate(avgSalary, 5);
        assertEquals(expected, result);

        verify(localHolidaysRepo, times(1)).countPayDay(startDate, countDays);
    }

    @Test
    @DisplayName("Расчет с датой начала: все дни праздничные")
    void calculateWithDateStartHoliday_AllHolidays_ShouldReturnZero() {
        BigDecimal avgSalary = new BigDecimal("100000");
        int countDays = 10;
        LocalDate startDate = LocalDate.of(2026, 1, 1);

        when(localHolidaysRepo.countPayDay(startDate, countDays)).thenReturn(0);

        BigDecimal result = service.calculateWithDateStartHoliday(avgSalary, countDays, startDate);

        assertEquals(BigDecimal.ZERO.setScale(2), result);
        verify(localHolidaysRepo, times(1)).countPayDay(startDate, countDays);
    }

}