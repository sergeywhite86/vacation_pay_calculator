package ru.sergey_white.vacation_pay_calculator.repository;

import java.time.LocalDate;

public interface HolidaysRepo {
     int countPayDay(LocalDate startHoliday, int countDays);
}
