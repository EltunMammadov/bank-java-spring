package az.bank.exception;

import lombok.Getter;

@Getter
public enum ErrorCodes {

    CUSTOMER_ID_INVALID("BANK-EXCEPTION-001"),
    USERNAME_ALREADY_REGISTER("BANK-EXCEPTION-002"),
    USERNAME_NOT_FOUND("BANK-EXCEPTION-003"),
    PASSWORD_MISMATCH("BANK-EXCEPTION-004");
    final String code;

    ErrorCodes(String code) {
        this.code = code;
    }
}
