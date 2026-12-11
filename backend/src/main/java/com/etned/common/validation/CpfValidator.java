
package com.etned.common.validation;

public class CpfValidator {

    private CpfValidator() {
    }

    public static boolean isValid(String cpf) {

        if (cpf == null) {
            return false;
        }

        String digits = cpf.replaceAll("\\D", "");

        if (digits.length() != 11) {
            return false;
        }

        if (digits.matches("(\\d)\\1{10}")) {
            return false;
        }

        int firstDigit = calculateDigit(digits, 9);
        int secondDigit = calculateDigit(digits, 10);

        return firstDigit == Character.getNumericValue(digits.charAt(9))
                && secondDigit == Character.getNumericValue(digits.charAt(10));
    }

    private static int calculateDigit(String cpf, int length) {

        int sum = 0;

        for (int i = 0; i < length; i++) {
            sum += Character.getNumericValue(cpf.charAt(i)) * (length + 1 - i);
        }

        int remainder = sum % 11;

        return remainder < 2 ? 0 : 11 - remainder;
    }
}
