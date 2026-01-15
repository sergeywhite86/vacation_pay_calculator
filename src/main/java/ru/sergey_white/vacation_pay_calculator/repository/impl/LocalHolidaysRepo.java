package ru.sergey_white.vacation_pay_calculator.repository.impl;


import org.springframework.stereotype.Repository;
import ru.sergey_white.vacation_pay_calculator.repository.HolidaysRepo;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Данный репозиторий хранит только выходные дни 2026 года
 */
@Repository
public class LocalHolidaysRepo implements HolidaysRepo {

    private final Set<LocalDate> holidays;

    public int countPayDay(LocalDate date, int countDays) {
        int countPayDay = 0;
        for (int i = 0; i < countDays; i++) {
            if (!holidays.contains(date)) {
                countPayDay++;
            }
            date = date.plusDays(1);
        }
        return countPayDay;
    }

    public LocalHolidaysRepo() {

        holidays = new HashSet<>();

        // Январь 2026 - 16 выходных дней
        // 1-8 января - новогодние каникулы (9 дней)
        holidays.add(LocalDate.of(2026, 1, 1));
        holidays.add(LocalDate.of(2026, 1, 2));
        holidays.add(LocalDate.of(2026, 1, 3));
        holidays.add(LocalDate.of(2026, 1, 4));
        holidays.add(LocalDate.of(2026, 1, 5));
        holidays.add(LocalDate.of(2026, 1, 6));
        holidays.add(LocalDate.of(2026, 1, 7));
        holidays.add(LocalDate.of(2026, 1, 8));
        holidays.add(LocalDate.of(2026, 1, 9));
        // Обычные выходные
        holidays.add(LocalDate.of(2026, 1, 10)); // Сб
        holidays.add(LocalDate.of(2026, 1, 11)); // Вс
        holidays.add(LocalDate.of(2026, 1, 17)); // Сб
        holidays.add(LocalDate.of(2026, 1, 18)); // Вс
        holidays.add(LocalDate.of(2026, 1, 24)); // Сб
        holidays.add(LocalDate.of(2026, 1, 25)); // Вс
        holidays.add(LocalDate.of(2026, 1, 31)); // Сб

        // Февраль 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 2, 1));  // Вс
        holidays.add(LocalDate.of(2026, 2, 7));  // Сб
        holidays.add(LocalDate.of(2026, 2, 8));  // Вс
        holidays.add(LocalDate.of(2026, 2, 14)); // Сб
        holidays.add(LocalDate.of(2026, 2, 15)); // Вс
        // 21-23 февраля - праздники (3 дня)
        holidays.add(LocalDate.of(2026, 2, 21)); // Сб (нерабочая)
        holidays.add(LocalDate.of(2026, 2, 22)); // Вс
        holidays.add(LocalDate.of(2026, 2, 23)); // Пн (День защитника Отечества)
        holidays.add(LocalDate.of(2026, 2, 28)); // Сб

        // Март 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 3, 1));  // Вс
        // 7-9 марта - праздники (3 дня)
        holidays.add(LocalDate.of(2026, 3, 7));  // Сб
        holidays.add(LocalDate.of(2026, 3, 8));  // Вс (8 Марта)
        holidays.add(LocalDate.of(2026, 3, 9));  // Пн (перенос)
        holidays.add(LocalDate.of(2026, 3, 14)); // Сб
        holidays.add(LocalDate.of(2026, 3, 15)); // Вс
        holidays.add(LocalDate.of(2026, 3, 21)); // Сб
        holidays.add(LocalDate.of(2026, 3, 22)); // Вс
        holidays.add(LocalDate.of(2026, 3, 28)); // Сб
        holidays.add(LocalDate.of(2026, 3, 29)); // Вс

        // Апрель 2026 - 8 выходных дней
        holidays.add(LocalDate.of(2026, 4, 4));  // Сб
        holidays.add(LocalDate.of(2026, 4, 5));  // Вс
        holidays.add(LocalDate.of(2026, 4, 11)); // Сб
        holidays.add(LocalDate.of(2026, 4, 12)); // Вс
        holidays.add(LocalDate.of(2026, 4, 18)); // Сб
        holidays.add(LocalDate.of(2026, 4, 19)); // Вс
        holidays.add(LocalDate.of(2026, 4, 25)); // Сб
        holidays.add(LocalDate.of(2026, 4, 26)); // Вс

        // Май 2026 - 14 выходных дней
        // 1-4 мая - праздники (4 дня)
        holidays.add(LocalDate.of(2026, 5, 1));  // Пт (Праздник Весны и Труда)
        holidays.add(LocalDate.of(2026, 5, 2));  // Сб (нерабочая)
        holidays.add(LocalDate.of(2026, 5, 3));  // Вс
        holidays.add(LocalDate.of(2026, 5, 4));  // Пн (перенос)
        // 9-11 мая - праздники (3 дня)
        holidays.add(LocalDate.of(2026, 5, 9));  // Сб (День Победы)
        holidays.add(LocalDate.of(2026, 5, 10)); // Вс
        holidays.add(LocalDate.of(2026, 5, 11)); // Пн (перенос)
        holidays.add(LocalDate.of(2026, 5, 16)); // Сб
        holidays.add(LocalDate.of(2026, 5, 17)); // Вс
        holidays.add(LocalDate.of(2026, 5, 23)); // Сб
        holidays.add(LocalDate.of(2026, 5, 24)); // Вс
        holidays.add(LocalDate.of(2026, 5, 30)); // Сб
        holidays.add(LocalDate.of(2026, 5, 31)); // Вс

        // Июнь 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 6, 6));  // Сб
        holidays.add(LocalDate.of(2026, 6, 7));  // Вс
        // 12-14 июня - праздники (3 дня)
        holidays.add(LocalDate.of(2026, 6, 12)); // Пт (День России)
        holidays.add(LocalDate.of(2026, 6, 13)); // Сб
        holidays.add(LocalDate.of(2026, 6, 14)); // Вс
        holidays.add(LocalDate.of(2026, 6, 20)); // Сб
        holidays.add(LocalDate.of(2026, 6, 21)); // Вс
        holidays.add(LocalDate.of(2026, 6, 27)); // Сб
        holidays.add(LocalDate.of(2026, 6, 28)); // Вс

        // Июль 2026 - 8 выходных дней
        holidays.add(LocalDate.of(2026, 7, 4));  // Сб
        holidays.add(LocalDate.of(2026, 7, 5));  // Вс
        holidays.add(LocalDate.of(2026, 7, 11)); // Сб
        holidays.add(LocalDate.of(2026, 7, 12)); // Вс
        holidays.add(LocalDate.of(2026, 7, 18)); // Сб
        holidays.add(LocalDate.of(2026, 7, 19)); // Вс
        holidays.add(LocalDate.of(2026, 7, 25)); // Сб
        holidays.add(LocalDate.of(2026, 7, 26)); // Вс

        // Август 2026 - 10 выходных дней
        holidays.add(LocalDate.of(2026, 8, 1));  // Сб
        holidays.add(LocalDate.of(2026, 8, 2));  // Вс
        holidays.add(LocalDate.of(2026, 8, 8));  // Сб
        holidays.add(LocalDate.of(2026, 8, 9));  // Вс
        holidays.add(LocalDate.of(2026, 8, 15)); // Сб
        holidays.add(LocalDate.of(2026, 8, 16)); // Вс
        holidays.add(LocalDate.of(2026, 8, 22)); // Сб
        holidays.add(LocalDate.of(2026, 8, 23)); // Вс
        holidays.add(LocalDate.of(2026, 8, 29)); // Сб
        holidays.add(LocalDate.of(2026, 8, 30)); // Вс

        // Сентябрь 2026 - 8 выходных дней
        holidays.add(LocalDate.of(2026, 9, 5));  // Сб
        holidays.add(LocalDate.of(2026, 9, 6));  // Вс
        holidays.add(LocalDate.of(2026, 9, 12)); // Сб
        holidays.add(LocalDate.of(2026, 9, 13)); // Вс
        holidays.add(LocalDate.of(2026, 9, 19)); // Сб
        holidays.add(LocalDate.of(2026, 9, 20)); // Вс
        holidays.add(LocalDate.of(2026, 9, 26)); // Сб
        holidays.add(LocalDate.of(2026, 9, 27)); // Вс

        // Октябрь 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 10, 3));  // Сб
        holidays.add(LocalDate.of(2026, 10, 4));  // Вс
        holidays.add(LocalDate.of(2026, 10, 10)); // Сб
        holidays.add(LocalDate.of(2026, 10, 11)); // Вс
        holidays.add(LocalDate.of(2026, 10, 17)); // Сб
        holidays.add(LocalDate.of(2026, 10, 18)); // Вс
        holidays.add(LocalDate.of(2026, 10, 24)); // Сб
        holidays.add(LocalDate.of(2026, 10, 25)); // Вс
        holidays.add(LocalDate.of(2026, 10, 31)); // Сб

        // Ноябрь 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 11, 1));  // Вс
        // 4-5 ноября - праздники (2 дня)
        holidays.add(LocalDate.of(2026, 11, 4));  // Ср (День народного единства)
        holidays.add(LocalDate.of(2026, 11, 5));  // Чт (перенос)
        holidays.add(LocalDate.of(2026, 11, 7));  // Сб
        holidays.add(LocalDate.of(2026, 11, 8));  // Вс
        holidays.add(LocalDate.of(2026, 11, 14)); // Сб
        holidays.add(LocalDate.of(2026, 11, 15)); // Вс
        holidays.add(LocalDate.of(2026, 11, 21)); // Сб
        holidays.add(LocalDate.of(2026, 11, 22)); // Вс
        holidays.add(LocalDate.of(2026, 11, 28)); // Сб
        holidays.add(LocalDate.of(2026, 11, 29)); // Вс

        // Декабрь 2026 - 9 выходных дней
        holidays.add(LocalDate.of(2026, 12, 5));  // Сб
        holidays.add(LocalDate.of(2026, 12, 6));  // Вс
        holidays.add(LocalDate.of(2026, 12, 12)); // Сб
        holidays.add(LocalDate.of(2026, 12, 13)); // Вс
        holidays.add(LocalDate.of(2026, 12, 19)); // Сб
        holidays.add(LocalDate.of(2026, 12, 20)); // Вс
        holidays.add(LocalDate.of(2026, 12, 26)); // Сб
        holidays.add(LocalDate.of(2026, 12, 27)); // Вс
        holidays.add(LocalDate.of(2026, 12, 31)); // Чт (предпраздничный)
    }

}
