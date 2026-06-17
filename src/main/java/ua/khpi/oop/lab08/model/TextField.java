package ua.khpi.oop.lab08.model;

final class TextField {
    private TextField() {
    }

    static String require(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        if (value.contains(";") || value.contains("\n") || value.contains("\r")) {
            throw new IllegalArgumentException(fieldName + " must not contain delimiters");
        }
        return value.trim();
    }

    static int requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be positive");
        }
        return value;
    }

    static WorkStatus requireStatus(WorkStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("status must not be null");
        }
        return status;
    }
}
