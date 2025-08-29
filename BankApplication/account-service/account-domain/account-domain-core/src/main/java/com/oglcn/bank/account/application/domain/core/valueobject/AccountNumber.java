package com.oglcn.bank.account.application.domain.core.valueobject;

import com.oglcn.bank.account.application.domain.core.exception.ValidationException;

public class AccountNumber {
    String value;

    public String getValue() {
        return value;
    }

    public AccountNumber(String value) {
        if (!isValid(value)) {
            throw new IllegalArgumentException("Invalid account number");
        }
        this.value = value;
    }

    public static boolean isValid(String value) {
        String INVALID_FORMAT_MESSAGE = "Invalid account number format.";
        String REPEATED_DIGIT_MESSAGE = "Contains sequential or repeated digits.";

        // 1. Format kontrolü (Regex ile)
        if (!value.matches("\\d{4}-\\d{4}-\\d{4}-\\d{4}")) {
            throw new ValidationException(INVALID_FORMAT_MESSAGE);
        }

        // 2. Ardışık veya tekrarlayan sayı kontrolü
        if (!checkRepeatedDigits(value)) {
            throw new ValidationException(REPEATED_DIGIT_MESSAGE);
        }

        return true;
    }

     private static boolean checkRepeatedDigits(String value) {
        // 1111-2222-3333-4444
        String[] partitions = value.split("-");
        for (String partition : partitions) {
            // Kontrol 1: Ardışık sayılar (1234, 4321 gibi)
            if (hasSequentialDigits(partition)) {
                return false;
            }

            // Kontrol 2: Tekrarlayan sayılar (1111, 2222 gibi)
            if (hasRepeatingDigits(partition)) {
                return false;
            }

            // Kontrol 3: Çapraz tekrarlayan sayılar (1212 gibi)
            if (hasCrossRepeatingDigits(partition)) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasSequentialDigits(String partition) {
        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < partition.length() - 1; i++) {
            int current = partition.charAt(i) - '0';
            int next = partition.charAt(i+1) - '0';

            if (next != current + 1) {
                increasing = false;
            }
            if (next != current - 1) {
                decreasing = false;
            }
        }
        return increasing || decreasing;
    }

    private static boolean hasRepeatingDigits(String partition) {
        // 1111 gibi durumları kontrol eder
        return partition.charAt(0) == partition.charAt(1) &&
                partition.charAt(1) == partition.charAt(2) &&
                partition.charAt(2) == partition.charAt(3);
    }

    private static boolean hasCrossRepeatingDigits(String partition) {
        // 1212, 3434 gibi durumları kontrol eder
        return partition.charAt(0) == partition.charAt(2) &&
                partition.charAt(1) == partition.charAt(3);
    }
}
