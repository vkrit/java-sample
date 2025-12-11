package com.example.legacy.util;

import java.time.LocalDate;
import java.time.Period;

public class DateUtils {

    public static int calculateAge(LocalDate birthDate) {
        if (birthDate == null) {
            return -1;
        }
        LocalDate now = LocalDate.now();
        Period period = Period.between(birthDate, now);
        int age = period.getYears();
        if (age < 0) {
            return 0;
        }
        return age;
    }
}
